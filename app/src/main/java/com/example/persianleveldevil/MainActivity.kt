package com.example.persianleveldevil

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private var level = 1
    private lateinit var levelText: TextView
    private lateinit var messageText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(20, 20, 30))
        }

        val title = TextView(this).apply {
            text = "PERSIAN LEVEL DEVIL"
            textSize = 27f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        levelText = TextView(this).apply {
            text = "LEVEL 1"
            textSize = 30f
            setTextColor(Color.YELLOW)
            gravity = Gravity.CENTER
        }

        messageText = TextView(this).apply {
            text = "Are you ready?"
            textSize = 20f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val button = Button(this).apply {
            text = "START NEXT LEVEL"
            textSize = 18f
            setOnClickListener {
                level++
                levelText.text = "LEVEL $level"
                messageText.text = "Well done! Keep going!"
            }
        }

        layout.addView(title)
        layout.addView(levelText)
        layout.addView(messageText)
        layout.addView(button)

        setContentView(layout)
    }
}
