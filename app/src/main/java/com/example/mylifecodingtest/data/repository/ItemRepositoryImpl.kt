package com.example.mylifecodingtest.data.repository

import com.example.mylifecodingtest.data.DataEntity
import com.example.mylifecodingtest.data.model.TransferItem
import com.example.mylifecodingtest.domain.mapper.toItemData
import com.example.mylifecodingtest.domain.repository.ItemRepository
import kotlinx.coroutines.delay
import javax.inject.Inject

class ItemRepositoryImpl @Inject constructor() : ItemRepository {
    override suspend fun getDataDTO(): List<TransferItem> {
        delay(1000)
        return DataEntity.listOfItems
    }
}