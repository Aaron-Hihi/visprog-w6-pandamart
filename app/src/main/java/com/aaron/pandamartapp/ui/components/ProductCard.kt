package com.aaron.pandamartapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.pandamartapp.data.FoodData
import com.aaron.pandamartapp.model.Food
import com.aaron.pandamartapp.theme.Black
import com.aaron.pandamartapp.theme.PandaMartAppTheme
import com.aaron.pandamartapp.theme.Pink3
import com.aaron.pandamartapp.theme.White

@Composable
fun ProductCard (
    product: Food,
    modifier: Modifier = Modifier
) {

    /* ==============================
    ========== VARIABLES ==========
    ============================== */
    // Mutable variables


    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */

    // Background
    Card (
        modifier = modifier
            .fillMaxWidth(1f)
            .height(180.dp),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(
            containerColor = White
        )
    ) {

        // Layout
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Card Image
            Image(
                painter = painterResource(product.imageRes),
                contentDescription = product.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
            )

            // Card Title
            Text(
                text = product.name,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge,
                color = Black
            )

            // Menu Price
            Text(
                text = "${product.price}$",
                style = MaterialTheme.typography.titleLarge,
                color = Pink3,
            )

        }
    }
}


@Composable
@Preview(showSystemUi = false, showBackground = true)
fun ProductCardPreview() {
    PandaMartAppTheme {
        ProductCard(
            product = FoodData.menuList[0]
        )
    }
}