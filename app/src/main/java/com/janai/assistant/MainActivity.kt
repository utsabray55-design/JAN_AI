package com.janai.assistant

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private lateinit var messages: LinearLayout
    private lateinit var input: EditText

    private val bg = Color.rgb(7, 17, 31)
    private val green = Color.rgb(0, 214, 160)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(18, 16, 18, 12)
        }

        val header = TextView(this).apply {
            text = "JAN AI"
            textSize = 27f
            setTextColor(green)
            gravity = Gravity.CENTER
            setPadding(8, 18, 8, 8)
            typeface = android.graphics.Typeface.DEFAULT_BOLD
        }

        val subtitle = TextView(this).apply {
            text = "YOUR PERSONAL AI ASSISTANT"
            textSize = 11f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 18)
        }

        messages = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(4, 12, 4, 12)
        }

        val scroll = ScrollView(this).apply {
            addView(messages)
            isFillViewport = true
        }

        val welcome = TextView(this).apply {
            text = "হ্যালো! আমি JAN AI।\n\nতোমার ব্যক্তিগত AI Assistant.\n\nএখন আমার প্রাথমিক ইন্টারফেস প্রস্তুত।"
            textSize = 17f
            setTextColor(Color.WHITE)
            setPadding(16, 18, 16, 18)
            setBackgroundColor(Color.rgb(20, 37, 54))
        }

        messages.addView(welcome)

        val bottom = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        input = EditText(this).apply {
            hint = "এখানে লিখুন..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            textSize = 15f
            setSingleLine(true)
            setPadding(14, 8, 14, 8)
            setBackgroundColor(Color.rgb(24, 40, 56))
        }

        val send = Button(this).apply {
            text = "SEND"
            setTextColor(Color.BLACK)
            setBackgroundColor(green)
            setOnClickListener { sendMessage() }
        }

        bottom.addView(input, LinearLayout.LayoutParams(0, 55, 1f))
        bottom.addView(send, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            55
        ))

        root.addView(header)
        root.addView(subtitle)
        root.addView(scroll, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
        ))
        root.addView(bottom)

        setContentView(root)
    }

    private fun sendMessage() {
        val message = input.text.toString().trim()
        if (message.isEmpty()) return

        addMessage("তুমি: $message", green)

        addMessage(
            "JAN AI: তোমার বার্তা পেয়েছি। AI ইঞ্জিন এখনো সংযুক্ত করা হয়নি।",
            Color.WHITE
        )

        input.text.clear()
    }

    private fun addMessage(text: String, color: Int) {
        val view = TextView(this).apply {
            this.text = text
            textSize = 16f
            setTextColor(color)
            setPadding(14, 12, 14, 12)
        }

        messages.addView(view)
    }
}
