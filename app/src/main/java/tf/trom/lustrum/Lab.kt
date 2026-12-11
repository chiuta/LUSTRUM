package tf.trom.lustrum

import java.io.File
import java.security.MessageDigest
import java.util.Calendar

private fun hex(b: ByteArray): String = b.joinToString("") { "%02x".format(it) }
private fun sha256Text(s: String): String = hex(MessageDigest.getInstance("SHA-256").digest(s.toByteArray()))

/**
 * Chitanță de curățare: jurnal local în care fiecare rând include hash-ul rândului precedent,
 * deci o modificare ulterioară a oricărui rând rupe lanțul și se vede la verificare.
 */
object Receipt {
    const val FILE = "receipt.log"
    val GENESIS = "0".repeat(64)

    data class Entry(val ts: Long, val action: String, val count: Int, val bytes: Long, val digest: String, val prev: String, val hash: String)

    private fun body(ts: Long, action: String, count: Int, bytes: Long, digest: String, prev: String) =
        "$ts\t$action\t$count\t$bytes\t$digest\t$prev"

    fun load(dir: File): List<Entry> {
        val f = File(dir, FILE)
        if (!f.exists()) return emptyList()
        return f.readLines().mapNotNull { l ->
            val p = l.split('\t')
            if (p.size != 7) null
            else try { Entry(p[0].toLong(), p[1], p[2].toInt(), p[3].toLong(), p[4], p[5], p[6]) } catch (e: NumberFormatException) { null }
        }
    }

    @Synchronized
    fun append(dir: File, action: String, paths: List<String>, bytes: Long, ts: Long = System.currentTimeMillis()): Entry {
        val prev = load(dir).lastOrNull()?.hash ?: GENESIS
        val digest = sha256Text(paths.sorted().joinToString("\n"))
        val act = action.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ')
        val b = body(ts, act, paths.size, bytes, digest, prev)
        val e = Entry(ts, act, paths.size, bytes, digest, prev, sha256Text(b))
        val f = File(dir, FILE)
        // un rând rămas neterminat (oprire în mijlocul scrierii) nu trebuie să se lipească de următorul
        if (f.exists() && f.length() > 0 && !f.readText().endsWith("\n")) f.appendText("\n")
        f.appendText(b + "\t" + e.hash + "\n")
        return e
    }

    fun verify(entries: List<Entry>): Boolean {
        var prev = GENESIS
        for (e in entries) {
            if (e.prev != prev) return false
            if (sha256Text(body(e.ts, e.action, e.count, e.bytes, e.digest, e.prev)) != e.hash) return false
            prev = e.hash
        }
        return true
    }

    /** Lanțul e valid și nu există rânduri ilizibile (un rând deteriorat nu trece neobservat). */
    fun verifyFile(dir: File): Boolean {
        val f = File(dir, FILE)
        if (!f.exists()) return true
        val lines = f.readLines().filter { it.isNotBlank() }
        val entries = load(dir)
        return entries.size == lines.size && verify(entries)
    }

    fun export(dir: File, dest: File): Boolean = try {
        dest.parentFile?.mkdirs()
        val src = File(dir, FILE)
        dest.writeText("# LUSTRUM cleaning receipt: time(ms) action files bytes sha256(paths) previous-hash hash\n" + (if (src.exists()) src.readText() else ""))
        true
    } catch (e: Exception) {
        false
    }
}

/** Jurnalul spațiului: un rezumat mic al fiecărei scanări, ca să se vadă ce a crescut și în cât timp se umple telefonul. */
object Journal {
    const val FILE = "journal.tsv"
    private const val MAX = 80
    private const val DAY = 24L * 3600 * 1000

    data class Snap(val ts: Long, val free: Long, val total: Long, val folders: Map<String, Long>)

