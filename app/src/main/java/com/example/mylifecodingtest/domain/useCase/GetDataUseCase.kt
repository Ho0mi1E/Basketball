package com.example.mylifecodingtest.domain.useCase

import com.example.mylifecodingtest.domain.model.TransferDataDomain

interface GetDataUseCase {
    suspend operator fun invoke() : List<TransferDataDomain>
}