package com.ahmed.widgetstudio

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.widget.RemoteViews

class StudioWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        appWidgetIds.forEach { updateWidget(context, appWidgetManager, it) }
    }

    companion object {
        fun updateWidget(context: Context, manager: AppWidgetManager, widgetId: Int) {
            val prefs = context.getSharedPreferences("widgets", Context.MODE_PRIVATE)
            val title = prefs.getString("title_$widgetId", "My widget") ?: "My widget"
            val subtitle = prefs.getString("subtitle_$widgetId", "Make it yours") ?: "Make it yours"
            val color = prefs.getInt("color_$widgetId", Color.rgb(32, 38, 58))
            val views = RemoteViews(context.packageName, R.layout.studio_widget).apply {
                setTextViewText(R.id.widget_title, title)
                setTextViewText(R.id.widget_subtitle, subtitle)
                setInt(R.id.widget_root, "setBackgroundColor", color)
                val intent = PendingIntent.getActivity(
                    context, widgetId,
                    Intent(context, MainActivity::class.java),
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                setOnClickPendingIntent(R.id.widget_root, intent)
            }
            manager.updateAppWidget(widgetId, views)
        }
    }
}
