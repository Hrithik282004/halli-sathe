package com.example.halli_santhe.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.halli_santhe.R
import com.example.halli_santhe.model.Category
import com.example.halli_santhe.ui.theme.*
import com.example.halli_santhe.viewmodel.ProductViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailsScreen(
    navController: NavController,
    viewModel: ProductViewModel,
    productId: String
) {
    val product = viewModel.getProductById(productId)
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = DarkBgStart
    ) { paddingValues ->
        if (product == null) {
            Box(modifier = Modifier.fillMaxSize().background(BackgroundGradient).padding(paddingValues), contentAlignment = Alignment.Center) {
                Text(text = stringResource(R.string.product_not_found), color = Color.White)
            }
        } else {
            Box(modifier = Modifier.fillMaxSize().background(BackgroundGradient)) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                ) {
                    // Header Image with Back Button
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(400.dp)
                    ) {
                        // Stylized Image Placeholder
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(CardDark),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = product.name.first().toString(),
                                style = MaterialTheme.typography.displayLarge,
                                fontSize = 150.sp,
                                fontWeight = FontWeight.Black,
                                color = PremiumOrange.copy(alpha = 0.2f)
                            )
                        }

                        // Top Bar Actions
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .statusBarsPadding()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            IconButton(
                                onClick = { navController.popBackStack() },
                                modifier = Modifier.background(Color.Black.copy(alpha = 0.3f), CircleShape)
                            ) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                            }
                            
                            Row {
                                IconButton(
                                    onClick = { /* Share */ },
                                    modifier = Modifier.background(Color.Black.copy(alpha = 0.3f), CircleShape)
                                ) {
                                    Icon(Icons.Default.Share, contentDescription = "Share", tint = Color.White)
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                IconButton(
                                    onClick = { viewModel.toggleFavorite(product.id) },
                                    modifier = Modifier.background(Color.Black.copy(alpha = 0.3f), CircleShape)
                                ) {
                                    Icon(
                                        imageVector = if (product.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                        contentDescription = "Favorite",
                                        tint = if (product.isFavorite) Color.Red else Color.White
                                    )
                                }
                            }
                        }
                    }

                    // Product Info Content
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .offset(y = (-30).dp),
                        color = DarkBgStart,
                        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
                    ) {
                        Column(modifier = Modifier.padding(24.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = Category.getLocalizedName(product.category),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = PremiumOrange,
                                    fontWeight = FontWeight.Bold
                                )
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Star, contentDescription = null, tint = RatingYellow, modifier = Modifier.size(18.dp))
                                    Text(" 4.8 (120 " + stringResource(R.string.reviews_suffix) + ")", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = product.name,
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "₹${product.price}",
                                style = MaterialTheme.typography.headlineSmall,
                                color = PriceGreen,
                                fontWeight = FontWeight.ExtraBold
                            )

                            Divider(modifier = Modifier.padding(vertical = 20.dp), color = Color.White.copy(alpha = 0.1f))

                            // Seller Profile
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(CardDark, RoundedCornerShape(16.dp))
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(50.dp)
                                        .clip(CircleShape)
                                        .background(PremiumOrange)
                                ) {
                                    Icon(Icons.Default.Storefront, contentDescription = null, tint = Color.White, modifier = Modifier.align(Alignment.Center))
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(text = product.sellerName, color = Color.White, fontWeight = FontWeight.Bold)
                                    Text(text = stringResource(R.string.verified_artisan), color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                                }
                                Spacer(modifier = Modifier.weight(1f))
                                TextButton(onClick = {}) {
                                    Text(text = stringResource(R.string.view_shop), color = PremiumOrange)
                                }
                            }

                            Spacer(modifier = Modifier.height(24.dp))

                            Text(
                                text = stringResource(R.string.description_label),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = product.description,
                                style = MaterialTheme.typography.bodyLarge,
                                color = TextSecondary,
                                lineHeight = 26.sp
                            )

                            Spacer(modifier = Modifier.height(100.dp)) // Padding for bottom buttons
                        }
                    }
                }

                // Bottom Action Buttons
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color.Black.copy(alpha = 0.9f))
                            )
                        )
                        .padding(24.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    OutlinedButton(
                        onClick = { },
                        modifier = Modifier.weight(1f).height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f))
                    ) {
                        Icon(Icons.Default.FavoriteBorder, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = stringResource(R.string.wishlist))
                    }

                    Button(
                        onClick = {
                            scope.launch {
                                snackbarHostState.showSnackbar(context.getString(R.string.request_sent))
                            }
                        },
                        modifier = Modifier.weight(1.5f).height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PremiumOrange)
                    ) {
                        Text(text = stringResource(R.string.check_stock), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                }
            }
        }
    }
}