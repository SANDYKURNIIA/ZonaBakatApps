package com.example.latihan.ZonaBakatApp

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

class SemiCircleView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : View(context, attrs) {

    var percentage: Float = 30f // Ganti sesuai data
        set(value) {
            field = value
            invalidate()
        }

    private val paintBackground = Paint().apply {
        color = 0xFFE0E0E0.toInt()
        style = Paint.Style.STROKE
        strokeWidth = 40f
        isAntiAlias = true
    }

    private val paintForeground = Paint().apply {
        color = 0xFF3D5CFF.toInt()
        style = Paint.Style.STROKE
        strokeWidth = 40f
        isAntiAlias = true
        strokeCap = Paint.Cap.ROUND
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val padding = 40f
        val left = padding
        val top = padding
        val right = width - padding
        val bottom = height * 2 - padding
        val startAngle = 180f
        val sweepAngle = 180f

        // Background arc
        canvas.drawArc(left, top, right, bottom, startAngle, sweepAngle, false, paintBackground)

        // Foreground arc based on percentage
        val progressSweep = 180f * (percentage / 100f)
        canvas.drawArc(left, top, right, bottom, startAngle, progressSweep, false, paintForeground)
    }
}
