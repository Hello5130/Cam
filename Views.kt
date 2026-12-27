package com.xpanmode.app

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Outline
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.ViewOutlineProvider
import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.view.TextureView
import java.util.Locale
import kotlin.math.min
import kotlin.math.roundToInt

const val ORANGE = 0xFFF47B20.toInt()

abstract class XView(ctx: Context) : View(ctx) {
    var classic: Boolean = true
        set(v) { field = v; invalidate() }
    protected val p = Paint(Paint.ANTI_ALIAS_FLAG)
    protected fun d(v: Float): Float = v * resources.displayMetrics.density
}

/** Nền trang trí: khung viền, đường gờ kim loại, chữ HASSELBLAD, biểu tượng máy ảnh (chỉ giao diện Hasselblad). */
class DecorView(ctx: Context) : XView(ctx) {
    val vf = RectF()
    var safeL = 0f
    private val logoFace = Typeface.create(Typeface.SERIF, Typeface.BOLD_ITALIC)

    override fun onDraw(c: Canvas) {
        if (!classic) return
        val w = width.toFloat()
        val h = height.toFloat()
        val cx = vf.centerX()
        p.style = Paint.Style.FILL
        p.color = 0xFF070708.toInt()
        c.drawRoundRect(vf.left - d(5f), vf.top - d(5f), vf.right + d(5f), vf.bottom + d(5f), d(8f), d(8f), p)

        p.style = Paint.Style.STROKE
        p.strokeWidth = d(1.2f)
        p.color = 0xFF38383C.toInt()
        val y1 = h * 0.085f
        val y2 = h * 0.145f
        val k = w * 0.03f
        val half = w * 0.16f
        val top = Path()
        top.moveTo(w * 0.12f, y1); top.lineTo(cx - half - k, y1); top.lineTo(cx - half, y2)
        top.lineTo(cx + half, y2); top.lineTo(cx + half + k, y1); top.lineTo(w, y1)
        c.drawPath(top, p)
        val b1 = h * 0.915f
        val b2 = h * 0.855f
        val bot = Path()
        bot.moveTo(w * 0.12f, b1); bot.lineTo(cx - half - k, b1); bot.lineTo(cx - half, b2)
        bot.lineTo(cx + half, b2); bot.lineTo(cx + half + k, b1); bot.lineTo(w, b1)
        c.drawPath(bot, p)

        val txt = "HASSELBLAD"
        p.style = Paint.Style.FILL
        p.typeface = logoFace
        p.textSize = h * 0.052f
        p.letterSpacing = 0.28f
        p.textAlign = Paint.Align.CENTER
        val tw = p.measureText(txt)
        p.color = 0xFF2A2A2D.toInt()
        c.drawRoundRect(cx - tw / 2 - d(10f), y1 - h * 0.036f, cx + tw / 2 + d(10f), y1 + h * 0.036f, d(3f), d(3f), p)
        p.color = 0xFFD2D2D4.toInt()
        c.drawText(txt, cx, y1 + h * 0.017f, p)
        p.typeface = Typeface.DEFAULT
        p.letterSpacing = 0f
        p.textAlign = Paint.Align.LEFT

        // biểu tượng máy ảnh góc dưới trái
        val ix = safeL + w * 0.033f
        val iy = h * 0.91f
        val s = h * 0.03f
        p.style = Paint.Style.STROKE
        p.strokeWidth = d(1.6f)
        p.color = Color.WHITE
        c.drawRoundRect(ix - s * 1.4f, iy - s * 0.9f, ix + s * 1.4f, iy + s * 1.1f, d(3f), d(3f), p)
        c.drawCircle(ix, iy + s * 0.1f, s * 0.6f, p)
        c.drawLine(ix - s * 0.6f, iy - s * 0.9f, ix - s * 0.4f, iy - s * 1.25f, p)
        c.drawLine(ix - s * 0.4f, iy - s * 1.25f, ix + s * 0.4f, iy - s * 1.25f, p)
        c.drawLine(ix + s * 0.4f, iy - s * 1.25f, ix + s * 0.6f, iy - s * 0.9f, p)
    }
}

/** Các vạch góc / cạnh của khung ngắm + viền mờ (giao diện tối giản) hoặc tối dần phía dưới (Hasselblad). */
class FrameOverlayView(ctx: Context) : XView(ctx) {
    private val path = Path()

   