package com.example.halli_santhe.model

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.halli_santhe.R

data class Product(
    val id: String = java.util.UUID.randomUUID().toString(),
    val name: String,
    val price: Double,
    val description: String,
    val imageUri: String? = null,
    val category: String,
    val sellerName: String,
    val isFavorite: Boolean = false
)

enum class Category(val displayName: String) {
    HANDICRAFTS("Handicrafts"),
    TOYS("Toys"),
    HOME_DECOR("Home Decor"),
    ORGANIC_FOOD("Organic Food"),
    CLOTHES("Clothes"),
    ART("Art"),
    ALL("All");

    companion object {
        @Composable
        fun getLocalizedName(categoryName: String): String {
            return when (categoryName) {
                HANDICRAFTS.displayName -> stringResource(R.string.cat_handicrafts)
                TOYS.displayName -> stringResource(R.string.cat_toys)
                HOME_DECOR.displayName -> stringResource(R.string.cat_home_decor)
                ORGANIC_FOOD.displayName -> stringResource(R.string.cat_organic_food)
                CLOTHES.displayName -> stringResource(R.string.cat_clothes)
                ART.displayName -> stringResource(R.string.cat_art)
                ALL.displayName -> stringResource(R.string.cat_all)
                else -> categoryName
            }
        }
    }
}