package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.myapplication.databinding.ActivityProductDetailBinding
import com.google.android.material.snackbar.Snackbar
import java.text.NumberFormat
import java.util.Locale

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        val product = intent.getParcelableExtra<Product>("product")

        if (product != null) {
            binding.collapsingToolbar.title = product.title

            val format = NumberFormat.getCurrencyInstance(Locale.US)
            binding.detailPriceTextView.text = format.format(product.price)
            binding.detailDescriptionTextView.text = product.description

            Glide.with(this)
                .load(product.imageUrl)
                .into(binding.detailImageView)

            binding.fabBuy.setOnClickListener { view ->
                Snackbar.make(view, "Added ${product.title} to cart!", Snackbar.LENGTH_LONG)
                    .setAction("Action", null).show()
            }
        }
    }
}
