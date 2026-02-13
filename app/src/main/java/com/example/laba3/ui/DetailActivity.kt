package com.example.laba3.ui

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.laba3.R

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val tvDay: TextView = findViewById(R.id.tvDetailDay)
        val tvTitle: TextView = findViewById(R.id.tvDetailTitle)
        val ivImage: ImageView = findViewById(R.id.ivDetailImage)
        val tvFullDescription: TextView =
            findViewById(R.id.tvDetailFullDescription)

        val day = intent.getIntExtra("day", 0)
        val title = intent.getStringExtra("title")
        val fullDescription = intent.getStringExtra("fullDescription")
        val imageResId = intent.getIntExtra("imageResId", 0)

        tvDay.text = getString(R.string.day_format, day)
        tvTitle.text = title
        tvFullDescription.text = fullDescription
        ivImage.setImageResource(imageResId)
    }
}
