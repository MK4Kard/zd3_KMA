package com.bignerdranch.android.pr3_kma

import android.app.Activity
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class GenreActivity : Activity() {
    lateinit var array: Array<String>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_genre)

        val title = intent.getStringExtra("GENRE")

        if (title == "Драма") {
            array = resources.getStringArray(R.array.drama)
        }
        else if (title == "Комедия")
            array = resources.getStringArray(R.array.comedy)
        else if (title == "Боевик")
            array = resources.getStringArray(R.array.action)
        else if (title == "Фантастика")
            array = resources.getStringArray(R.array.scifi)
        else if (title == "Триллер")
            array = resources.getStringArray(R.array.triller)
        else if (title == "Детектив")
            array = resources.getStringArray(R.array.detective)


        val rec: RecyclerView = findViewById(R.id.recyclers)
        rec.layoutManager = GridLayoutManager(this, 2)
        rec.adapter = MovieRecycler(this, array) { movieTitle ->
            openInfoFragment(movieTitle)
        }
    }

    fun openInfoFragment(movieTitle: String) {
        val fragment = InfoMovieFragment.newInstance(movieTitle)

        fragmentManager.beginTransaction()
            .replace(R.id.fragment_layout, fragment)
            .addToBackStack(null)
            .commit()
    }
}