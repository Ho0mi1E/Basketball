package com.example.mylifecodingtest.data.model

data class TransferItem(
    val id: Int,
    val amount: Double,
    val currency: String,
    val date: String,
    val details: String,
    val photoUrl: String,
    val recipientName: String,
    val status: TransferStatus
)
