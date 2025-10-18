package com.aaron.pandamartapp.ui.view.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.aaron.pandamartapp.data.NavCardData
import com.aaron.pandamartapp.model.NavCardModel
import com.aaron.pandamartapp.theme.PandaMartAppTheme

@Composable
fun NavCardList (
    modifier: Modifier = Modifier,
    navCardList: List<NavCardModel>,
    navController: NavController = rememberNavController()
) {

    /* ==============================
    ========== VARIABLES ==========
    ============================== */
    // Mutable variables


    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(navCardList) { navCard ->
            NavigationCard(
                navCardModel = navCard,
                onCardClick = { navController.navigate(navCard.route.name) }
            )
        }
    }

}


@Composable
@Preview(showSystemUi = false, showBackground = true)
fun NavCardListPreview() {
    PandaMartAppTheme {
        NavCardList(navCardList = NavCardData.navCardList)
    }
}