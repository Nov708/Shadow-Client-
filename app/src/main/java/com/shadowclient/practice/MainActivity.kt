package com.shadowclient.practice

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private lateinit var status: TextView
    private var clicks = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 32, 24, 24)
            setBackgroundColor(Color.rgb(15, 18, 28))
        }
        val title = TextView(this).apply {
            text = "SHADOW CLIENT"
            textSize = 28f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        val subtitle = TextView(this).apply {
            text = "MCPE 1.26.60 • Offline PvP Practice"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }
        status = TextView(this).apply {
            text = "Choose a training mode."
            textSize = 16f
            setTextColor(Color.rgb(120, 220, 180))
            gravity = Gravity.CENTER
            setPadding(8, 24, 8, 24)
        }
        root.addView(title)
        root.addView(subtitle)
        root.addView(status)

        addMode(root, "ESP Radar Simulator", "Radar practice demo: scan the training arena.")
        addMode(root, "Aim Assist Trainer", "Aim trainer ready: follow the on-screen target in practice.")
        addMode(root, "Aimbot-style Aim Trainer", "Target-acquisition drill started. This does not control Minecraft.")
        addMode(root, "Auto Clicker Simulator", "Tap the button below to count practice clicks.")
        val clickButton = Button(this).apply {
            text = "PRACTICE CLICK"
            setOnClickListener {
                clicks++
                status.text = "Practice clicks: $clicks"
            }
        }
        root.addView(clickButton)
        addMode(root, "Scaffold Practice", "Bridge-building practice checklist opened.")
        addMode(root, "Auto Bridge Practice", "Practice route loaded: build safely in the training sandbox.")

        val note = TextView(this).apply {
            text = "Standalone training app only. No Minecraft injection, multiplayer automation, or game-file modification."
            textSize = 12f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(8, 20, 8, 0)
        }
        root.addView(note)
        setContentView(ScrollView(this).apply { addView(root) })
    }

    private fun addMode(root: LinearLayout, label: String, message: String) {
        val button = Button(this).apply {
            text = label
            setOnClickListener { status.text = message }
        }
        root.addView(button)
    }
}
