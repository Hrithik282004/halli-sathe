package com.example.halli_santhe.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.halli_santhe.R
import com.example.halli_santhe.ui.theme.CardDark
import com.example.halli_santhe.ui.theme.PremiumOrange

@Composable
fun BottomNavigationBar() {
    var selectedItem by remember { mutableIntStateOf(0) }
    val items = listOf(
        R.string.nav_home,
        R.string.nav_explore,
        R.string.nav_favorites,
        R.string.nav_cart,
        R.string.nav_profile
    )
    val icons = listOf(
        Icons.Default.Home,
        Icons.Default.Explore,
        Icons.Default.Favorite,
        Icons.Default.ShoppingCart,
        Icons.Default.Person
    )

    NavigationBar(
        modifier = Modifier
            .padding(16.dp)
            .clip(RoundedCornerShape(24.dp)),
        containerColor = CardDark.copy(alpha = 0.95f),
        tonalElevation = 8.dp
    ) {
        items.forEachIndexed { index, itemRes ->
            val label = stringResource(itemRes)
            NavigationBarItem(
                icon = { Icon(icons[index], contentDescription = label, modifier = Modifier.size(24.dp)) },
                label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                selected = selectedItem == index,
                onClick = { selectedItem = index },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.White,
                    unselectedIconColor = Color.Gray,
                    selectedTextColor = PremiumOrange,
                    unselectedTextColor = Color.Gray,
                    indicatorColor = PremiumOrange
                )
            )
        }
    }
}