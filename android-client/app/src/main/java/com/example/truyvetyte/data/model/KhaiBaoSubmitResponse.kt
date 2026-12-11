package com.example.truyvetyte.data.model

data class KhaiBaoSubmitResponse(
    val success: Boolean,
    val message: String,
    val data: KhaiBaoSubmitData?
)

data class KhaiBaoSubmitData(
    val MaToKhai: String
)