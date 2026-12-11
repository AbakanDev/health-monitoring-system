package com.example.truyvetyte.data.model

data class XetNghiemResponse(
    val success: Boolean,
    val message: String,
    val totalTests: Int,
    val data: List<XetNghiem>
)