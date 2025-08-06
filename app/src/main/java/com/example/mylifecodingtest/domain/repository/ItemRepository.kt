package com.example.mylifecodingtest.domain.repository

import com.example.mylifecodingtest.data.model.TransferItem

interface ItemRepository {
    suspend fun getDataDTO(): List<TransferItem>
}