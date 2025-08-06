package com.example.mylifecodingtest.presintation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.example.my_lifecodingtest.databinding.ItemDataBinding
import com.example.mylifecodingtest.domain.model.TransferDataDomain

class ItemsAdapter : ListAdapter<TransferDataDomain, ItemViewHolder>(DiffCallBack()) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ItemViewHolder {
        val binding = ItemDataBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ItemViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }

    class DiffCallBack : DiffUtil.ItemCallback<TransferDataDomain>(){
        override fun areItemsTheSame(
            oldItem: TransferDataDomain,
            newItem: TransferDataDomain
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: TransferDataDomain,
            newItem: TransferDataDomain
        ): Boolean {
            return oldItem == newItem
        }
    }
}