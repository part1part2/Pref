package com.example.pref

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso
import java.util.ArrayList

// (Langkah 13)
class adapterRecView (private val listWayang: ArrayList<dcWayang>): RecyclerView
.Adapter<adapterRecView.ListViewHolder> () {

    // (Langkah 41)
    private lateinit var onItemClickCallback: OnItemClickCallback

    // (Langkah 44)
    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    // (Langkah 16)
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ListViewHolder {
        val view: View = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recycler, parent, false)
        return ListViewHolder(view)
    }

    // (Langkah 17)
    override fun getItemCount(): Int {
        return listWayang.size
    }

    // (Langkah 18, 31, 45, 64)
    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val wayang = listWayang[position]

        holder.namawayang.setText(wayang.nama)
        holder.karakterWayang.setText(wayang.karakter)
        holder.deskripsiWayang.setText(wayang.deskripsi)

        // (Langkah 31)
        Picasso.get()
            .load(wayang.foto)
            .resize(100, 100)
            .into(holder.gambarWayang)

        // (Langkah 45)
        holder.gambarWayang.setOnClickListener {
            onItemClickCallback.onItemClicked(listWayang[holder.adapterPosition])
        }

        // (Langkah 64)
        holder.btnHapus.setOnClickListener {
            onItemClickCallback.delData(position)
        }
    }

    // (Langkah 14 & 63)
    inner class ListViewHolder(view: View): RecyclerView.ViewHolder(view) {
        val namawayang = view.findViewById<TextView>(R.id.namaWayang)
        val karakterWayang = view.findViewById<TextView>(R.id.karakterWayang)
        val deskripsiWayang = view.findViewById<TextView>(R.id.deskripsiWayang)
        val gambarWayang = view.findViewById<ImageView>(R.id.gambarWayang)
        val btnHapus = view.findViewById<Button>(R.id.btnHapus)
    }

    // (Langkah 43 & 62)
    interface OnItemClickCallback {
        fun onItemClicked(data: dcWayang)
        fun delData(pos: Int)
    }
}