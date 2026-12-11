package tf.trom.lustrum

import android.app.Application
import android.media.MediaScannerConnection
import android.os.Environment
import android.os.StatFs
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.File
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicInteger

enum class Filter { MARI, VECHI, RESTURI, CAPTURI, NECLARE, INSTALATOARE, COMPRIMARE, ORFANE, GOALE }

class LustrumVm(private val app: Application) : AndroidViewModel(app) {

    var perms by mutableStateOf(Perms())

    private val prefs = app.getSharedPreferences("lustrum", android.content.Context.MODE_PRIVATE)
    var useTrash by mutableStateOf(prefs.getBoolean("trash", false))
    var lifetimeFreed by mutableStateOf(prefs.getLong("freed", 0L))
    var trashFiles by mutableStateOf(0)
    var trashBytes by mutableStateOf(0L)

    // poze neclare / întunecate
    var blurry by mutableStateOf<List<Item>>(emptyList())
    var blurryDone by mutableStateOf(false)
    var blurBusy by mutableStateOf(false)
    var blurProgress by mutableStateOf("")

    // scanare
    var items by mutableStateOf<List<Item>>(emptyList())
    var scanning by mutableStateOf(false)
    var scanned by mutableStateOf(false)
    var scannedWithAll by mutableStateOf(false)
    var progress by mutableStateOf("")
    var totalBytes by mutableStateOf(0L)
    var freeBytes by mutableStateOf(0L)

    // fișiere mari / vechi / resturi
    var filter by mutableStateOf(Filter.MARI)

    var orphans by mutableStateOf<List<Item>>(emptyList())
    var emptyDirs by mutableStateOf<List<Item>>(emptyList())
    var compressing by mutableStateOf(false)

    // duplicate
    var dupMode by mutableStateOf(0) // 0 = identice, 1 = asemănătoare
    var exactGroups by mutableStateOf<List<List<Item>>>(emptyList())
    var similarGroups by mutableStateOf<List<List<Item>>>(emptyList())
    var exactDone by mutableStateOf(false)
    var similarDone by mutableStateOf(false)
    var dupBusy by mutableStateOf(false)
    var dupProgress by mutableStateOf("")

    // aplicații
    var apps by mutableStateOf<List<AppInfo>>(emptyList())
    var appsBusy by mutableStateOf(false)

    // selecție comună (cheie = cale)
    var selected by mutableStateOf<Set<String>>(emptySet())
    var message by mutableStateOf<String?>(null)

    var videoGroups by mutableStateOf<List<List<Item>>>(emptyList())
    var videoDone by mutableStateOf(false)

    val groups: List<List<Item>> get() = when (dupMode) { 0 -> exactGroups; 1 -> similarGroups; else -> videoGroups }
    val groupsDone: Boolean get() = when (dupMode) { 0 -> exactDone; 1 -> similarDone; else -> videoDone }

    // programare + Swiper
    var autoDays by mutableStateOf(prefs.getInt("auto_days", 0))
    var autoClean by mutableStateOf(prefs.getBoolean("auto_clean", false))
    var swipeQueue by mutableStateOf<List<Item>>(emptyList())
    var swipeIndex by mutableStateOf(0)
    var swipeMarked by mutableStateOf<List<Item>>(emptyList())

    fun setAuto(days: Int) {
        autoDays = days
        prefs.edit().putInt("auto_days", days).apply()
        Scheduler.apply(app, days)
    }

    fun updateAutoClean(on: Boolean) {
        autoClean = on
        prefs.edit().putBoolean("auto_clean", on).apply()
    }

    private fun swipeSource(kind: Int): List<Item> =
        if (kind == 1) Ritual.pick(items)
        else items.filter { it.category == Category.IMAGINI || it.category == Category.VIDEO }.sortedBy { it.modified }.take(500)

    /** Sesiunea Swiper se păstrează între porniri: poziția curentă și ce a fost marcat. */
    private fun saveSwipe() {
        prefs.edit()
            .putInt("sw_kind", swipeKind)
            .putString("sw_cur", swipeQueue.getOrNull(swipeIndex)?.path ?: "")
            .putStringSet("sw_marked", swipeMarked.map { it.path }.toSet())
            .apply()
        savedSwipe = swipeMarked.size
    }

