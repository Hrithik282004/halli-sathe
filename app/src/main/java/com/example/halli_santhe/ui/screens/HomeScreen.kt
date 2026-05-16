package com.example.halli_santhe.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.halli_santhe.R
import com.example.halli_santhe.model.Category
import com.example.halli_santhe.navigation.Screen
import com.example.halli_santhe.ui.components.AppLogo
import com.example.halli_santhe.ui.components.BottomNavigationBar
import com.example.halli_santhe.ui.components.ProductCard
import com.example.halli_santhe.ui.theme.*
import com.example.halli_santhe.utils.LocaleUtils
import com.example.halli_santhe.viewmodel.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, viewModel: ProductViewModel) {
    val searchQuery = viewModel.searchQuery.value
    val selectedCategory = viewModel.selectedCategory.value
    val filteredProducts = viewModel.getFilteredProducts()
    val context = LocalContext.current

    Scaffold(
        bottomBar = { BottomNavigationBar() },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(Screen.AddProduct.route) },
                containerColor = PremiumOrange,
                contentColor = Color.White,
                shape = CircleShape,
                modifier = Modifier
                    .padding(bottom = 16.dp)
                    .shadow(12.dp, CircleShape, ambientColor = PremiumOrange, spotColor = PremiumOrange),
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Product", modifier = Modifier.size(32.dp))
            }
        },
        containerColor = Color.Transparent
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundGradient)
                .padding(paddingValues)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Custom Top Bar
                HomeHeader(
                    onLanguageSwitch = { lang ->
                        LocaleUtils.saveLanguage(context, lang)
                        // Recreate activity to apply locale changes globally
                        (context as? android.app.Activity)?.recreate()
                    }
                )

                // Search Bar
                PremiumSearchBar(
                    query = searchQuery,
                    onQueryChange = { viewModel.onSearchQueryChange(it) }
                )

                // Category Section
                CategorySection(
                    selectedCategory = selectedCategory,
                    onCategorySelected = { viewModel.onCategorySelected(it) }
                )

                // Product Grid
                Text(
                    text = stringResource(R.string.new_arrivals),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                )

                if (filteredProducts.isEmpty()) {
                    EmptyState()
                } else {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 80.dp, start = 8.dp, end = 8.dp)
                    ) {
                        items(filteredProducts.size) { index ->
                            val product = filteredProducts[index]
                            AnimatedVisibility(
                                visible = true,
                                enter = fadeIn(animationSpec = tween(500, delayMillis = index * 100)) +
                                        scaleIn(initialScale = 0.8f, animationSpec = tween(500, delayMillis = index * 100))
                            ) {
                                ProductCard(
                                    product = product,
                                    onProductClick = {
                                        navController.navigate(Screen.ProductDetails.createRoute(product.id))
                                    },
                                    onFavoriteClick = {
                                        viewModel.toggleFavorite(product.id)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HomeHeader(onLanguageSwitch: (String) -> Unit) {
    var showMenu by remember { mutableStateOf(false) }
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            AppLogo(size = 50.dp)
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = PremiumOrange,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = " " + stringResource(R.string.location_placeholder),
                        style = MaterialTheme.typography.labelMedium,
                        color = PremiumOrange
                    )
                }
                Text(
                    text = stringResource(R.string.greeting),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Box {
                Box(
                    modifier = Modifier
                        .size(45.dp)
                        .background(GlassWhite, CircleShape)
                        .clickable { showMenu = true }
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Language, contentDescription = null, tint = Color.White)
                }
                
                DropdownMenu(
                    expanded = showMenu,
                    onDismissRequest = { showMenu = false },
                    modifier = Modifier.background(CardDark)
                ) {
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.lang_en), color = Color.White) },
                        onClick = {
                            onLanguageSwitch("en")
                            showMenu = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.lang_kn), color = Color.White) },
                        onClick = {
                            onLanguageSwitch("kn")
                            showMenu = false
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Box(
                modifier = Modifier
                    .size(45.dp)
                    .clip(CircleShape)
                    .background(PremiumOrange)
            ) {
                Icon(
                    Icons.Default.Person,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.fillMaxSize().padding(8.dp)
                )
            }
        }
    }
}

@Composable
fun PremiumSearchBar(query: String, onQueryChange: (String) -> Unit) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp)
            .shadow(4.dp, RoundedCornerShape(24.dp)),
        placeholder = { Text(stringResource(R.string.search_hint), color = Color.Gray) },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = PremiumOrange) },
        trailingIcon = { Icon(Icons.Default.Tune, contentDescription = null, tint = PremiumOrange) },
        shape = RoundedCornerShape(24.dp),
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = PremiumOrange,
            unfocusedBorderColor = Color.Transparent,
            focusedContainerColor = CardDark,
            unfocusedContainerColor = CardDark,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        )
    )
}

@Composable
fun CategorySection(selectedCategory: Category, onCategorySelected: (Category) -> Unit) {
    Column(modifier = Modifier.padding(vertical = 12.dp)) {
        Text(
            text = stringResource(R.string.categories_title),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
        )
        
        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(Category.entries) { category ->
                CategoryItem(
                    category = category,
                    isSelected = selectedCategory == category,
                    onClick = { onCategorySelected(category) }
                )
            }
        }
    }
}

@Composable
fun CategoryItem(category: Category, isSelected: Boolean, onClick: () -> Unit) {
    val icon = when(category) {
        Category.HANDICRAFTS -> Icons.Default.PrecisionManufacturing
        Category.TOYS -> Icons.Default.Toys
        Category.HOME_DECOR -> Icons.Default.HomeWork
        Category.ORGANIC_FOOD -> Icons.Default.Eco
        Category.CLOTHES -> Icons.Default.Checkroom
        Category.ART -> Icons.Default.Palette
        Category.ALL -> Icons.Default.Apps
    }
    
    val displayName = when(category) {
        Category.HANDICRAFTS -> stringResource(R.string.cat_handicrafts)
        Category.TOYS -> stringResource(R.string.cat_toys)
        Category.HOME_DECOR -> stringResource(R.string.cat_home_decor)
        Category.ORGANIC_FOOD -> stringResource(R.string.cat_organic_food)
        Category.CLOTHES -> stringResource(R.string.cat_clothes)
        Category.ART -> stringResource(R.string.cat_art)
        Category.ALL -> stringResource(R.string.cat_all)
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .size(65.dp)
                .background(
                    if (isSelected) PremiumOrange else CardDark,
                    CircleShape
                )
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = displayName,
                tint = if (isSelected) Color.White else PremiumOrange,
                modifier = Modifier.size(28.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = displayName,
            style = MaterialTheme.typography.labelMedium,
            color = if (isSelected) PremiumOrange else Color.Gray,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
fun EmptyState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                Icons.Default.Inventory2,
                contentDescription = null,
                tint = Color.Gray,
                modifier = Modifier.size(80.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                stringResource(R.string.no_products),
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray
            )
        }
    }
}