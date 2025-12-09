package com.bignerdranch.android.pr3_kma

import android.os.Bundle
import android.app.Fragment
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.squareup.picasso.Picasso
import org.json.JSONObject

class InfoMovieFragment : Fragment() {
    lateinit var movieTitle: String
    companion object {
        private const val ARG_TITLE = "movie_title"

        fun newInstance(title: String): InfoMovieFragment {
            val fragment = InfoMovieFragment()
            val bundle = Bundle()
            bundle.putString(ARG_TITLE, title)
            fragment.arguments = bundle
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        movieTitle = arguments?.getString(ARG_TITLE).toString()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_info_movie, container, false)

        val t = view.findViewById<TextView>(R.id.title)
        val rate = view.findViewById<TextView>(R.id.rated)
        val rel = view.findViewById<TextView>(R.id.year)
        val run = view.findViewById<TextView>(R.id.runtime)
        val genre = view.findViewById<TextView>(R.id.genre)
        val direct = view.findViewById<TextView>(R.id.director)
        val write = view.findViewById<TextView>(R.id.writer)
        val act = view.findViewById<TextView>(R.id.actors)
        val pl = view.findViewById<TextView>(R.id.description)
        val img = view.findViewById<ImageView>(R.id.image)

        getResult(movieTitle.toString()) { title, rated, release, runtime,
                                           genres, director, writer, actors, plot, poster ->
            t.text = title
            rate.text = "Рейтинг: $rated"
            rel.text = "Вышел: $release"
            run.text = "Продолжительность: $runtime"
            genre.text = "Жанры: $genres"
            direct.text = "Режиссер: $director"
            write.text = "Сценарист: $writer"
            act.text = "Актеры: $actors"
            pl.text = plot
            Picasso.get()
                .load(poster)
                .into(img)
        }

        return view
    }

    fun getResult(movie: String, callback: (String, String, String,
         String, String, String, String, String, String, String) -> Unit) {
        var url="https://www.omdbapi.com/?apikey=6d1bf815&t="+movie;
        val queue = Volley.newRequestQueue(context)
        val stringRequest = StringRequest(
            Request.Method.GET,
            url,
            {
                    response->
                val obj = JSONObject(response)
                val t = obj.getString("Title")
                val rated = obj.getString("Rated")
                val release = obj.getString("Released")
                val run = obj.getString("Runtime")
                val genre = obj.getString("Genre")
                val director = obj.getString("Director")
                val writer = obj.getString("Writer")
                val actors = obj.getString("Actors")
                val d = obj.getString("Plot")
                val img = obj.getString("Poster")

                callback(t, rated, release, run, genre,
                    director, writer, actors, d, img)
            },
            {
                Log.d("MyLog","Volley error: $it")
            }
        )
        queue.add(stringRequest)
    }
}