    /** Octeți pe folderele de la primul nivel (cele mai mari 15). */
    fun summarize(items: List<Item>, root: String): Map<String, Long> {
        val m = HashMap<String, Long>()
        val pre = root.trimEnd('/') + "/"
        for (it in items) {
            if (it.dir || !it.path.startsWith(pre)) continue
            val rel = it.path.removePrefix(pre)
            val top = if ('/' in rel) rel.substringBefore('/') else "/"
            m[top] = (m[top] ?: 0L) + it.size
        }
        return m.entries.sortedByDescending { it.value }.take(15).associate { it.key to it.value }
    }

    private fun clean(s: String) = s.replace('\t', '_').replace('|', '_').replace('=', '_').replace('\n', '_')

    fun load(dir: File): List<Snap> {
        val f = File(dir, FILE)
        if (!f.exists()) return emptyList()
        return f.readLines().mapNotNull { l ->
            val p = l.split('\t')
            if (p.size < 3) return@mapNotNull null
            try {
                val folders = if (p.size > 3 && p[3].isNotEmpty()) p[3].split('|').mapNotNull { kv ->
                    val k = kv.substringBeforeLast('=', "")
                    val v = kv.substringAfterLast('=').toLongOrNull()
                    if (k.isEmpty() || v == null) null else k to v
                }.toMap() else emptyMap()
                Snap(p[0].toLong(), p[1].toLong(), p[2].toLong(), folders)
            } catch (e: NumberFormatException) {
                null
            }
        }
    }

    /** Adaugă o scanare; două scanări la mai puțin de 6 ore se contopesc (rămâne ultima). */
    @Synchronized
    fun record(dir: File, s: Snap): List<Snap> {
        var all = load(dir)
        if (all.isNotEmpty() && s.ts - all.last().ts < DAY / 4) all = all.dropLast(1)
        all = (all + s).takeLast(MAX)
        File(dir, FILE).writeText(all.joinToString("") { x ->
            "${x.ts}\t${x.free}\t${x.total}\t" + x.folders.entries.joinToString("|") { "${clean(it.key)}=${it.value}" } + "\n"
        })
        return all
    }

    /** Folderele care s-au schimbat între două scanări, cele mai mari creșteri întâi. */
    fun growth(prev: Snap, cur: Snap): List<Pair<String, Long>> =
        (prev.folders.keys + cur.folders.keys).map { k -> k to ((cur.folders[k] ?: 0L) - (prev.folders[k] ?: 0L)) }
            .filter { it.second != 0L }
            .sortedByDescending { it.second }

    /** Estimare liniară pe ultimele 90 de zile; null dacă nu sunt destule date sau spațiul nu scade. */
    fun daysUntilFull(snaps: List<Snap>): Int? {
        val last = snaps.lastOrNull() ?: return null
        val first = snaps.firstOrNull { last.ts - it.ts <= 90 * DAY } ?: return null
        val span = last.ts - first.ts
        if (span < 3 * DAY) return null
        val lost = first.free - last.free
        if (lost <= 0) return null
        val perDay = lost.toDouble() / (span.toDouble() / DAY)
        return (last.free / perDay).toInt().coerceIn(0, 9999)
    }
}

/**
 * Rețete: reguli de curățare ca text simplu, câte una pe rând:
 * `nume | ext=apk,xapk | older=30 | larger=20M | path=Download | name=text`. Condițiile se adună (ȘI).
 */
object Recipes {
    data class Recipe(val name: String, val exts: Set<String>, val olderDays: Int, val minBytes: Long, val path: String, val nameHas: String)

    val DEFAULT = """
        # LUSTRUM recipes — one per line: name | ext=a,b | older=days | larger=10M | path=text | name=text
        Old installers | ext=apk,xapk,apks | older=30
        Big old downloads | path=/Download/ | older=180 | larger=20M
        Old archives | ext=zip,rar,7z | older=90 | larger=5M
        Old voice notes | ext=opus,amr | older=365
    """.trimIndent() + "\n"

    fun parseSize(s: String): Long? {
        val t = s.trim().uppercase()
        if (t.isEmpty()) return null
        val mult = when (t.last()) { 'K' -> 1024L; 'M' -> 1024L * 1024; 'G' -> 1024L * 1024 * 1024; else -> 1L }
        val num = (if (t.last().isDigit()) t else t.dropLast(1)).toLongOrNull() ?: return null
        return if (num < 0) null else num * mult
    }

