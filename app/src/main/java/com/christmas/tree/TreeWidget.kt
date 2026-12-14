
package com.christmas.tree

import android.appwidget.AppWidgetProvider
import android.appwidget.AppWidgetManager
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import java.util.Calendar

class TreeWidget : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        manager: AppWidgetManager,
        ids: IntArray
    ) {
        for (id in ids) {
            updateWidget(context, manager, id)
        }
        scheduleDaily(context)
    }

    override fun onEnabled(context: Context) {
        scheduleDaily(context)
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)

        if (intent.action == ACTION_DAILY) {
            val manager = AppWidgetManager.getInstance(context)
            val ids = manager.getAppWidgetIds(
                android.content.ComponentName(
                    context,
                    TreeWidget::class.java
                )
            )

            for (id in ids) {
                updateWidget(context, manager, id)
            }
        }
    }

    private fun updateWidget(
        context: Context,
        manager: AppWidgetManager,
        id: Int
    ) {
        val now = Calendar.getInstance()

        val target = Calendar.getInstance()
        target.add(Calendar.YEAR, 1)
        target.set(Calendar.MONTH, Calendar.JANUARY)
        target.set(Calendar.DAY_OF_MONTH, 1)
        target.set(Calendar.HOUR_OF_DAY, 0)
        target.set(Calendar.MINUTE, 0)
        target.set(Calendar.SECOND, 0)
        target.set(Calendar.MILLISECOND, 0)

        val today = Calendar.getInstance()
        today.set(Calendar.HOUR_OF_DAY, 0)
        today.set(Calendar.MINUTE, 0)
        today.set(Calendar.SECOND, 0)
        today.set(Calendar.MILLISECOND, 0)

        val days = ((target.timeInMillis - today.timeInMillis)
            / 86400000L).toInt()

        val month = now.get(Calendar.MONTH)
        val ornaments = if (month == Calendar.DECEMBER) {
            now.get(Calendar.DAY_OF_MONTH)
        } else {
            0
        }

        val decoration = buildString {
            repeat(ornaments) { index ->
                append(if (index % 2 == 0) "🔴 " else "🟡 ")
            }
        }

        val views = RemoteViews(
            context.packageName,
            R.layout.widget_tree
        )

        views.setTextViewText(
            R.id.countdown,
            "До Нового года: $days дней"
        )

        views.setTextViewText(
            R.id.ornaments,
            decoration
        )

        manager.updateAppWidget(id, views)
    }

    private fun scheduleDaily(context: Context) {
        val alarm = context.getSystemService(
            Context.ALARM_SERVICE
        ) as AlarmManager

        val intent = Intent(context, TreeWidget::class.java)
        intent.action = ACTION_DAILY

        val pending = PendingIntent.getBroadcast(
            context,
            100,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or
                PendingIntent.FLAG_IMMUTABLE
        )

        val next = Calendar.getInstance()
        next.add(Calendar.DAY_OF_YEAR, 1)
        next.set(Calendar.HOUR_OF_DAY, 0)
        next.set(Calendar.MINUTE, 5)
        next.set(Calendar.SECOND, 0)
        next.set(Calendar.MILLISECOND, 0)

        alarm.setInexactRepeating(
            AlarmManager.RTC,
            next.timeInMillis,
            AlarmManager.INTERVAL_DAY,
            pending
        )
    }

    companion object {
        const val ACTION_DAILY =
            "com.christmas.tree.ACTION_DAILY"
    }
}
