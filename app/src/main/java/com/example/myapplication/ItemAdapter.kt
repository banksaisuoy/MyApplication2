package com.example.myapplication

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.request.RequestOptions
import com.example.myapplication.databinding.ItemCardBinding

class ItemAdapter(private val items: List<Item>) : RecyclerView.Adapter<ItemAdapter.ItemViewHolder>() {

    class ItemViewHolder(val binding: ItemCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding = ItemCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = items[position]
        holder.binding.itemTitle.text = item.title
        holder.binding.itemDescription.text = item.description

        Glide.with(holder.binding.itemImage.context)
            .load(item.imageUrl)
            .placeholder(R.drawable.shape_placeholder)
            .transform(CenterCrop(), RoundedCorners(16))
            .into(holder.binding.itemImage)

        holder.binding.root.setOnClickListener {
            val context = holder.binding.root.context
            val intent = Intent(context, DetailActivity::class.java).apply {
                putExtra("ITEM_EXTRA", item)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount() = items.size
}