    /** Rândurile greșite și rețetele fără nicio condiție (care ar prinde tot) sunt ignorate. */
    fun parse(text: String): List<Recipe> = text.lines().mapNotNull { raw ->
        val line = raw.trim()
        if (line.isEmpty() || line.startsWith("#")) return@mapNotNull null
        val parts = line.split('|').map { it.trim() }
        val name = parts[0]
        if (name.isEmpty() || '=' in name) return@mapNotNull null
        var exts = emptySet<String>(); var older = 0; var min = 0L; var path = ""; var has = ""
        for (p in parts.drop(1)) {
            val k = p.substringBefore('=').trim().lowercase()
            val v = p.substringAfter('=', "").trim()
            when (k) {
                "ext" -> exts = v.split(',').map { it.trim().trimStart('.').lowercase() }.filter { it.isNotEmpty() }.toSet()
                "older" -> older = v.toIntOrNull() ?: return@mapNotNull null
                "larger" -> min = parseSize(v) ?: return@mapNotNull null
                "path" -> path = v.lowercase()
                "name" -> has = v.lowercase()
                else -> return@mapNotNull null
            }
        }
        if (exts.isEmpty() && older <= 0 && min <= 0 && path.isEmpty() && has.isEmpty()) null
        else Recipe(name, exts, older, min, path, has)
    }

    fun matches(r: Recipe, i: Item, now: Long = System.currentTimeMillis()): Boolean {
        if (i.dir) return false
        if (r.exts.isNotEmpty() && i.name.substringAfterLast('.', "").lowercase() !in r.exts) return false
        if (r.olderDays > 0 && (i.modified <= 0 || i.modified > now - r.olderDays * 24L * 3600 * 1000)) return false
        if (r.minBytes > 0 && i.size < r.minBytes) return false
        if (r.path.isNotEmpty() && r.path !in i.path.lowercase()) return false
        if (r.nameHas.isNotEmpty() && r.nameHas !in i.name.lowercase()) return false
        return true
    }
}

/** Ritualul Lustrum: amintirile de acum cinci ani sau mai vechi; dacă nu există, cel mai vechi an din telefon. */
object Ritual {
    private fun yearOf(ms: Long): Int = Calendar.getInstance().apply { timeInMillis = ms }.get(Calendar.YEAR)

    fun pick(items: List<Item>, now: Long = System.currentTimeMillis(), years: Int = 5): List<Item> {
        val media = items.filter { (it.category == Category.IMAGINI || it.category == Category.VIDEO) && it.modified > 0 }
        val cut = Calendar.getInstance().apply { timeInMillis = now; add(Calendar.YEAR, -years) }.timeInMillis
        val old = media.filter { it.modified <= cut }
        val chosen = if (old.isNotEmpty()) old else {
            val y = media.minOfOrNull { yearOf(it.modified) } ?: return emptyList()
            media.filter { yearOf(it.modified) == y }
        }
        return chosen.sortedBy { it.modified }.take(500)
    }
}

/** Dovadă de copie: liste de amprente SHA-256 în formatul `sha256sum` („<hash>  <cale>”). */
object Proof {
    private val LINE = Regex("^\\\\?([0-9a-fA-F]{64})(\\s|$)")
    const val DEVICE_TAG = "# lustrum-device "

    fun sha256(f: File): String? = try {
        val md = MessageDigest.getInstance("SHA-256")
        f.inputStream().use { s ->
            val buf = ByteArray(1 shl 16)
            while (true) {
                val n = s.read(buf)
                if (n < 0) break
                md.update(buf, 0, n)
            }
        }
        hex(md.digest())
    } catch (e: Exception) {
        null
    }

    fun parseManifest(text: String): Set<String> =
        text.lineSequence().mapNotNull { LINE.find(it.trim())?.groupValues?.get(1)?.lowercase() }.toSet()

