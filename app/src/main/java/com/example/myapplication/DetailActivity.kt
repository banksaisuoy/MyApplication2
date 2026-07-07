package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.example.myapplication.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val item = intent.getSerializableExtra("ITEM_EXTRA") as? Item

        item?.let {
            binding.detailTitle.text = it.title
            binding.detailDescription.text = it.description

            Glide.with(this)
                .load(it.imageUrl)
                .placeholder(R.drawable.shape_placeholder)
                .transform(CenterCrop(), RoundedCorners(24))
                .into(binding.detailImage)
        }
    }
}
