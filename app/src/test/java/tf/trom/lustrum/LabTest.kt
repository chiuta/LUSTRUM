package tf.trom.lustrum

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.nio.file.Files

class LabTest {
    private val day = 24L * 3600 * 1000
    private fun tmp() = Files.createTempDirectory("lab").toFile().canonicalFile
    private fun item(name: String, path: String, size: Long, mod: Long, cat: Category = Scanner.categoryOf(name)) = Item(name, path, size, mod, cat)

    @Test fun receiptChainDetectsTampering() {
        val d = tmp()
        try {
            Receipt.append(d, "delete", listOf("/s/a", "/s/b"), 300, 1000)
            Receipt.append(d, "trash", listOf("/s/c"), 50, 2000)
            Receipt.append(d, "empty-trash", emptyList(), 50, 3000)
            val ok = Receipt.load(d)
            assertEquals(3, ok.size)
            assertTrue(Receipt.verify(ok))
            assertEquals(Receipt.GENESIS, ok[0].prev)
            val f = File(d, Receipt.FILE)
            f.writeText(f.readText().replaceFirst("\t300\t", "\t3\t"))
            assertFalse(Receipt.verify(Receipt.load(d)))
        } finally { d.deleteRecursively() }
    }

    @Test fun receiptDetectsRemovedLine() {
        val d = tmp()
        try {
            for (i in 1..3) Receipt.append(d, "delete", listOf("/s/$i"), 10, i * 1000L)
            val f = File(d, Receipt.FILE)
            f.writeText(f.readLines().filterIndexed { i, _ -> i != 1 }.joinToString("\n") + "\n")
            assertFalse(Receipt.verify(Receipt.load(d)))
        } finally { d.deleteRecursively() }
    }

    @Test fun receiptCorruptedLastLineIsNotSilentlyDropped() {
        val d = tmp()
        try {
            for (i in 1..3) Receipt.append(d, "delete", listOf("/s/$i"), 10, i * 1000L)
            assertTrue(Receipt.verifyFile(d))
            val f = File(d, Receipt.FILE)
            val lines = f.readLines()
            f.writeText(lines.take(2).joinToString("\n") + "\n" + "garbage line\n")
            assertFalse(Receipt.verifyFile(d))
        } finally { d.deleteRecursively() }
    }

    @Test fun receiptSurvivesUnterminatedLineAndNewlinesInAction() {
        val d = tmp()
        try {
            Receipt.append(d, "a\nb\tc", listOf("/s/1"), 1, 1000)
            File(d, Receipt.FILE).appendText("1\t") // scriere întreruptă
            Receipt.append(d, "delete", listOf("/s/2"), 2, 2000)
            val e = Receipt.load(d)
            assertEquals(2, e.size)
            assertEquals("a b c", e[0].action)
            assertTrue(Receipt.verify(e))
        } finally { d.deleteRecursively() }
    }

    @Test fun journalForecastAndGrowth() {
        val gb = 1024L * 1024 * 1024
        val a = Journal.Snap(0, 20 * gb, 64 * gb, mapOf("DCIM" to 5 * gb, "Download" to 2 * gb))
        val b = Journal.Snap(10 * day, 10 * gb, 64 * gb, mapOf("DCIM" to 14 * gb, "Download" to gb, "Movies" to gb))
        assertEquals(10, Journal.daysUntilFull(listOf(a, b)))
        assertEquals(listOf("DCIM" to 9 * gb, "Movies" to gb, "Download" to -gb), Journal.growth(a, b))
        assertNull(Journal.daysUntilFull(listOf(b, a.copy(ts = 20 * day))))
        assertNull(Journal.daysUntilFull(listOf(a, b.copy(ts = day))))
    }

    @Test fun journalRoundTripMergesCloseScans() {
        val d = tmp()
        try {
            Journal.record(d, Journal.Snap(day, 5, 10, mapOf("A|b=c" to 3L)))
            Journal.record(d, Journal.Snap(day + 1000, 4, 10, mapOf("DCIM" to 7L)))
            val all = Journal.record(d, Journal.Snap(3 * day, 3, 10, mapOf("DCIM" to 8L, "/" to 1L)))
            assertEquals(2, all.size)
            assertEquals(all, Journal.load(d))
            assertEquals(4L, all[0].free)
        } finally { d.deleteRecursively() }
    }

    @Test fun journalSummarizesTopLevelFolders() {
        val m = Journal.summarize(listOf(item("a.jpg", "/s/DCIM/Camera/a.jpg", 10, 1), item("b.jpg", "/s/DCIM/b.jpg", 5, 1), item("c.txt", "/s/c.txt", 2, 1), item("x", "/other/x", 9, 1)), "/s")
        assertEquals(mapOf("DCIM" to 15L, "/" to 2L), m)
    }

