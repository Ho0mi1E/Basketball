package com.example.mylifecodingtest.presintation

import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import coil.load
import coil.transform.CircleCropTransformation
import com.example.my_lifecodingtest.databinding.ItemDataBinding
import com.example.mylifecodingtest.domain.model.TransferDataDomain

class ItemViewHolder(private val binding: ItemDataBinding) : RecyclerView.ViewHolder(binding.root) {
    fun bind(item: TransferDataDomain) {
        binding.textViewDate.text = item.date
        binding.textViewAmount.text = item.amount
        binding.textViewStatus.text = item.status
        binding.textViewRecipient.text = item.recipientName
        binding.textViewCurrency.text = item.currency

        when (binding.textViewStatus.text.toString()) {
            "Pending" -> binding.textViewStatus.setTextColor(
                ContextCompat.getColor(
                    binding.root.context,
                    android.R.color.holo_orange_dark
                )
            )

            "Done" -> binding.textViewStatus.setTextColor(
                ContextCompat.getColor(
                    binding.root.context,
                    android.R.color.holo_green_dark
                )
            )

            else -> binding.textViewStatus.setTextColor(
                ContextCompat.getColor(
                    binding.root.context,
                    android.R.color.black
                )
            )
        }

        binding.imageViewPhoto.load(item.photoUrl) {
            crossfade(true)
            transformations(CircleCropTransformation())

        }
    }
}