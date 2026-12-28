package com.mindcraft.fouryear

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(12, 18, 15)
        window.navigationBarColor = Color.rgb(12, 18, 15)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 32, 24, 32)
            setBackgroundColor(Color.rgb(12, 18, 15))
        }

        val title = TextView(this).apply {
            text = "MINDCRAFT 4YEAR"
            textSize = 28f
            setTextColor(Color.rgb(100, 230, 155))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "LEARN • FOCUS • GROW"
            textSize = 14f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val welcome = TextView(this).apply {
            text = "\nWelcome to MINDCRAFT!\n\nYour Learning Journey Starts Here."
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(welcome)

        setContentView(root)
    }
}