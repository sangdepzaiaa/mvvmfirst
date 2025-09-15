package com.example.myapplication.unsplash3koin.presitation3.feed3.collection3

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.RequestManager
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.myapplication.databinding.ItemCollectionLayout2Binding
import com.example.myapplication.databinding.ItemCollectionLayoutBinding


object callback: DiffUtil.ItemCallback<FeedCollectionUiState3.CollectionsItem>() {
    override fun areItemsTheSame(
        oldItem: FeedCollectionUiState3.CollectionsItem,
        newItem: FeedCollectionUiState3.CollectionsItem
    ): Boolean {
        return  oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: FeedCollectionUiState3.CollectionsItem,
        newItem: FeedCollectionUiState3.CollectionsItem
    ): Boolean {
        return oldItem == newItem
    }

}

// ListAdapter thay cho Recycleview.Adapter vì ListAdapter hỗ trợ DiffUtil.ItemCallback

class FeedCollectionItemAdapter3(
    val onCLick: (item : FeedCollectionUiState3.CollectionsItem) ->Unit,
    val requestManager: RequestManager
): ListAdapter<FeedCollectionUiState3.CollectionsItem, FeedCollectionItemAdapter3.VH>(
    callback
){

    override fun getItemCount(): Int {
        return currentList.size
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        return VH(ItemCollectionLayout2Binding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(getItem(position))
    }

    inner class VH(var binding: ItemCollectionLayout2Binding): RecyclerView.ViewHolder(binding.root) {
        init {

            itemView.setOnClickListener {
                adapterPosition.let { pos ->
                    if (adapterPosition != RecyclerView.NO_POSITION) {
                        onCLick(getItem(pos))
                    }
                }
            }

        }
        fun bind(item: FeedCollectionUiState3.CollectionsItem) {
            binding.textTitle.text = item.title
            binding.textDescription.text = item.description

            requestManager.load(item.photocover)
                .centerCrop()
                .fitCenter()
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(binding.imageView)
        }
    }

}
