package com.ute.khovattu_2209

import android.view.*; import android.widget.TextView;
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView

class VatTuAdapter(private val ds: List<VatTu>, private val onClick: (String) -> Unit) : RecyclerView.Adapter<VatTuAdapter.VH>() {
    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val t1: TextView = v.findViewById(android.R.id.text1); val t2: TextView = v.findViewById(android.R.id.text2)
    }
    override fun onCreateViewHolder(p: ViewGroup, t: Int) = VH(LayoutInflater.from(p.context).inflate(android.R.layout.simple_list_item_2, p, false))
    override fun getItemCount() = ds.size
    override fun onBindViewHolder(h: VH, pos: Int) {
        val v = ds[pos]
        h.t1.text = "${v.maVatTu_2209} · ${v.tenVatTu_2209} · tồn đầu ${v.tonDau_2209}"
        h.t2.text = "Viết tắt: ${v.tenVietTat_2209} | Nhóm: ${v.nhomPhanLoai_2209}"
        h.itemView.setOnClickListener { onClick(v.maVatTu_2209) }
    } }