    /** Identificatorul telefonului care a exportat lista (ca să nu „dovedești” un telefon cu propria amprentă). */
    fun deviceOf(firstLine: String?): String? =
        if (firstLine != null && firstLine.startsWith(DEVICE_TAG)) firstLine.removePrefix(DEVICE_TAG).trim() else null

    fun line(hash: String, rel: String) = "$hash  $rel"
}

/** Poze „utilitare”: arată a hârtie (bon, bilet, notiță) — mult alb, puțină culoare, muchii de text. Euristică. */
object Utility {
    const val MIN_AGE_MS = 90L * 24 * 3600 * 1000

    /** `g` = luminanță 0..255; `sat` = saturația medie 0..1. */
    fun looksLikeDocument(g: IntArray, w: Int, h: Int, sat: Double): Boolean {
        if (w < 8 || h < 8 || g.size < w * h) return false
        var bright = 0
        var edges = 0
        for (y in 0 until h) for (x in 0 until w) {
            val v = g[y * w + x]
            if (v >= 170) bright++
            if (x > 0 && Math.abs(v - g[y * w + x - 1]) >= 40) edges++
        }
        val n = (w * h).toDouble()
        return bright / n >= 0.5 && sat <= 0.2 && edges / n >= 0.02
    }
}

/**
 * Carantină de probă: fișierele „șterse” stau ascunse 7 zile; dacă nu le-ai cerut înapoi, trec în coșul LUSTRUM
 * (de unde mai pot fi recuperate 30 de zile).
 */
object Quarantine {
    const val DIR = ".LUSTRUM-quarantine"
    const val HOLD_MS = 7L * 24 * 3600 * 1000

    private fun batches(base: File): List<File> =
        File(base, DIR).listFiles { f -> f.isDirectory }?.sortedBy { it.name.toLongOrNull() ?: 0L } ?: emptyList()

    fun move(items: List<Item>, base: File = Trash.base(), stamp: Long = System.currentTimeMillis()): List<Item> {
        val root = File(base, DIR)
        root.mkdirs()
        File(root, ".nomedia").let { if (!it.exists()) it.createNewFile() }
        val batch = File(root, stamp.toString())
        val pre = base.path + "/"
        val moved = ArrayList<Item>()
        for (it in items) {
            if (!it.path.startsWith(pre)) continue
            val dest = File(batch, it.path.removePrefix(pre))
            dest.parentFile?.mkdirs()
            if (File(it.path).renameTo(dest)) moved.add(it)
        }
        return moved
    }

    fun info(base: File = Trash.base()): Trash.Info {
        var n = 0
        var bytes = 0L
        for (b in batches(base)) b.walkTopDown().filter { it.isFile }.forEach { n++; bytes += it.length() }
        return Trash.Info(n, bytes)
    }

    /** Readuce totul la locul inițial; ce ar suprascrie un fișier existent rămâne în carantină. */
    fun restoreAll(base: File = Trash.base()): List<String> {
        val restored = ArrayList<String>()
        for (batch in batches(base)) {
            batch.walkTopDown().filter { it.isFile }.toList().forEach { f ->
                val dest = File(base, f.path.removePrefix(batch.path + "/"))
                if (!dest.exists()) {
                    dest.parentFile?.mkdirs()
                    if (f.renameTo(dest)) restored.add(dest.path)
                }
            }
            batch.walkBottomUp().filter { it.isDirectory && it.list().isNullOrEmpty() }.forEach { it.delete() }
        }
        return restored
    }

    /** Loturile mai vechi de 7 zile trec în coș. Returnează câte loturi au fost mutate. */
    fun release(base: File = Trash.base(), now: Long = System.currentTimeMillis()): Int {
        var n = 0
        for (b in batches(base)) {
            val t = b.name.toLongOrNull() ?: continue
            if (now - t <= HOLD_MS) continue
            val trash = File(base, Trash.DIR)
            trash.mkdirs()
            File(trash, ".nomedia").let { if (!it.exists()) it.createNewFile() }
            var stamp = now
            while (File(trash, stamp.toString()).exists()) stamp++
            if (b.renameTo(File(trash, stamp.toString()))) n++
        }
        return n
    }
}
