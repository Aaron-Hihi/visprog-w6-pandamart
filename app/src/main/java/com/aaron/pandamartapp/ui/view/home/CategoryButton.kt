package com.aaron.pandamartapp.ui.view.home

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.pandamartapp.theme.PandaMartAppTheme
import com.aaron.pandamartapp.theme.Pink1
import com.aaron.pandamartapp.theme.Pink2
import com.aaron.pandamartapp.theme.White

@Composable
fun CategoryButton (
    modifier: Modifier = Modifier,
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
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
        modifier = modifier,
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) Pink2 else Pink1
        ),
        onClick = onClick
    ) {

        // Button text
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = if (isSelected) White else Pink2,

            modifier = Modifier
                .padding(horizontal = 20.dp, vertical = 4.dp)
        )
    }
}


@Composable
@Preview(showSystemUi = false, showBackground = true)
fun CategoryPreview() {
    PandaMartAppTheme {
        CategoryButton(
            text = "Categories",
            isSelected = false,
            onClick = {},
        )
    }
}