package com.aaron.pandamartapp.ui.view.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.aaron.pandamartapp.R
import com.aaron.pandamartapp.theme.Black
import com.aaron.pandamartapp.theme.Grey
import com.aaron.pandamartapp.theme.PandaMartAppTheme
import com.aaron.pandamartapp.ui.components.SearchBar

@Composable
fun HomeScreen(
    viewModel: HomeScreenViewModel = viewModel(),
    navController: NavController = rememberNavController()
) {

    /* ==============================
    ========== VARIABLES ==========
    ============================== */
    // Mutable variables
    val searchText by viewModel.searchText.collectAsState()
    val navCardList by viewModel.navCards.collectAsState()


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
                    text = "Taste the world at your Door Step!",
                    style = MaterialTheme.typography.headlineLarge,
                    color = Black,

                    modifier = Modifier
                        .fillMaxWidth(3/5f)
                )

                // Logo
                Image(
                    painter = painterResource(R.drawable.home_logo),
                    contentDescription = "Panda logo",

                    modifier = Modifier
                        .clip(
                            RoundedCornerShape(64.dp)
                        )
                )
            }

            // Search Bar
            SearchBar(
                text = searchText,
                placeholderText = "What are you craving?",
                onTextChange = {
                    viewModel.updateSearchText(it)
                }
            )

            // Categories
            CategoryList()

            // Navigation Card
            NavCardList(navCardList = navCardList, navController = navController)

            Spacer(modifier = Modifier.height(4.dp))

            // Restaurant banner title
            Text(
                text = "Restaurant Available Now!",
                style = MaterialTheme.typography.headlineMedium,
                color = Black,
            )

            // Restaurant banner
            Image(
                painter = painterResource(R.drawable.home_promobanner),
                contentDescription = "Restaurant",

                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(4f/3f)
            )
        }
    }
}


@Composable
@Preview(showSystemUi = true, showBackground = true)
fun HomePreview() {
    PandaMartAppTheme {
        HomeScreen()
    }
}