    private fun clearSwipeSession() {
        prefs.edit().remove("sw_kind").remove("sw_cur").remove("sw_marked").apply()
        savedSwipe = -1
    }

    fun startSwipe() = beginSwipe(0)

    fun startRitual() = beginSwipe(1)

    private fun beginSwipe(kind: Int) {
        swipeKind = kind
        swipeQueue = swipeSource(kind)
        swipeIndex = 0
        swipeMarked = emptyList()
        if (swipeQueue.isNotEmpty()) saveSwipe()
    }

    fun resumeSwipe() {
        swipeKind = prefs.getInt("sw_kind", 0)
        val q = swipeSource(swipeKind)
        val cur = prefs.getString("sw_cur", "") ?: ""
        val marked = prefs.getStringSet("sw_marked", emptySet()) ?: emptySet()
        swipeQueue = q
        swipeMarked = q.filter { it.path in marked }
        val i = q.indexOfFirst { it.path == cur }
        swipeIndex = if (i >= 0) i else if (cur.isEmpty()) q.size else 0
    }

    fun swipe(delete: Boolean) {
        val cur = swipeQueue.getOrNull(swipeIndex) ?: return
        if (delete) swipeMarked = swipeMarked + cur
        swipeIndex += 1
        saveSwipe()
    }

    /** „Sari peste”: nicio decizie pentru fișierul curent. */
    fun swipeSkip() {
        if (swipeQueue.getOrNull(swipeIndex) == null) return
        swipeIndex += 1
        saveSwipe()
    }

    fun swipeUndo() {
        if (swipeIndex == 0) return
        swipeIndex -= 1
        val cur = swipeQueue[swipeIndex]
        swipeMarked = swipeMarked.filter { it.path != cur.path }
        saveSwipe()
    }

    /** După o ștergere, fișierele dispar din sesiunea Swiper, dar poziția și celelalte marcaje se păstrează. */
    private fun pruneSwipe(gone: Set<String>) {
        if (swipeQueue.isEmpty()) return
        val keptBefore = swipeQueue.take(swipeIndex).count { it.path !in gone }
        val q = swipeQueue.filter { it.path !in gone }
        swipeMarked = swipeMarked.filter { it.path !in gone }
        swipeQueue = q
        swipeIndex = minOf(keptBefore, q.size)
        if (q.isEmpty() || swipeIndex >= q.size) { resetSwipe(); clearSwipeSession() } else saveSwipe()
    }

    fun resetSwipe() {
        swipeQueue = emptyList(); swipeIndex = 0; swipeMarked = emptyList()
    }

    var trimBusy by mutableStateOf(false)

    fun refreshFreed() {
        lifetimeFreed = prefs.getLong("freed", 0L)
    }

