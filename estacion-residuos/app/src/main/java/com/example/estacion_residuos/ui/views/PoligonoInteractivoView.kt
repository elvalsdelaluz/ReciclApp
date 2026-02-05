package com.example.estacion_residuos.ui.views

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PointF
import android.graphics.RectF
import android.graphics.Region
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View

class PoligonoInteractivoView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {
    /*
    Responsabilidad:
    - recibe puntos normalizados
    - los dibuja
    - detecta click dentro
    - anima (titilar)
    No sabe nada de preguntas, quiz, viewmodels, nada.
    */

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#287258")
        style = Paint.Style.FILL
        alpha = 200
    }

    //Para puntear el borde
    private val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#17362B")
        style = Paint.Style.STROKE
        strokeWidth = 6f
        alpha = 255
        pathEffect = DashPathEffect(
            floatArrayOf(20f, 15f), // largo guión, espacio
            0f
        )
    }

    private val path = Path()
    private val region = Region()

    private var puntos: List<PointF> = emptyList()

    private var bordeAnimator: ValueAnimator? = null
    var onPoligonoClick: (() -> Unit)? = null

    fun setPuntosNormalizados(puntos: List<PointF>) {
        this.puntos = puntos
        recalcularPath()
        invalidate()
    }

    private fun recalcularPath() {
        path.reset()
        if (puntos.isEmpty()) return

        puntos.forEachIndexed { index, p ->
            val x = p.x * width
            val y = p.y * height
            if (index == 0) path.moveTo(x, y)
            else path.lineTo(x, y)
        }
        path.close()
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        recalcularPath()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        // Si algún día querés fill:
        //canvas.drawPath(path, fillPaint)

        // Borde punteado
        canvas.drawPath(path, borderPaint)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN) {

            val bounds = RectF()
            path.computeBounds(bounds, true)

            region.setPath(
                path,
                Region(
                    bounds.left.toInt(),
                    bounds.top.toInt(),
                    bounds.right.toInt(),
                    bounds.bottom.toInt()
                )
            )

            if (region.contains(event.x.toInt(), event.y.toInt())) {
                onPoligonoClick?.invoke()
                return true
            }
        }
        return false
    }

    fun startParpadeo() {
        bordeAnimator?.cancel()
        val bordeAnimator = ValueAnimator.ofInt(80, 255).apply {
            duration = 700
            repeatMode = ValueAnimator.REVERSE
            repeatCount = ValueAnimator.INFINITE
            addUpdateListener {
                borderPaint.alpha = it.animatedValue as Int
                invalidate()
            }
        }
        bordeAnimator.start()
    }

    fun stopParpadeo() {
        bordeAnimator?.cancel()
        bordeAnimator = null
        borderPaint.alpha = 255
        invalidate()
    }
}