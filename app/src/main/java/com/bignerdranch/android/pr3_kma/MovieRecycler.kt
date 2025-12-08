package com.bignerdranch.android.pr3_kma

import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.toolbox.StringRequest
import com.android.volley.Request
import com.android.volley.toolbox.Volley
import com.squareup.picasso.Picasso
import org.json.JSONObject

class MovieRecycler(val context: Context, val list: Array<String>,
                    val onDetailsClick: (String) -> Unit) : RecyclerView.Adapter<MovieRecycler.MyVH>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieRecycler.MyVH {
        val root = LayoutInflater.from(context).inflate(R.layout.list_item, parent, false)
        return MyVH(root)
    }

    class MyVH(val itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.image)
        val title: TextView = itemView.findViewById(R.id.title)
        val descr: TextView = itemView.findViewById(R.id.description)
        val details_btn: TextView = itemView.findViewById(R.id.btn_details)
    }

    override fun onBindViewHolder(holder: MyVH, position: Int) {
        val movieTitle = list[position]
        holder.title.text = ""
        holder.descr.text = ""

        getResult(movieTitle) { title, plot, poster ->
            holder.title.text = title
            holder.descr.text = plot

            Picasso.get()
                .load(poster)
                .into(holder.imageView)
        }

        holder.details_btn.setOnClickListener {
            onDetailsClick(movieTitle)
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    fun getResult(movie: String, callback: (String, String, String) -> Unit) {
        var url="https://www.omdbapi.com/?apikey=6d1bf815&t="+movie;
        val queue = Volley.newRequestQueue(context)
        val stringRequest = StringRequest(
            Request.Method.GET,
            url,
            {
                    response->
                val obj = JSONObject(response)
                val t = obj.getString("Title")
                val d = obj.getString("Plot")
                val img = obj.getString("Poster")

                callback(t, d, img)
            },
            {
                Log.d("MyLog","Volley error: $it")
            }
        )
        queue.add(stringRequest)
    }
}
