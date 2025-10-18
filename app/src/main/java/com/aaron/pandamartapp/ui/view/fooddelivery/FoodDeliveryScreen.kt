package com.aaron.pandamartapp.ui.view.fooddelivery

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aaron.pandamartapp.R
import com.aaron.pandamartapp.theme.Black
import com.aaron.pandamartapp.theme.Grey
import com.aaron.pandamartapp.theme.PandaMartAppTheme
import com.aaron.pandamartapp.theme.Pink3
import com.aaron.pandamartapp.theme.White
import com.aaron.pandamartapp.ui.components.ProductGrid
import com.aaron.pandamartapp.ui.components.SearchBar

@Composable
fun FoodDeliveryScreen(
    viewModel: FoodDeliveryViewModel = viewModel()
) {

    /* ==============================
    ========== VARIABLES ==========
    ============================== */
    // Mutable variables
    val searchText by viewModel.searchText.collectAsState()
    val menuList by viewModel.menus.collectAsState()

    // Scroll
    val scrollState = rememberScrollState()

    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */
    // Background
    Box (
        modifier = Modifier
            .background(
                color = Grey
            )
    ) {

        // Layout
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(top = 32.dp, bottom = 32.dp, start = 12.dp, end = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Top bar (text and logo)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                // Slogan text
                Text(
                    text = "Find Your Favorite Food",
                    style = MaterialTheme.typography.headlineLarge,
                    color = Black,

                    modifier = Modifier
                        .fillMaxWidth(3/5f)
                )

                // Logo
                Image(
                    painter = painterResource(R.drawable.food_delivery),
                    contentDescription = "Panda logo",

                    modifier = Modifier
                        .clip(
                            RoundedCornerShape(64.dp)
                        )
                )
            }

            // Search Bar and Notification
            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                // Search bar
                SearchBar(
                    text = searchText,
                    placeholderText = "Search for Food",
                    onTextChange = {
                        viewModel.updateSearchText(it)
                    },

                    modifier = Modifier
                        .weight(0.8f)
                )

                // Notification
                Icon(
                    imageVector = Icons.Outlined.Notifications,
                    contentDescription = "Notification",
                    tint = Pink3,

                    modifier = Modifier
                        .weight(0.2f)
                        .fillMaxSize(2/3f)
                )
            }

            // Banner
            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .background(
                        color = Pink3,
                        shape = RoundedCornerShape(16.dp)
                    ),
            ) {

                // Text part
                Column (
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(horizontal = 16.dp, vertical = 20.dp)
                        .weight(1/3f),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {

                    // Title
                    Text(
                        text = "Special Deal for December",
                        style = MaterialTheme.typography.titleLarge,
                    )

                    // Button
                    Box(
                        modifier = Modifier
                            .background(
                                color = White,
                                shape = RoundedCornerShape(8.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        // Button text
                        Text(
                            text = "Buy Now",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Pink3,
                            modifier = Modifier
                                .padding(vertical = 8.dp, horizontal = 16.dp)
                        )
                    }
                }

                // Ice cream banner image
                Image(
                    painter = painterResource(R.drawable.fda_specialbanner),
                    contentDescription = "Ice cream banner",

                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1/3f)
                )
            }

            // Menu grid
            ProductGrid(title = "Popular Menu", productList = menuList)

        }
    }
}


@Composable
@Preview(showSystemUi = true, showBackground = true)
fun FoodDeliveryPreview() {
    PandaMartAppTheme {
        FoodDeliveryScreen()
    }
}