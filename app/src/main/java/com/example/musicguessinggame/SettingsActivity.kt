package com.example.musicguessinggame

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.parseColor("#3F51B5"))
        }

        val textView = TextView(this).apply {
            text = "Settings Screen"
            textSize = 30f
            setTextColor(Color.WHITE)
        }

        layout.addView(textView)
        setContentView(layout)
    }
}