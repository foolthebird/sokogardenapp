package com.example.truham_sokogardenapp

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class AboutActivity : AppCompatActivity() {
    // Declaring the tts variable
    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Fetching the views by id
        val textview = findViewById<TextView>(R.id.textview)
        val speaknow = findViewById<Button>(R.id.speakbutton)

        // Creating and initializing tts
        tts = TextToSpeech(this) { status ->
            // Check if tts is available
            if (status == TextToSpeech.SUCCESS) {
                tts.language = Locale.US
            }
        }

        // Set onClickListener
        speaknow.setOnClickListener {
            // Accessing the text in textview
            val text = textview.text.toString()
            // Giving tts text to speak
            if (::tts.isInitialized) {
                tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
            }
        }
    }

    // Stopping the tts from speaking when we exit the app or activity
    override fun onDestroy() {
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
        super.onDestroy()
    }
}