    @Test fun recipesParseAndMatch() {
        val rs = Recipes.parse(Recipes.DEFAULT + "\nbroken | what=1\nno conditions\n# c\nBig | larger=2K | name=IMG\n")
        assertEquals(5, rs.size)
        val now = 400 * day
        val apk = rs[0]
        assertTrue(Recipes.matches(apk, item("x.APK", "/s/Download/x.APK", 10, now - 31 * day), now))
        assertFalse(Recipes.matches(apk, item("x.apk", "/s/Download/x.apk", 10, now - 2 * day), now))
        assertFalse(Recipes.matches(apk, item("x.zip", "/s/Download/x.zip", 10, now - 90 * day), now))
        val big = rs[4]
        assertTrue(Recipes.matches(big, item("IMG_1.jpg", "/s/a/IMG_1.jpg", 4096, 0), now))
        assertFalse(Recipes.matches(big, item("IMG_1.jpg", "/s/a/IMG_1.jpg", 100, 0), now))
        assertFalse(Recipes.matches(rs[1], item("f.bin", "/s/Download/f.bin", 50L * 1024 * 1024, 0), now))
        assertEquals(20L * 1024 * 1024, Recipes.parseSize("20m"))
        assertNull(Recipes.parseSize("abc"))
    }

    @Test fun ritualPicksFiveYearsOrOldestYear() {
        val y = 365L * day
        val now = 50 * y
        val old = item("old.jpg", "/s/old.jpg", 1, now - 6 * y)
        val mid = item("mid.mp4", "/s/mid.mp4", 1, now - 2 * y)
        val doc = item("d.pdf", "/s/d.pdf", 1, now - 9 * y)
        assertEquals(listOf(old), Ritual.pick(listOf(mid, old, doc), now))
        assertEquals(listOf(mid), Ritual.pick(listOf(mid, item("new.jpg", "/s/new.jpg", 1, now - day)), now))
        assertTrue(Ritual.pick(listOf(doc), now).isEmpty())
    }

    @Test fun proofParsesSha256sumFormats() {
        val h1 = "a".repeat(64)
        val h2 = "B".repeat(64)
        val set = Proof.parseManifest("${Proof.DEVICE_TAG}abc\n$h1  DCIM/a.jpg\n$h2 *b.bin\nnot a line\n${"c".repeat(63)}  short\n")
        assertEquals(setOf(h1, h2.lowercase()), set)
        assertEquals("abc", Proof.deviceOf("${Proof.DEVICE_TAG}abc"))
        assertNull(Proof.deviceOf("$h1  x"))
        val f = File.createTempFile("proof", ".bin").apply { writeText("abc") }
        assertEquals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad", Proof.sha256(f))
        f.delete()
    }

    @Test fun utilityHeuristicSeparatesPaperFromPhotos() {
        val w = 64; val h = 64
        val paper = IntArray(w * h) { i -> val x = i % w; val y = i / w; if (y % 6 == 2 && x % 3 == 0 && x in 6..56) 30 else 235 }
        assertTrue(Utility.looksLikeDocument(paper, w, h, 0.05))
        assertFalse("colourful", Utility.looksLikeDocument(paper, w, h, 0.5))
        assertFalse("blank wall", Utility.looksLikeDocument(IntArray(w * h) { 240 }, w, h, 0.05))
        assertFalse("dark photo", Utility.looksLikeDocument(IntArray(w * h) { i -> if (i % 2 == 0) 20 else 120 }, w, h, 0.05))
    }

    @Test fun quarantineHoldsThenReleasesToTrash() {
        val base = tmp()
        try {
            val f = File(base, "DCIM/a.jpg").apply { parentFile!!.mkdirs(); writeText("x") }
            val g = File(base, "b.txt").apply { writeText("yy") }
            val moved = Quarantine.move(listOf(item("a.jpg", f.path, 1, 0), item("b.txt", g.path, 2, 0), item("o", "/elsewhere/o", 1, 0)), base, 1000)
            assertEquals(2, moved.size)
            assertFalse(f.exists())
            assertEquals(Trash.Info(2, 3), Quarantine.info(base))
            assertEquals(0, Quarantine.release(base, 1000 + Quarantine.HOLD_MS))
            assertEquals(1, Quarantine.release(base, 1001 + Quarantine.HOLD_MS))
            assertEquals(0, Quarantine.info(base).files)
            assertEquals(2, Trash.info(base).files)
            assertEquals(2, Trash.restoreLast(base).size)
            assertTrue(f.exists() && g.exists())
        } finally { base.deleteRecursively() }
    }

    @Test fun quarantineRestoreDoesNotOverwrite() {
        val base = tmp()
        try {
            val f = File(base, "a.txt").apply { writeText("old") }
            Quarantine.move(listOf(item("a.txt", f.path, 3, 0)), base, 5)
            f.writeText("new")
            assertTrue(Quarantine.restoreAll(base).isEmpty())
            assertEquals("new", f.readText())
            f.delete()
            assertEquals(1, Quarantine.restoreAll(base).size)
            assertEquals("old", f.readText())
        } finally { base.deleteRecursively() }
    }
}
