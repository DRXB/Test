package com.example.musicguessinggame

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val rootLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL  // Stack items vertically
            gravity = Gravity.CENTER  // Center items horizontally and vertically
            setBackgroundColor(Color.parseColor("#121212"))
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT
            )
        }

        // function to create buttons
        fun createButton(text: String): Button {
            return Button(this).apply {
                this.text = text
                textSize = 18f  // button text size
                setTextColor(Color.WHITE)
                setBackgroundColor(Color.parseColor("#1E88E5"))  // Blue
                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                params.setMargins(0, 30, 0, 30)  // space between buttons
                layoutParams = params
            }
        }

        // main menu buttons
        val playButton = createButton("Play")
        val gameModesButton = createButton("Game Modes")
        val settingsButton = createButton("Settings")

        // link to game screen
        playButton.setOnClickListener {
            startActivity(Intent(this, GameActivity::class.java))
        }

        // link to game modes
        gameModesButton.setOnClickListener {
            startActivity(Intent(this, GameModeActivity::class.java))
        }

        // link to settings
        settingsButton.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        rootLayout.apply {
            addView(playButton)
            addView(gameModesButton)
            addView(settingsButton)
        }

        setContentView(rootLayout)
    }
}