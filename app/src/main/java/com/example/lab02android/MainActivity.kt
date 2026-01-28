package com.example.lab02android

import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var days: List<TextView>
    private var currentDayIndex = 0   // 0 = понедельник

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnClear = findViewById<Button>(R.id.btnClear)

        days = listOf(
            findViewById(R.id.day1),
            findViewById(R.id.day2),
            findViewById(R.id.day3),
            findViewById(R.id.day4),
            findViewById(R.id.day5),
            findViewById(R.id.day6),
            findViewById(R.id.day7)
        )

        btnSave.setOnClickListener {
            if (currentDayIndex >= days.size) return@setOnClickListener

            val rating = ratingBar.rating.toInt()
            if (rating == 0) return@setOnClickListener

            val color = getColorForRating(rating)
            days[currentDayIndex].setBackgroundColor(color)

            currentDayIndex++
        }

        btnClear.setOnClickListener {
            for (day in days) {
                day.setBackgroundColor(Color.parseColor("#E0E0E0"))
            }
            currentDayIndex = 0
            ratingBar.rating = 0f
        }
    }

    private fun getColorForRating(rating: Int): Int {
        return when (rating) {
            1 -> Color.parseColor("#F44336") // красный
            2 -> Color.parseColor("#FF9800") // оранжевый
            3 -> Color.parseColor("#FFC107") // жёлтый
            4 -> Color.parseColor("#8BC34A") // салатовый
            5 -> Color.parseColor("#4CAF50") // зелёный
            else -> Color.GRAY
        }
    }
}
