package com.aaron.pandamartapp.ui.view.pandamart

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.aaron.pandamartapp.R
import com.aaron.pandamartapp.theme.Black
import com.aaron.pandamartapp.theme.Grey
import com.aaron.pandamartapp.theme.PandaMartAppTheme
import com.aaron.pandamartapp.theme.Pink3
import com.aaron.pandamartapp.theme.White
import com.aaron.pandamartapp.ui.components.ProductGrid
import com.aaron.pandamartapp.ui.components.SearchBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PandamartScreen(
    viewModel: PandamartViewModel = viewModel(),
    navController: NavController = rememberNavController()
) {

    /* ==============================
    ========== VARIABLES ==========
    ============================== */
    // Mutable variables
    val searchText by viewModel.searchText.collectAsState()
    val productList by viewModel.products.collectAsState()


    // Scroll
    val scrollState = rememberScrollState()

    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */
    // Top Bar
    Scaffold (
        topBar = {

            TopAppBar(

                // Vegetables
                title = {
                    Text(
                        text = "Vegetables",
                        style = MaterialTheme.typography.headlineLarge,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                },

                // Back Icon
                navigationIcon = {
                    Icon(
                        imageVector = Icons.Default.ArrowBackIosNew,
                        contentDescription = "Back",
                        tint = White,
                        modifier = Modifier
                            .padding(horizontal = 12.dp)
                            .clickable {
                                navController.popBackStack()
                            }
                    )
                },

                // Shopping Cart Icon
                actions = {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = "Cart",
                        tint = White,
                        modifier = Modifier
                            .padding(horizontal = 12.dp)
                    )
                },

                // Color
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Pink3
                )
            )
        }

    ) { innerPadding ->
        // Background
        Box(
            modifier = Modifier
                .background(
                    color = Grey
                )
                .padding(innerPadding)
        ) {

            // Layout
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(top = 32.dp, bottom = 32.dp, start = 12.dp, end = 12.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                // Top bar
                // Slogan text
                Text(
                    text = "Find Your Favourite Vegetables",
                    style = MaterialTheme.typography.headlineLarge,
                    color = Black,

                    modifier = Modifier
                        .fillMaxWidth(2 / 3f)
                )

                // Search bar
                SearchBar(
                    text = searchText,
                    placeholderText = "Search for Vegetables",
                    onTextChange = {
                        viewModel.updateSearchText(it)
                    }
                )

                // Product grid
                ProductGrid(title = "Featured Products", productList = productList)


                // Banner
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.pma_promobanner),
                        contentDescription = "Ice cream banner",

                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(
                                shape = RoundedCornerShape(8.dp)
                            )
                    )

                    Text(
                        text = "20% off on your first purchase",
                        fontWeight = FontWeight.Bold,
                        color = Black,

                        modifier = Modifier
                            .width(160.dp)
                            .offset(
                                x = 90.dp,
                                y = 116.dp
                            )
                    )
                }
            }
        }
    }
}


@Composable
@Preview(showSystemUi = true, showBackground = true)
fun PandamartPreview() {
    PandaMartAppTheme {
        PandamartScreen()
    }
}