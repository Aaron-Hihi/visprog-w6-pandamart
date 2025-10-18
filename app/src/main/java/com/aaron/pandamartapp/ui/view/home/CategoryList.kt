package com.aaron.pandamartapp.ui.view.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aaron.pandamartapp.theme.PandaMartAppTheme

@Composable
fun CategoryList (
    modifier: Modifier = Modifier,
    viewModel: HomeScreenViewModel = viewModel()
) {

    /* ==============================
    ========== VARIABLES ==========
    ============================== */
    // Mutable variables
    val categoryList = viewModel.categories.collectAsState().value
    val selectedCategory = viewModel.selectedCategory.collectAsState().value




    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */
    LazyRow (
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items(categoryList) { category ->
            CategoryButton(
                text = category.name,
                isSelected = (category == selectedCategory),
                onClick = { viewModel.onCategorySelected(category) }
            )
        }
    }

}


@Composable
@Preview(showSystemUi = false, showBackground = true)
fun CategoryListPreview() {
    PandaMartAppTheme {
        CategoryList()
    }
}