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
import com.example.estacion_residuos.data.models.ZonaBosque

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
    private val path = Path()
    private val region = Region()
    private var puntos: List<PointF> = emptyList()
    private var bordeAnimator: ValueAnimator? = null
    var onPoligonoClick: (() -> Unit)? = null

    //PINCELES

    // Este pincel rellenará el lago con una "luz" muy sutil
    private val lightFillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        //color =  Color.parseColor("#339e9a53")
        style = Paint.Style.FILL
        // El secreto es este alpha bajo.
        // 0 es invisible, 255 es sólido.
        // Prueba valores entre 30 (muy sutil) y 80 (más lechoso).
        alpha = 40
    }

    //Para puntear el borde
    private val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        //color =  Color.parseColor("#339e9a53")
        style = Paint.Style.STROKE
        strokeWidth = 4f
        alpha = 60
        pathEffect = DashPathEffect(
            floatArrayOf(15f, 10f), // largo guión, espacio
            0f
        )
    }
    fun setPoligono(poligono: ZonaBosque) {
        this.puntos = poligono.puntos

        // 1. Limpiamos y validamos el color
        val colorHex = poligono.colorHex.trim()
        val colorFinal = try {
            if (colorHex.startsWith("#")) {
                Color.parseColor(colorHex)
            } else {
                Color.parseColor("#$colorHex")
            }
        } catch (e: Exception) {
            // Si el color falla, usamos un verde agua por defecto
            Color.rgb(72, 216, 122)
        }

        lightFillPaint.color = colorFinal
        borderPaint.color = colorFinal

        // Resetear alfas por defecto al cambiar de polígono
        lightFillPaint.alpha = 40
        borderPaint.alpha = 80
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
        if (puntos.isEmpty()) return
        canvas.drawPath(path, lightFillPaint)
        // Dibujamos en capas: Brillo -> Relleno -> Borde
        //canvas.drawPath(path, glowPaint)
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
        //return false
        return super.onTouchEvent(event)
    }

    fun startParpadeo() {
        bordeAnimator?.cancel()
        bordeAnimator = ValueAnimator.ofInt(50, 180).apply {
            duration = 1200
            repeatMode = ValueAnimator.REVERSE
            repeatCount = ValueAnimator.INFINITE
            addUpdateListener {
                val value = it.animatedValue as Int
                borderPaint.alpha = value
                lightFillPaint.alpha = value/2  // El resplandor parpadea más sutilmente
                invalidate()
            }
        }
        bordeAnimator?.start()
    }

    fun stopParpadeo() {
        bordeAnimator?.cancel()
        bordeAnimator = null
        lightFillPaint.alpha = 120
        borderPaint.alpha = 60
        invalidate()
    }
}