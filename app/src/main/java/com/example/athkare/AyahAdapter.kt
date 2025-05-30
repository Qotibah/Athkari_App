package com.example.athkare

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
class AyahAdapter(private val ayahs: List<Ayah>) : RecyclerView.Adapter<AyahAdapter.AyahViewHolder>() {

    class AyahViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ayahText: TextView = itemView.findViewById(R.id.ayahText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AyahViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_ayah, parent, false)
        return AyahViewHolder(view)
    }

    override fun onBindViewHolder(holder: AyahViewHolder, position: Int) {
        holder.ayahText.text = ayahs[position].text
    }

    override fun getItemCount(): Int = ayahs.size
}
