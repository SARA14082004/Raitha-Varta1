package com.example.raithavarta

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class TipAdapter(private val tips: List<Tip>) :
    RecyclerView.Adapter<TipAdapter.TipViewHolder>() {

    class TipViewHolder(inflater: LayoutInflater, parent: ViewGroup) :
        RecyclerView.ViewHolder(
            inflater.inflate(R.layout.item_tip, parent, false)
        ) {

        val txtTip: TextView = itemView.findViewById(R.id.txtFlashTip)
        val txtEmoji: TextView = itemView.findViewById(R.id.txtEmoji)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        return TipViewHolder(LayoutInflater.from(parent.context), parent)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        holder.txtTip.text = tips[position].content
        holder.txtEmoji.text = tips[position].icon
    }

    override fun getItemCount(): Int = tips.size
}