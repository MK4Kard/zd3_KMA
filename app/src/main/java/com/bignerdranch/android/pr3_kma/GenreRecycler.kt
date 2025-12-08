package com.bignerdranch.android.pr3_kma

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class GenreRecycler(val context: Context, val list: ArrayList<Genres>) : RecyclerView.Adapter<GenreRecycler.MyVH>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GenreRecycler.MyVH {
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
        holder.imageView.setImageResource(list[position].image)
        holder.title.setText(list[position].title)
        holder.descr.setText(list[position].text)

        holder.details_btn.setOnClickListener {
            val intent = Intent(context, GenreActivity::class.java)
            intent.putExtra("GENRE", holder.title.text)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }
}