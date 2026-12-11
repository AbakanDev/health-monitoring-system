package com.example.truyvetyte.data.model

data class CuaKhauListResponse(
    val success: Boolean,
    val message: String,
    val data: List<CuaKhauItem>?
)