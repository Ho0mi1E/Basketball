package com.example.mylifecodingtest.domain.model

import com.example.mylifecodingtest.data.model.TransferStatus

data class TransferDataDomain(
    val id: String,
    val amount: String,
    val currency: String,
    val date: String,
    val details: String,
    val photoUrl: String,
    val recipientName: String,
    val status: String
)
