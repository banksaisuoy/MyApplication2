package com.example.myapplication

import androidx.annotation.DrawableRes

data class PremiumFeature(
    val id: Int,
    val title: String,
    val description: String,
    @DrawableRes val iconResId: Int
) {
    companion object {
        fun getMockFeatures(): List<PremiumFeature> {
            return listOf(
                PremiumFeature(
                    id = 1,
                    title = "Cloud Sync",
                    description = "Sync all your data seamlessly across multiple devices in real-time.",
                    iconResId = android.R.drawable.ic_menu_upload
                ),
                PremiumFeature(
                    id = 2,
                    title = "Advanced Analytics",
                    description = "Get detailed insights and reports on your daily usage and metrics.",
                    iconResId = android.R.drawable.ic_menu_sort_by_size
                ),
                PremiumFeature(
                    id = 3,
                    title = "Priority Support",
                    description = "24/7 dedicated customer support to resolve your issues instantly.",
                    iconResId = android.R.drawable.ic_dialog_email
                ),
                PremiumFeature(
                    id = 4,
                    title = "Custom Themes",
                    description = "Personalize your app experience with unlimited custom color themes.",
                    iconResId = android.R.drawable.ic_menu_edit
                ),
                PremiumFeature(
                    id = 5,
                    title = "Ad-Free Experience",
                    description = "Enjoy uninterrupted access without any distracting advertisements.",
                    iconResId = android.R.drawable.ic_menu_view
                )
            )
        }
    }
}
