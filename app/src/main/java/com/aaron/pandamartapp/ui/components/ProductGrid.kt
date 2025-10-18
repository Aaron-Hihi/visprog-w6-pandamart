package com.aaron.pandamartapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.pandamartapp.model.Food
import com.aaron.pandamartapp.theme.Black
import com.aaron.pandamartapp.theme.PandaMartAppTheme
import com.aaron.pandamartapp.ui.view.fooddelivery.FoodDeliveryViewModel

@Composable
fun ProductGrid (
    modifier: Modifier = Modifier,
    title: String,
    productList: List<Food>

) {

    /* ==============================
    ========== VARIABLES ==========
    ============================== */
    // Mutable variables


    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */

    // Layout grid sideways
    Column (
        modifier = modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            space = 16.dp,
            alignment = Alignment.CenterVertically
        )
    ) {

        // Header for title
        Row (
            modifier = modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            // Title of section
            Text(
                text = title,
                style = MaterialTheme.typography.headlineLarge,
                color = Black
            )

            // View more
            Text(
                text = "View More",
                style = MaterialTheme.typography.bodySmall,
                color = Color.DarkGray
            )
        }

        // Grid layout
        // To show 2 items per row
        val chunkedProduct = productList.chunked(2)
        for (rowItems in chunkedProduct) {

            // Per row layout
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {

                // 2 menu cards
                for (product in rowItems) {
                    ProductCard(
                        product = product,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

val viewModel = FoodDeliveryViewModel()
@Composable
@Preview(showSystemUi = false, showBackground = true)
fun ProductGridPreview() {
    val productList by viewModel.menus.collectAsState()
    PandaMartAppTheme {
        ProductGrid(title = "Popular Menu", productList = productList)
    }
}