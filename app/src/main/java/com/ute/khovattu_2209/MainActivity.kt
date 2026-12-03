package com.ute.khovattu_2209

import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.*; import androidx.recyclerview.widget.*

class MainActivity : AppCompatActivity() {
    private lateinit var edtMaQuay: EditText; private lateinit var edtTenVatTu: EditText; private lateinit var edtTonDau: EditText
    private lateinit var txtDangChon: TextView; private val dsVatTu_2209 = mutableListOf<VatTu>()
    private lateinit var adapter_2209: VatTuAdapter; private var demMa_2209 = 0; private var maChon_2209: String? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState); setContentView(R.layout.activity_main)
        edtMaQuay = findViewById(R.id.edtMaQuay); edtTenVatTu = findViewById(R.id.edtTenVatTu)
        edtTonDau = findViewById(R.id.edtTonDau); txtDangChon = findViewById(R.id.txtDangChon)
        val rv = findViewById<RecyclerView>(R.id.rvVatTu)
        adapter_2209 = VatTuAdapter(dsVatTu_2209) { xemChiTiet_2209(it) }
        rv.layoutManager = LinearLayoutManager(this); rv.adapter = adapter_2209
        findViewById<Button>(R.id.btnThem).setOnClickListener { themVatTu_2209() }
    }
    private fun xemChiTiet_2209(ma: String) {
        val v = dsVatTu_2209.find { it.maVatTu_2209 == ma } ?: return; maChon_2209 = v.maVatTu_2209
        txtDangChon.text = "Đang chọn: ${v.maVatTu_2209} · ${v.tenVatTu_2209} · tồn đầu ${v.tonDau_2209} (${v.tenVietTat_2209} - ${v.nhomPhanLoai_2209})"
        val msg = "Mã vật tư: ${v.maVatTu_2209}\nTên đầy đủ: ${v.tenVatTu_2209}\nTên viết tắt: ${v.tenVietTat_2209}\nSố lượng ban đầu: ${v.tonDau_2209}\nNhóm phân loại: ${v.nhomPhanLoai_2209}"
        AlertDialog.Builder(this).setTitle("Chi tiết vật tư").setMessage(msg).setPositiveButton("Đóng", null).show()
    }
    fun themVatTu_2209() {
        edtTenVatTu.error = null; edtTonDau.error = null; val ten = edtTenVatTu.text.toString().chuanHoaTen_2209()
        if (ten.length !in 2..40) { edtTenVatTu.error = "Tên vật tư phải từ 2 đến 40 ký tự"; return }
        val td = edtTonDau.text.toString().trim().toIntOrNull()
        val nhom = if (td != null) QuyTacVatTu_2209.phanLoai_2209(td) else "Không hợp lệ"
        if (td == null || td !in 1..9 || nhom == "Không hợp lệ") { edtTonDau.error = "Tồn đầu phải là số nguyên 1 đến 9"; return }
        dsVatTu_2209.add(VatTu(QuyTacVatTu_2209.taoMaVatTu_2209(++demMa_2209), ten, td, ten.vietTatTen_2209(), nhom)); adapter_2209.notifyItemInserted(dsVatTu_2209.size - 1); edtTenVatTu.text.clear(); edtTonDau.text.clear()
    } }
