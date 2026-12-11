package com.example.truyvetyte.data.model

data class CachLyResponse(
    val success: Boolean,
    val message: String,
    val isQuarantined: Boolean,
    val data: List<CachLy>
)