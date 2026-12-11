package tf.trom.lustrum

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory

object UtilityScan {
    /** true dacă poza arată a document; null dacă nu poate fi citită. */
    fun analyze(ctx: Context, item: Item): Boolean? = try {
        val b = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        item.open(ctx)?.use { BitmapFactory.decodeStream(it, null, b) }
        var s = 1
        while (maxOf(b.outWidth, b.outHeight) / (s * 2) >= 256) s *= 2
        val o = BitmapFactory.Options().apply { inSampleSize = s; inPreferredConfig = Bitmap.Config.ARGB_8888 }
        val bmp = item.open(ctx)?.use { BitmapFactory.decodeStream(it, null, o) }
        if (bmp == null) null else {
            val w = bmp.width
            val h = bmp.height
            val px = IntArray(w * h)
            bmp.getPixels(px, 0, w, 0, 0, w, h)
            bmp.recycle()
            var sat = 0.0
            val g = IntArray(px.size) { i ->
                val p = px[i]
                val r = (p shr 16) and 255
                val gr = (p shr 8) and 255
                val bl = p and 255
                val mx = maxOf(r, gr, bl)
                val mn = minOf(r, gr, bl)
                if (mx > 0) sat += (mx - mn).toDouble() / mx
                (0.299 * r + 0.587 * gr + 0.114 * bl).toInt()
            }
            Utility.looksLikeDocument(g, w, h, if (px.isEmpty()) 1.0 else sat / px.size)
        }
    } catch (t: Throwable) {
        null
    }
}
