package com.example.halli_santhe.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.halli_santhe.model.Category
import com.example.halli_santhe.model.Product

class ProductViewModel : ViewModel() {
    private val _products = mutableStateListOf<Product>()
    val products: List<Product> = _products

    private val _searchQuery = mutableStateOf("")
    val searchQuery: State<String> = _searchQuery

    private val _selectedCategory = mutableStateOf(Category.ALL)
    val selectedCategory: State<Category> = _selectedCategory

    init {
        // Dummy data with premium descriptions
        _products.addAll(
            listOf(
                Product(
                    name = "Hand-Painted Clay Pot",
                    price = 1250.0,
                    description = "Exquisite terracotta clay pot, hand-painted by master artisans from rural Karnataka. Perfect for home decor or as a premium gift.",
                    category = Category.HANDICRAFTS.displayName,
                    sellerName = "Kala Grama Artisans",
                    isFavorite = true
                ),
                Product(
                    name = "Royal Wooden Elephant",
                    price = 3450.0,
                    description = "Masterfully carved from a single block of seasoned rosewood. Features intricate traditional patterns and a premium polished finish.",
                    category = Category.TOYS.displayName,
                    sellerName = "Mysuru Woodcrafts"
                ),
                Product(
                    name = "Wild Forest Honey",
                    price = 850.0,
                    description = "100% pure, raw honey harvested from the deep forests of Western Ghats. Rich in nutrients and processed traditionally.",
                    category = Category.ORGANIC_FOOD.displayName,
                    sellerName = "Western Ghats Organic"
                ),
                Product(
                    name = "Handloom Silk Saree",
                    price = 8500.0,
                    description = "Authentic hand-woven silk saree with traditional borders. Each piece takes over 15 days to create by skilled weavers.",
                    category = Category.CLOTHES.displayName,
                    sellerName = "Bunker Handlooms"
                ),
                Product(
                    name = "Antique Brass Ganesha",
                    price = 4200.0,
                    description = "Solid brass idol of Lord Ganesha, crafted using the ancient lost-wax casting method. A timeless piece for your spiritual space.",
                    category = Category.ART.displayName,
                    sellerName = "Heritage Brass Arts"
                ),
                Product(
                    name = "Macramé Wall Hanging",
                    price = 1500.0,
                    description = "Bohemian style hand-knotted macramé wall hanging made from eco-friendly cotton cords. Adds a cozy touch to any room.",
                    category = Category.HOME_DECOR.displayName,
                    sellerName = "EcoDecor Studio"
                )
            )
        )
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onCategorySelected(category: Category) {
        _selectedCategory.value = category
    }

    fun toggleFavorite(productId: String) {
        val index = _products.indexOfFirst { it.id == productId }
        if (index != -1) {
            val product = _products[index]
            _products[index] = product.copy(isFavorite = !product.isFavorite)
        }
    }

    fun addProduct(product: Product) {
        _products.add(0, product)
    }

    fun getFilteredProducts(): List<Product> {
        return _products.filter { product ->
            (product.name.contains(_searchQuery.value, ignoreCase = true) ||
                    product.description.contains(_searchQuery.value, ignoreCase = true)) &&
                    (_selectedCategory.value == Category.ALL || product.category == _selectedCategory.value.displayName)
        }
    }

    fun getProductById(id: String): Product? {
        return _products.find { it.id == id }
    }
}