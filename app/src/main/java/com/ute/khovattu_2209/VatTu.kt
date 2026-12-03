package com.ute.khovattu_2209

data class VatTu(
    val maVatTu_2209: String, val tenVatTu_2209: String, val tonDau_2209: Int,
    val tenVietTat_2209: String, val nhomPhanLoai_2209: String
)
fun String.chuanHoaTen_2209(): String = this.trim()
fun String.vietTatTen_2209(): String = this.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }.joinToString("") { it.first().uppercaseChar().toString() }

object QuyTacVatTu_2209 {
    fun taoMaVatTu_2209(soThuTu: Int): String = "VT$soThuTu"
    fun phanLoai_2209(soLuong: Int): String = when (soLuong) {
        in 1..3 -> "Tồn ít"; in 4..6 -> "Tồn vừa"; in 7..9 -> "Tồn nhiều"; else -> "Không hợp lệ"
    }
}