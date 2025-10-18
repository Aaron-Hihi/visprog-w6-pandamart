package com.aaron.pandamartapp.ui.view.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.pandamartapp.data.NavCardData
import com.aaron.pandamartapp.model.NavCardModel
import com.aaron.pandamartapp.theme.Black
import com.aaron.pandamartapp.theme.PandaMartAppTheme
import com.aaron.pandamartapp.theme.White

@Composable
fun NavigationCard (
    modifier: Modifier = Modifier,
    navCardModel: NavCardModel,
    onCardClick: () -> Unit = {}
) {

    /* ==============================
    ========== VARIABLES ==========
    ============================== */
    // Screen width
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp


    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */

    // Background
    Card (
        modifier = modifier
            .width(screenWidth / 2 - 24.dp)
            .height(250.dp),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(
            containerColor = White
        ),
        onClick = onCardClick
    ) {

        // Layout
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(4.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Card Title
            Column (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Title
                Text(
                    text = navCardModel.title,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleLarge,
                    color = Black
                )

                // Description
                Text(
                    text = navCardModel.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.DarkGray,
                    modifier = Modifier
                        .padding(start = 8.dp)
                )
            }

            // Card Image
            Image(
                painter = painterResource(navCardModel.imageRes),
                contentDescription = navCardModel.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .offset(y = 24.dp)
            )

        }
    }
}


@Composable
@Preview(showSystemUi = false, showBackground = true)
fun NavigationCardPreview() {
    PandaMartAppTheme {
        NavigationCard(
            navCardModel = NavCardData.navCardList[0]
        )
    }
}