package com.example.mycourse

import com.example.mycourse.Materi
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mycourse.databinding.ItemMateriBinding

typealias OnClickMateri = (Materi) -> Unit

class MateriAdapter(
    private val listMateri: List<Materi>,
    private val onClickMateri: OnClickMateri
) : RecyclerView.Adapter<MateriAdapter.ItemMateriViewHolder>() {

    // handle bagaimana UI tiap item akan di tampilkan
    inner class ItemMateriViewHolder(private val binding: ItemMateriBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(data: Materi) {
            with(binding) {
                txtJudul.text = data.judul
                txtDeskripsi.text = data.deskripsi
                txtTanggal.text = data.tanggal
                root.setOnClickListener {
                    onClickMateri(data)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):
            ItemMateriViewHolder {
        val binding = ItemMateriBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ItemMateriViewHolder(binding)
    }

    override fun getItemCount(): Int = listMateri.size

    override fun onBindViewHolder(holder: ItemMateriViewHolder, position: Int) {
        holder.bind(listMateri[position])
    }
}
