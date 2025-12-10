package com.example.randomquoteapp
import com.google.android.material.button.MaterialButton


import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.content.Intent

class MainActivity : AppCompatActivity() {

    private val quotes = QuoteRepository.quotes

    private val colors = listOf(
        0xFFEF5350.toInt(), // Red
        0xFFAB47BC.toInt(), // Purple
        0xFF5C6BC0.toInt(), // Indigo
        0xFF29B6F6.toInt(), // Light Blue
        0xFF26A69A.toInt(), // Teal
        0xFF66BB6A.toInt(), // Green
        0xFFFFCA28.toInt(), // Amber
        0xFFFF7043.toInt()  // Deep Orange
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val rootLayout = findViewById<android.widget.LinearLayout>(R.id.rootLayout)


        val quoteText = findViewById<TextView>(R.id.quoteText)
        val newQuoteButton = findViewById<MaterialButton>(R.id.newQuoteButton)
        val shareButton = findViewById<MaterialButton>(R.id.shareQuoteButton)

        newQuoteButton.setOnClickListener {
            val randomQuote = quotes.random()
            quoteText.text = randomQuote

            // Fade animation for the quote text
            fadeIn(quoteText)

            // Random background color
            val randomColor = colors.random()
            animateBackgroundColor(rootLayout, randomColor)

            // Random button color
            val buttonColor = colors.random()
            newQuoteButton.backgroundTintList = android.content.res.ColorStateList.valueOf(buttonColor)
        }

        shareButton.setOnClickListener {
            val currentQuote = quoteText.text.toString()

            if (currentQuote.isNotEmpty()) {
                val sendIntent = Intent().apply {
                    action = Intent.ACTION_SEND
                    putExtra(Intent.EXTRA_TEXT, currentQuote)
                    type = "text/plain"
                }
                startActivity(Intent.createChooser(sendIntent, "Share quote via"))
            }
        }
    }

    private fun fadeIn(view: android.view.View, duration: Long = 300) {
        view.alpha = 0f
        view.animate()
            .alpha(1f)
            .setDuration(duration)
            .start()
    }

    private fun animateBackgroundColor(view: android.view.View, newColor: Int) {
        val currentColor = (view.background as? android.graphics.drawable.ColorDrawable)?.color ?: 0xFFFFFFFF.toInt()

        val colorAnimation = android.animation.ValueAnimator.ofArgb(currentColor, newColor)
        colorAnimation.duration = 400 // milliseconds
        colorAnimation.addUpdateListener { animator ->
            view.setBackgroundColor(animator.animatedValue as Int)
        }
        colorAnimation.start()
    }
}