    fun trimCaches() {
        if (trimBusy) return
        trimBusy = true
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val freed = CacheTrim.trim(app, apps.sumOf { it.cache })
                updateStorage()
                message = if (freed > 0) {
                    addFreed(freed)
                    app.getString(R.string.vm_trimmed, fmtSize(freed))
                } else app.getString(R.string.vm_trim_none)
            } finally {
                trimBusy = false
            }
        }
    }

    /** Ștergerea cerută printr-un dialog de sistem așteaptă aici (supraviețuiește rotirii ecranului). */
    var pendingDelete: List<Item> = emptyList()

    // ───────── Atelier ─────────
    private val docsDir: File get() = File(Environment.getExternalStorageDirectory(), "Documents/LUSTRUM")
    var useQuarantine by mutableStateOf(prefs.getBoolean("quarantine", false))
    var quarFiles by mutableStateOf(0)
    var quarBytes by mutableStateOf(0L)
    var journal by mutableStateOf<List<Journal.Snap>>(emptyList())
    var receiptCount by mutableStateOf(0)
    var receiptOk by mutableStateOf(true)
    var recipes by mutableStateOf<List<Recipes.Recipe>>(emptyList())
    var labList by mutableStateOf<List<Item>?>(null)
    var labTitle by mutableStateOf("")
    var labBusy by mutableStateOf(false)
    var labProgress by mutableStateOf("")
    var savedSwipe by mutableStateOf(prefs.getStringSet("sw_marked", null)?.size ?: -1)
    private var swipeKind = 0
    private val hashCache = HashMap<String, String>()

    private val deviceId: String
        get() = prefs.getString("device_id", null) ?: java.util.UUID.randomUUID().toString().also {
            prefs.edit().putString("device_id", it).apply()
        }

    private fun recipesFile() = File(app.filesDir, "recipes.txt")

    fun refreshLab() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                journal = Journal.load(app.filesDir)
                val e = Receipt.load(app.filesDir)
                receiptCount = e.size
                receiptOk = Receipt.verifyFile(app.filesDir)
                recipes = Recipes.parse(if (recipesFile().exists()) recipesFile().readText() else Recipes.DEFAULT)
                if (perms.allFiles) {
                    val q = Quarantine.info()
                    quarFiles = q.files
                    quarBytes = q.bytes
                }
            } catch (e: Exception) {
                message = app.getString(R.string.vm_failed, e.message ?: "")
            }
        }
    }

    fun openLabList(title: String, list: List<Item>) {
        selected = emptySet()
        labTitle = title
        labList = list
    }

    fun recipeItems(r: Recipes.Recipe): List<Item> {
        val now = System.currentTimeMillis()
        return items.filter { Recipes.matches(r, it, now) }.sortedByDescending { it.size }
    }

    fun exportRecipes() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val dest = File(docsDir, "recipes.txt")
                docsDir.mkdirs()
                val text = if (recipesFile().exists()) recipesFile().readText() else Recipes.DEFAULT
                // nu se pierd modificările făcute în fișierul exportat: versiunea veche se păstrează ca .bak
                if (dest.exists() && dest.readText() != text) dest.copyTo(File(docsDir, "recipes.txt.bak"), overwrite = true)
                dest.writeText(text)
                message = app.getString(R.string.vm_saved, "Documents/LUSTRUM/recipes.txt")
            } catch (e: Exception) {
                message = app.getString(R.string.vm_failed, e.message ?: "")
            }
        }
    }

    fun importRecipes() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val text = File(docsDir, "recipes.txt").readText()
                val parsed = Recipes.parse(text)
                if (parsed.isEmpty()) throw IllegalStateException("0")
                recipesFile().writeText(text)
                recipes = parsed
                message = app.getString(R.string.vm_imported, parsed.size)
            } catch (e: Exception) {
                message = app.getString(R.string.vm_failed, "Documents/LUSTRUM/recipes.txt")
            }
        }
    }

    fun updateQuarantine(on: Boolean) {
        useQuarantine = on
        prefs.edit().putBoolean("quarantine", on).apply()
    }

    fun restoreQuarantine() {
        viewModelScope.launch(Dispatchers.IO) {
            val r = Quarantine.restoreAll()
            if (r.isNotEmpty()) MediaScannerConnection.scanFile(app, r.toTypedArray(), null, null)
            message = app.getString(R.string.vm_restored, r.size)
            refreshLab()
            if (r.isNotEmpty() && !scanning) scan()
        }
    }

    fun exportReceipt() {
        viewModelScope.launch(Dispatchers.IO) {
            val ok = Receipt.export(app.filesDir, File(docsDir, "receipt.txt"))
            message = if (ok) app.getString(R.string.vm_saved, "Documents/LUSTRUM/receipt.txt")
            else app.getString(R.string.vm_failed, "receipt.txt")
        }
    }

    fun ritualCount(): Int = Ritual.pick(items).size

    /** Poze care arată a hârtie (bonuri, bilete, notițe), mai vechi de 90 de zile. */
    fun findUtility(title: String) {
        if (labBusy) return
        labBusy = true
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val cut = System.currentTimeMillis() - Utility.MIN_AGE_MS
                val imgs = items.filter { it.category == Category.IMAGINI && it.modified in 1 until cut && it.size >= 30_000 && !Scanner.isScreenshot(it) }
                val out = ArrayList<Item>()
                for ((i, it) in imgs.withIndex()) {
                    if (i % 20 == 0) labProgress = app.getString(R.string.vm_analyzing_n, i, imgs.size)
                    if (UtilityScan.analyze(app, it) == true) out.add(it)
                }
                openLabList(title, out)
            } catch (e: Exception) {
                message = app.getString(R.string.vm_failed, e.message ?: "")
            } finally {
                labBusy = false
                labProgress = ""
            }
        }
    }

    private fun proofCandidates(): List<Item> =
        items.filter { !it.dir && it.size > 0 && !it.path.startsWith(docsDir.path + "/") && !it.name.endsWith(".sha256") }

    private fun hashItem(it: Item): String? {
        val key = it.path + "|" + it.size + "|" + it.modified
        hashCache[key]?.let { h -> return h }
        val h = Proof.sha256(File(it.path)) ?: return null
        hashCache[key] = h
        return h
    }

    /** Scrie amprenta acestui telefon (format sha256sum) în Documents/LUSTRUM. */
    fun exportFingerprint() {
        if (labBusy) return
        labBusy = true
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val root = Environment.getExternalStorageDirectory().path + "/"
                val c = proofCandidates()
                val sb = StringBuilder(Proof.DEVICE_TAG + deviceId + "\n")
                for ((i, it) in c.withIndex()) {
                    if (i % 10 == 0) labProgress = app.getString(R.string.vm_analyzing_n, i, c.size)
                    val h = hashItem(it) ?: continue
                    sb.append(Proof.line(h, it.path.removePrefix(root))).append('\n')
                }
                docsDir.mkdirs()
                val name = "fingerprint-" + java.text.SimpleDateFormat("yyyyMMdd-HHmm", java.util.Locale.US).format(java.util.Date()) + ".sha256"
                File(docsDir, name).writeText(sb.toString())
                message = app.getString(R.string.vm_saved, "Documents/LUSTRUM/$name")
            } catch (e: Exception) {
                message = app.getString(R.string.vm_failed, e.message ?: "")
            } finally {
                labBusy = false
                labProgress = ""
            }
        }
    }

    /** Liste .sha256 găsite la scanare (nu cele exportate de acest telefon) și alte volume (card SD, USB). */
    fun proofSources(): List<File> {
        if (!perms.allFiles) return emptyList()
        val me = deviceId
        val lists = items.filter { it.name.endsWith(".sha256") }.map { File(it.path) }.filter { f ->
            try { Proof.deviceOf(f.useLines { it.firstOrNull() }) != me } catch (e: Exception) { false }
        }
        val primary = Environment.getExternalStorageDirectory().path
        val vols = app.getExternalFilesDirs(null).filterNotNull().mapNotNull { d ->
            val i = d.path.indexOf("/Android/data/")
            if (i <= 0) null else File(d.path.substring(0, i))
        }.filter { it.path != primary && it.isDirectory }
        return lists + vols
    }

    /** Fișierele de pe telefon care există dovedit (același SHA-256) în listă sau pe celălalt volum. */
    fun prove(src: File, title: String) {
        if (labBusy) return
        labBusy = true
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val c = proofCandidates()
                val proven = ArrayList<Item>()
                if (src.isFile) {
                    val set = Proof.parseManifest(src.readText())
                    for ((i, it) in c.withIndex()) {
                        if (i % 10 == 0) labProgress = app.getString(R.string.vm_analyzing_n, i, c.size)
                        val h = hashItem(it)
                        if (h != null && h in set) proven.add(it)
                    }
                } else {
                    val bySize = HashMap<Long, MutableList<File>>()
                    src.walkTopDown().maxDepth(12).onEnter { it.name != "Android" }.filter { it.isFile }
                        .forEach { bySize.getOrPut(it.length()) { ArrayList() }.add(it) }
                    val remote = HashMap<String, String>()
                    for ((i, it) in c.withIndex()) {
                        if (i % 10 == 0) labProgress = app.getString(R.string.vm_analyzing_n, i, c.size)
                        val peers = bySize[it.size] ?: continue
                        val h = hashItem(it) ?: continue
                        val hit = peers.any { p ->
                            val rh = remote[p.path] ?: (Proof.sha256(p) ?: "").also { x -> remote[p.path] = x }
                            rh == h
                        }
                        if (hit) proven.add(it)
                    }
                }
                openLabList(title, proven.sortedByDescending { it.size })
                message = app.getString(R.string.pf_result, proven.size)
            } catch (e: Exception) {
                message = app.getString(R.string.vm_failed, e.message ?: "")
            } finally {
                labBusy = false
                labProgress = ""
            }
        }
    }

    init {
        updateStorage()
    }

    private fun updateStorage() {
        val fs = StatFs(Environment.getExternalStorageDirectory().path)
        totalBytes = fs.blockCountLong * fs.blockSizeLong
        freeBytes = fs.availableBytes
    }

    fun list(f: Filter): List<Item> = when (f) {
        Filter.MARI -> items.filter { it.size >= 50L * 1024 * 1024 }.sortedByDescending { it.size }
        Filter.VECHI -> {
            val cut = System.currentTimeMillis() - 365L * 24 * 3600 * 1000
            items.filter { it.modified in 1 until cut && it.size >= 5L * 1024 * 1024 }
                .sortedByDescending { it.size }
        }
        Filter.RESTURI -> items.filter(Scanner::isJunk).sortedByDescending { it.size }
        Filter.CAPTURI -> items.filter(Scanner::isScreenshot).sortedByDescending { it.size }
        Filter.NECLARE -> blurry
        Filter.INSTALATOARE -> items.filter(Scanner::isInstaller).sortedByDescending { it.size }
        Filter.COMPRIMARE -> items.filter(Scanner::isCompressible).sortedByDescending { it.size }
        Filter.ORFANE -> orphans
        Filter.GOALE -> emptyDirs
    }

    fun toggle(path: String) {
        selected = if (path in selected) selected - path else selected + path
    }

    fun clearSelection() {
        selected = emptySet()
    }

    /** În fiecare grup păstrează cel mai vechi fișier și bifează restul. */
    fun autoSelect() {
        selected = selected + groups.flatMap { g -> g.drop(1) }.map { it.path }
    }

    fun scan() {
        if (scanning) return
        scanning = true
        progress = app.getString(R.string.vm_scanning)
        viewModelScope.launch(Dispatchers.IO) {
            try {
                if (perms.allFiles) { Quarantine.release(); Trash.purgeOld() }
                val found = if (perms.allFiles) {
                    Scanner.scanFs { n -> progress = app.getString(R.string.vm_scanning_n, n) }
                } else {
                    Scanner.scanMedia(app) { n -> progress = app.getString(R.string.vm_scanning_n, n) }
                }
                items = found
                if (perms.allFiles) {
                    progress = app.getString(R.string.vm_orphans)
                    orphans = Scanner.orphans(app)
                    emptyDirs = Scanner.emptyDirs()
                } else {
                    orphans = emptyList(); emptyDirs = emptyList()
                }
                resetSwipe()
                labList = null
                try {
                    val fs = StatFs(Environment.getExternalStorageDirectory().path)
                    journal = Journal.record(
                        app.filesDir,
                        Journal.Snap(System.currentTimeMillis(), fs.availableBytes, fs.blockCountLong * fs.blockSizeLong,
                            Journal.summarize(found, Environment.getExternalStorageDirectory().path)),
                    )
                } catch (e: Exception) { }
                scanned = true
                scannedWithAll = perms.allFiles
                selected = emptySet()
                exactGroups = emptyList(); similarGroups = emptyList()
                exactDone = false; similarDone = false
                blurry = emptyList(); blurryDone = false
                videoGroups = emptyList(); videoDone = false
                updateStorage()
                refreshTrash()
            } catch (e: Exception) {
                message = app.getString(R.string.vm_err_scan, e.message ?: "")
            } finally {
                scanning = false
            }
        }
    }

    fun findDupes(mode: Int) {
        if (dupBusy) return
        dupBusy = true
        dupProgress = app.getString(R.string.vm_analyzing)
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val progress: (Int, Int) -> Unit = { d, t -> dupProgress = app.getString(R.string.vm_analyzing_n, d, t) }
                when (mode) {
                    1 -> {
                        val raw = Dupes.similar(app, items, progress)
                        similarGroups = raw.mapIndexed { gi, g ->
                            dupProgress = app.getString(R.string.vm_analyzing_n, gi + 1, raw.size)
                            val sc = g.associateWith { Quality.analyze(app, it)?.sharpness }
                            Dupes.bestFirst(g) { sc[it] }
                        }
                        similarDone = true
                    }
                    2 -> {
                        videoGroups = Dupes.similarVideos(app, items, progress)
                        videoDone = true
                    }
                    else -> {
                        exactGroups = Dupes.exact(app, items, progress)
                        exactDone = true
                    }
                }
            } catch (e: Exception) {
                message = app.getString(R.string.vm_err_analyze, e.message ?: "")
            } finally {
                dupBusy = false
            }
        }
    }

    fun findBlurry() {
        if (blurBusy) return
        blurBusy = true
        blurProgress = app.getString(R.string.vm_analyzing)
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val imgs = items.filter { it.category == Category.IMAGINI && it.size >= 30_000 && !Scanner.isScreenshot(it) }
                val scores = arrayOfNulls<Quality.Score>(imgs.size)
                val done = AtomicInteger(0)
                val pool = Executors.newFixedThreadPool(4)
                try {
                    val fs = imgs.indices.map { i ->
                        pool.submit(Runnable {
                            scores[i] = Quality.analyze(app, imgs[i])
                            val d = done.incrementAndGet()
                            if (d % 20 == 0) blurProgress = app.getString(R.string.vm_analyzing_n, d, imgs.size)
                        })
                    }
                    fs.forEach { it.get() }
                } finally {
                    pool.shutdown()
                }
                blurry = imgs.indices.filter { scores[it]?.bad == true }
                    .sortedBy { scores[it]!!.sharpness }
                    .map { imgs[it] }
                blurryDone = true
            } catch (e: Exception) {
                message = app.getString(R.string.vm_err_analyze, e.message ?: "")
            } finally {
                blurBusy = false
            }
        }
    }

    private fun addFreed(n: Long) {
        if (n <= 0) return
        lifetimeFreed = prefs.getLong("freed", 0L) + n
        prefs.edit().putLong("freed", lifetimeFreed).apply()
    }

    fun setTrash(on: Boolean) {
        useTrash = on
        prefs.edit().putBoolean("trash", on).apply()
    }

    fun refreshTrash() {
        if (!perms.allFiles) { trashFiles = 0; trashBytes = 0; return }
        viewModelScope.launch(Dispatchers.IO) {
            val i = Trash.info()
            trashFiles = i.files
            trashBytes = i.bytes
        }
    }

    fun restoreTrash() {
        viewModelScope.launch(Dispatchers.IO) {
            val r = Trash.restoreLast()
            if (r.isNotEmpty()) MediaScannerConnection.scanFile(app, r.toTypedArray(), null, null)
            message = app.getString(R.string.vm_restored, r.size)
            refreshTrash()
            if (r.isNotEmpty() && !scanning) scan()
        }
    }

    fun emptyTrash() {
        viewModelScope.launch(Dispatchers.IO) {
            val freed = Trash.empty()
            try { Receipt.append(app.filesDir, "empty-trash", emptyList(), freed) } catch (e: Exception) { }
            addFreed(freed)
            updateStorage()
            message = app.getString(R.string.vm_trash_emptied, fmtSize(freed))
            refreshTrash()
        }
    }

    fun loadApps() {
        if (appsBusy) return
        appsBusy = true
        viewModelScope.launch(Dispatchers.IO) {
            try {
                apps = Apps.load(app)
            } catch (e: Exception) {
                message = app.getString(R.string.vm_err_apps, e.message ?: "")
            } finally {
                appsBusy = false
            }
        }
    }

    /** Apelat după ce fișierele au fost șterse (de sistem sau direct). */
    fun removed(done: Collection<Item>, trashed: Boolean = false, quarantined: Boolean = false) {
        val keys = done.map { it.path }.toSet()
        labList = labList?.filter { it.path !in keys }
        if (done.isNotEmpty()) try {
            Receipt.append(app.filesDir, if (quarantined) "quarantine" else if (trashed) "trash" else "delete", keys.toList(), done.sumOf { it.size })
        } catch (e: Exception) { }
        items = items.filter { it.path !in keys }
        exactGroups = exactGroups.map { g -> g.filter { it.path !in keys } }.filter { it.size > 1 }
        similarGroups = similarGroups.map { g -> g.filter { it.path !in keys } }.filter { it.size > 1 }
        videoGroups = videoGroups.map { g -> g.filter { it.path !in keys } }.filter { it.size > 1 }
        pruneSwipe(keys)
        orphans = orphans.filter { it.path !in keys }
        blurry = blurry.filter { it.path !in keys }
        emptyDirs = emptyDirs.filter { it.path !in keys }
        selected = selected - keys
        updateStorage()
        val bytes = done.sumOf { it.size }
        if (quarantined) {
            message = app.getString(R.string.vm_quarantined, done.size, fmtSize(bytes))
            refreshLab()
        } else if (trashed) {
            message = app.getString(R.string.vm_trashed, done.size, fmtSize(bytes))
            refreshTrash()
        } else {
            addFreed(bytes)
            message = app.getString(R.string.vm_deleted, done.size, fmtSize(bytes))
        }
    }

    /** Ștergere directă (necesită „Acces la toate fișierele”). */
    fun deleteFiles(list: List<Item>) {
        viewModelScope.launch(Dispatchers.IO) {
            val root = Environment.getExternalStorageDirectory().canonicalFile
            val safe = list.filter { safeToDelete(it, root) }
            val ok = if (useQuarantine) Quarantine.move(safe) else if (useTrash) Trash.move(safe)
            else safe.filter { if (it.dir) File(it.path).deleteRecursively() else File(it.path).delete() }
            val files = ok.filter { !it.dir }
            if (files.isNotEmpty()) {
                MediaScannerConnection.scanFile(app, files.map { it.path }.toTypedArray(), null, null)
            }
            removed(ok, useTrash || useQuarantine, useQuarantine)
            if (ok.size < list.size) message = app.getString(R.string.vm_cant_delete, list.size - ok.size)
        }
    }

    /** Nu atinge nimic în afara stocării partajate, rădăcina, „Android” sau legăturile simbolice. */
    private fun safeToDelete(it: Item, root: File): Boolean = Safety.ok(it, root)

    @Suppress("unused")
    private fun safeToDeleteOld(it: Item, root: File): Boolean {
        val f = File(it.path)
        val c = try { f.canonicalFile } catch (e: Exception) { return false }
        if (c.path != f.absoluteFile.normalize().path) return false // legătură simbolică
        if (!c.path.startsWith(root.path + "/")) return false
        val rel = c.path.removePrefix(root.path + "/")
        return rel != "Android"
    }

    /** Recomprimă JPEG-urile selectate (necesită „Acces la toate fișierele”). */
    fun compress(list: List<Item>) {
        if (compressing) return
        compressing = true
        viewModelScope.launch(Dispatchers.IO) {
            var saved = 0L
            var n = 0
            val newSizes = HashMap<String, Long>()
            try {
                for ((i, it) in list.withIndex()) {
                    progress = app.getString(R.string.vm_compressing, i + 1, list.size)
                    val after = Compressor.compress(it) ?: continue
                    saved += it.size - after
                    n++
                    newSizes[it.path] = after
                }
                if (newSizes.isNotEmpty()) {
                    MediaScannerConnection.scanFile(app, newSizes.keys.toTypedArray(), null, null)
                    items = items.map { f -> newSizes[f.path]?.let { s -> f.copy(size = s) } ?: f }
                    updateStorage()
                }
                addFreed(saved)
                selected = selected - list.map { it.path }.toSet()
                message = app.getString(R.string.vm_compressed, n, list.size, fmtSize(saved))
            } finally {
                compressing = false
            }
        }
    }

    /** Golește cache-ul propriu al aplicației. */
    fun clearOwnCache() {
        viewModelScope.launch(Dispatchers.IO) {
            var freed = 0L
            for (d in listOfNotNull(app.cacheDir, app.externalCacheDir)) {
                freed += d.walkTopDown().filter { it.isFile }.sumOf { it.length() }
                d.listFiles()?.forEach { it.deleteRecursively() }
            }
            message = app.getString(R.string.vm_cache_cleared, fmtSize(freed))
        }
    }
}
