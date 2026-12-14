package com.christmas.tree

import android.app.Activity
import android.os.Bundle
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Color
import android.view.View
import java.util.Calendar

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(TreeView())
    }

    inner class TreeView : View(this) {

        private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)

            canvas.drawColor(Color.rgb(12, 38, 29))

            val w = width.toFloat()
            val h = height.toFloat()

            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val day = calendar.get(Calendar.DAY_OF_YEAR)

            val newYear = Calendar.getInstance()
            newYear.set(year + 1, Calendar.JANUARY, 1)
            newYear.set(Calendar.HOUR_OF_DAY, 0)
            newYear.set(Calendar.MINUTE, 0)
            newYear.set(Calendar.SECOND, 0)

            val remaining = ((newYear.timeInMillis -
                calendar.timeInMillis) / 86400000L).toInt()

            paint.color = Color.WHITE
            paint.textAlign = Paint.Align.CENTER
            paint.textSize = 34f
            canvas.drawText(
                "До Нового года",
                w / 2,
                100f,
                paint
            )

            paint.textSize = 48f
            paint.color = Color.rgb(255, 215, 100)
            canvas.drawText(
                "$remaining дней!",
                w / 2,
                165f,
                paint
            )

            val cx = w / 2
            val top = h * 0.30f

            paint.color = Color.rgb(110, 190, 105)

            for (i in 0..2) {
                val y = top + i * 120
                val size = 100 + i * 55

                val path = android.graphics.Path()
                path.moveTo(cx, y)
                path.lineTo(cx - size, y + 145)
                path.lineTo(cx + size, y + 145)
                path.close()

                canvas.drawPath(path, paint)
            }

            paint.color = Color.rgb(115, 65, 35)
            canvas.drawRect(
                cx - 30, top + 400,
                cx + 30, top + 480, paint
            )

            paint.textSize = 55f
            paint.color = Color.YELLOW
            canvas.drawText("★", cx, top - 5, paint)

            val ornaments = day.coerceAtMost(30)

            for (i in 0 until ornaments) {
                val x = cx + ((i * 73) % 170 - 85)
                val y = top + 65 + ((i * 47) % 330)

                paint.color = if (i % 2 == 0)
                    Color.RED else Color.rgb(255, 205, 40)

                canvas.drawCircle(
                    x.toFloat(),
                    y.toFloat(),
                    12f,
                    paint
                )
            }
        }
    }
}
