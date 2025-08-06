package com.example.mylifecodingtest.domain.mapper

import com.example.mylifecodingtest.data.model.TransferItem
import com.example.mylifecodingtest.data.model.TransferStatus
import com.example.mylifecodingtest.domain.model.TransferDataDomain

fun TransferItem.toItemData() : TransferDataDomain{
    return TransferDataDomain(
        id = id.toString(),
        amount = amount.toString(),
        currency = currency,
        date = date,
        details = details,
        photoUrl = photoUrl,
        recipientName = recipientName,
        status = if (status == TransferStatus.DONE) "Done" else "Pending"
    )
}