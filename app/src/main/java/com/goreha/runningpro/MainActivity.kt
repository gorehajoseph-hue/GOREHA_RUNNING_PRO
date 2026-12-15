package com.goreha.runningpro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val navy = Color.rgb(12, 22, 40)
        val cyan = Color.rgb(42, 220, 205)
        val white = Color.WHITE
        val muted = Color.rgb(170, 190, 210)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 32, 28, 32)
            setBackgroundColor(navy)
        }

        fun addText(
            value: String,
            size: Float,
            color: Int,
            bold: Boolean = false
        ) {
            val text = TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
                if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
                setPadding(8, 12, 8, 12)
            }
            root.addView(
                text,
                LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
            )
        }

        addText("GOREHA", 18f, cyan, true)
        addText("RUNNING PRO", 30f, white, true)
        addText("YOUR RUN. YOUR PROGRESS.", 12f, muted)

        addText("0.00 KM", 42f, cyan, true)
        addText("DISTANCE", 12f, muted)

        addText("00:00:00", 34f, white, true)
        addText("ELAPSED TIME", 12f, muted)

        addText("PACE       --:-- /KM", 18f, white, true)
        addText("SPEED      -- KM/H", 18f, white, true)

        addText("GPS ENGINE: NOT STARTED", 13f, cyan, true)
        addText("Offline running tracker", 14f, muted)

        setContentView(root)
    }
}
