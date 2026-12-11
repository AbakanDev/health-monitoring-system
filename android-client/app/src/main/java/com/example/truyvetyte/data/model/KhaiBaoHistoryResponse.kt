package com.example.truyvetyte.data.model

data class KhaiBaoHistoryResponse(
    val success: Boolean,
    val message: String,
    val totalDeclarations: Int,
    val data: List<KhaiBaoHistoryItem>?
)

data class KhaiBaoHistoryItem(
    val LanKhaiBao: String,
    val Ngay: String,
    val Gio: String
)