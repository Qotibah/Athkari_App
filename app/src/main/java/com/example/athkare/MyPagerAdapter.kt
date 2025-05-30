package com.example.athkare


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class MyPagerAdapter(private val layouts: List<Int>) : RecyclerView.Adapter<MyPagerAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // Inflate the correct layout based on the viewType
        val view = LayoutInflater.from(parent.context).inflate(viewType, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        // No specific binding required for static layouts
    }
    override fun getItemCount(): Int = layouts.size

    override fun getItemViewType(position: Int): Int {
        // Return the correct layout for the current position
        return layouts[position]
    }
}
