package com.ahmed.widgetstudio

import android.app.Activity
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class WidgetConfigActivity : Activity() {
    private var widgetId = AppWidgetManager.INVALID_APPWIDGET_ID
    private var color = Color.rgb(32, 38, 58)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setResult(RESULT_CANCELED)
        widgetId = intent.getIntExtra(
            AppWidgetManager.EXTRA_APPWIDGET_ID,
            AppWidgetManager.INVALID_APPWIDGET_ID
        )
        val template = intent.getStringExtra("template") ?: "Free"
        val defaults = when (template) {
            "Focus" -> "Focus" to "One task at a time"
            "Quote" -> "Keep going" to "Small steps matter"
            "Notes" -> "My notes" to "Tap to remember"
            else -> "My widget" to "Make it yours"
        }
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 32, 24, 24)
            setBackgroundColor(Color.rgb(15, 18, 28))
        }
        root.addView(TextView(this).apply {
            text = "Customize $template"
            textSize = 24f
            setTextColor(Color.WHITE)
        })
        val title = EditText(this).apply {
            setText(defaults.first)
            hint = "Title"
            setSingleLine()
        }
        val subtitle = EditText(this).apply {
            setText(defaults.second)
            hint = "Subtitle"
        }
        root.addView(title)
        root.addView(subtitle)
        root.addView(TextView(this).apply {
            text = "Background color"
            setTextColor(Color.WHITE)
            setPadding(0, 18, 0, 8)
        })
        listOf(
            "Midnight" to Color.rgb(32, 38, 58),
            "Purple" to Color.rgb(75, 45, 110),
            "Green" to Color.rgb(25, 92, 72),
            "Black" to Color.rgb(20, 20, 20)
        ).forEach { (label, value) ->
            root.addView(Button(this).apply {
                text = label
                setOnClickListener { color = value }
            })
        }
        root.addView(Button(this).apply {
            text = "Save widget"
            setOnClickListener {
                if (widgetId != AppWidgetManager.INVALID_APPWIDGET_ID) {
                    getSharedPreferences("widgets", MODE_PRIVATE).edit()
                        .putString("title_$widgetId", title.text.toString())
                        .putString("subtitle_$widgetId", subtitle.text.toString())
                        .putInt("color_$widgetId", color)
                        .apply()
                    val manager = AppWidgetManager.getInstance(this@WidgetConfigActivity)
                    StudioWidgetProvider.updateWidget(this@WidgetConfigActivity, manager, widgetId)
                    val result = Intent().putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, widgetId)
                    setResult(RESULT_OK, result)
                }
                finish()
            }
        })
        setContentView(root)
    }
}
