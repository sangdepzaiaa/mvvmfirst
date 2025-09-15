package com.example.myapplication.upsplash.presitation.feed.collection

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.RequestManager
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.myapplication.databinding.ItemCollectionLayoutBinding


//DiffUtil.ItemCallback(vẽ lại item cần thay đổi) thay cho notifydatasetchange( vẽ lại toàn bộ rcv)

object callback:DiffUtil.ItemCallback<FeedCollectionUiState.CollectionsItem>() {
    override fun areItemsTheSame(
        oldItem: FeedCollectionUiState.CollectionsItem,
        newItem: FeedCollectionUiState.CollectionsItem
    ): Boolean {
        return  oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: FeedCollectionUiState.CollectionsItem,
        newItem: FeedCollectionUiState.CollectionsItem
    ): Boolean {
        return oldItem == newItem
    }

}

// ListAdapter thay cho Recycleview.Adapter vì ListAdapter hỗ trợ DiffUtil.ItemCallback

class FeedCollectionItemAdapter(
    val onCLick: (item : FeedCollectionUiState.CollectionsItem) ->Unit,
    val requestManager: RequestManager
): ListAdapter<FeedCollectionUiState.CollectionsItem, FeedCollectionItemAdapter.VH>(
    callback
){

    override fun getItemCount(): Int {
        return currentList.size
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        return VH(ItemCollectionLayoutBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(getItem(position))
    }

    inner class VH(var binding: ItemCollectionLayoutBinding): RecyclerView.ViewHolder(binding.root) {
        init {

          itemView.setOnClickListener {
              adapterPosition.let { pos ->
                  if (adapterPosition != RecyclerView.NO_POSITION) {
                      onCLick(getItem(pos))
                  }
              }
          }


      }
        fun bind(item: FeedCollectionUiState.CollectionsItem?) {
                binding.textTitle.text = item?.title
                binding.textDescription.text = item?.description

            requestManager.load(item?.photocover)
                .centerCrop()
                .fitCenter()
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(binding.imageView)
        }
  }

}




//getItem : Hàm có sẵn của ListAdapter.



