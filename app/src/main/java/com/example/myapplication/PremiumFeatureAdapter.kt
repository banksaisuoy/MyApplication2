package com.example.myapplication

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.ItemPremiumFeatureBinding

class PremiumFeatureAdapter : ListAdapter<PremiumFeature, PremiumFeatureAdapter.ViewHolder>(PremiumFeatureDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPremiumFeatureBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val feature = getItem(position)
        holder.bind(feature)
    }

    class ViewHolder(private val binding: ItemPremiumFeatureBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(feature: PremiumFeature) {
            binding.featureTitle.text = feature.title
            binding.featureDescription.text = feature.description
            binding.featureIcon.setImageResource(feature.iconResId)

            binding.root.setOnClickListener {
                Toast.makeText(it.context, "Clicked: ${feature.title}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    class PremiumFeatureDiffCallback : DiffUtil.ItemCallback<PremiumFeature>() {
        override fun areItemsTheSame(oldItem: PremiumFeature, newItem: PremiumFeature): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: PremiumFeature, newItem: PremiumFeature): Boolean {
            return oldItem == newItem
        }
    }
}
