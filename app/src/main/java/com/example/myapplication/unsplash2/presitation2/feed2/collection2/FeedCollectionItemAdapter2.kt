package com.example.myapplication.unsplash2.presitation2.feed2.collection2

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.RequestManager
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.myapplication.databinding.ItemCollectionLayoutBinding

object callback: DiffUtil.ItemCallback<FeedCollectionUiState2.CollectionItems>(){
    override fun areItemsTheSame(
        oldItem: FeedCollectionUiState2.CollectionItems,
        newItem: FeedCollectionUiState2.CollectionItems
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: FeedCollectionUiState2.CollectionItems,
        newItem: FeedCollectionUiState2.CollectionItems
    ): Boolean {
        return oldItem == newItem
    }

}

class FeedCollectionItemAdapter2(
    val onclick: (item: FeedCollectionUiState2.CollectionItems) -> Unit,
    val requestManager: RequestManager
): ListAdapter<FeedCollectionUiState2.CollectionItems, FeedCollectionItemAdapter2.VH>(
    callback
){
    override fun getItemCount(): Int {
        return currentList.size
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FeedCollectionItemAdapter2.VH {
       return VH(ItemCollectionLayoutBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: FeedCollectionItemAdapter2.VH, position: Int) {
        return holder.getItems(getItem(position))
    }

    inner class VH(var binding: ItemCollectionLayoutBinding): RecyclerView.ViewHolder(binding.root){
        fun getItems(item: FeedCollectionUiState2.CollectionItems?) {
            binding.textTitle.text = item?.title
            binding.textDescription.text = item?.description

            requestManager.load(item?.photocover)
                .fitCenter()
                .centerCrop()
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(binding.imageView)
        }

        init {
            itemView.setOnClickListener {
                adapterPosition.let { pos ->
                    if (adapterPosition != RecyclerView.NO_POSITION){
                        onclick(getItem(pos))
                    }
                }
            }
        }

    }

}