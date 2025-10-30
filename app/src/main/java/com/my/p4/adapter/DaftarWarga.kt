package com.my.p4.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.my.p4.data.Warga
import com.my.p4.databinding.ItemWargaBinding

class DaftarWargaAdapter : RecyclerView.Adapter<DaftarWargaAdapter.ViewHolder>() {

    private val list = mutableListOf<Warga>()
    var onDeleteClick: ((Warga) -> Unit)? = null

    class ViewHolder(val binding: ItemWargaBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemWargaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val warga = list[position]
        holder.binding.txtWarga.text = "${position + 1}. ${warga.nama} (${warga.jenisKelamin}) - ${warga.statusPernikahan}\n" + "NIK: ${warga.nik}\n" + "Alamat: RT ${warga.rt}/RW ${warga.rw}, ${warga.desa}, ${warga.kecamatan}, ${warga.kabupaten}"

        holder.binding.btnHapus.setOnClickListener {
            onDeleteClick?.invoke(warga)
        }
    }

    fun setData(data: List<Warga>) {
        list.clear()
        list.addAll(data)
        notifyDataSetChanged()
    }
}
