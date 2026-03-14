package com.example.laba3.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.laba3.R
import com.example.laba3.model.Tip
import com.example.laba3.ui.adapter.TipAdapter

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)

        val tips = createTips()

        val adapter = TipAdapter(tips) { tip ->

            val intent = Intent(this, DetailActivity::class.java)

            intent.putExtra("day", tip.day)
            intent.putExtra("title", tip.title)
            intent.putExtra("fullDescription", tip.fullDescription)
            intent.putExtra("imageResId", tip.imageResId)

            startActivity(intent)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun createTips(): List<Tip> {

        val tips = mutableListOf<Tip>()

        val themes = listOf(
            Triple(
                R.drawable.ic_book,
                getString(R.string.reading_short),
                getString(R.string.reading_full)
            ),
            Triple(
                R.drawable.ic_fitness,
                getString(R.string.fitness_short),
                getString(R.string.fitness_full)
            ),
            Triple(
                R.drawable.ic_meditation,
                getString(R.string.meditation_short),
                getString(R.string.meditation_full)
            ),
            Triple(
                R.drawable.ic_time,
                getString(R.string.time_short),
                getString(R.string.time_full)
            ),
            Triple(
                R.drawable.ic_idea,
                getString(R.string.idea_short),
                getString(R.string.idea_full)
            )
        )

        for (i in 1..30) {

            val theme = themes[(i - 1) % themes.size]

            tips.add(
                Tip(
                    day = i,
                    title = getString(R.string.day_format, i),
                    shortDescription = theme.second,
                    fullDescription = theme.third,
                    imageResId = theme.first
                )
            )
        }

        return tips
    }

}
