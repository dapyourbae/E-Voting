package com.kpu.pendataan.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.kpu.pendataan.data.Pemilih
import com.kpu.pendataan.databinding.ItemPemilihBinding

class PemilihAdapter(
    private val items: List<Pemilih>,
    private val onClick: (Pemilih) -> Unit
) : RecyclerView.Adapter<PemilihAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemPemilihBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPemilihBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvNama.text = item.nama
        holder.binding.tvNik.text = "NIK: ${item.nik}"
        holder.itemView.setOnClickListener { onClick(item) }
    }

    override fun getItemCount() = items.size
}
