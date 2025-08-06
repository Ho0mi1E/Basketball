package com.example.mylifecodingtest.domain.useCase

import com.example.mylifecodingtest.domain.mapper.toItemData
import com.example.mylifecodingtest.domain.model.TransferDataDomain
import com.example.mylifecodingtest.domain.repository.ItemRepository
import javax.inject.Inject

class GetItemUseCaseImpl @Inject constructor(
    private val repository: ItemRepository
) : GetDataUseCase {
    override suspend fun invoke(): List<TransferDataDomain> {
        return repository.getDataDTO().map { it.toItemData() }
    }
}