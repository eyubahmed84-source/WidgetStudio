package com.ahmed.widgetstudio

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 40, 28, 24)
            setBackgroundColor(Color.rgb(15, 18, 28))
        }
        root.addView(TextView(this).apply {
            text = "Widget Studio"
            textSize = 28f
            setTextColor(Color.WHITE)
        })
        root.addView(TextView(this).apply {
            text = "Choose a starter design, then add it to your home screen."
            textSize = 15f
            setTextColor(Color.LTGRAY)
            setPadding(0, 12, 0, 24)
        })
        val templates = listOf(
            "Free" to "Your widget",
            "Focus" to "Stay focused",
            "Quote" to "One step at a time",
            "Notes" to "Quick notes"
        )
        templates.forEach { (name, subtitle) ->
            root.addView(Button(this).apply {
                text = "$name  ·  $subtitle"
                setOnClickListener {
                    startActivity(Intent(this@MainActivity, WidgetConfigActivity::class.java)
                        .putExtra("template", name))
                }
            }, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = 10 })
        }
        root.addView(TextView(this).apply {
            text = "To place a widget: long-press your home screen → Widgets → Widget Studio."
            setTextColor(Color.LTGRAY)
            textSize = 13f
            gravity = Gravity.CENTER
            setPadding(0, 24, 0, 0)
        })
        setContentView(root)
    }
}
