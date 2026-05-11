package com.shilpakala.showcase

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class SculptureAdapter(
    private val sculptures: List<Sculpture>,
    private val isHorizontal: Boolean = false,
    private val onItemClick: (Sculpture) -> Unit
) : RecyclerView.Adapter<SculptureAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.ivSculpture)
        val name: TextView = view.findViewById(R.id.tvSculptureName)
        val price: TextView = view.findViewById(R.id.tvSculpturePrice)
        val id: TextView = view.findViewById(R.id.tvSculptureId)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layout = if (isHorizontal) R.layout.item_sculpture_horizontal else R.layout.item_sculpture_grid
        val view = LayoutInflater.from(parent.context).inflate(layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val s = sculptures[position]
        Glide.with(holder.itemView.context)
            .load(s.imageRes)
            .centerCrop()
            .into(holder.image)
        holder.name.text = s.name
        holder.price.text = s.price
        holder.id.text = "ID: ${s.id}"
        holder.itemView.setOnClickListener { onItemClick(s) }
    }

    override fun getItemCount() = sculptures.size
}