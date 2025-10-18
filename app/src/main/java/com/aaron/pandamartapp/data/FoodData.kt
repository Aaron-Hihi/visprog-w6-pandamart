package com.aaron.pandamartapp.data

import com.aaron.pandamartapp.R
import com.aaron.pandamartapp.model.Food

object FoodData {
    val menuList = listOf(
        Food("Zinger Burger", 2, R.drawable.fda_burger),
        Food("Roll Paratha", 3, R.drawable.fda_kebab),
        Food("Tomato Soup", 2, R.drawable.fda_tomatosoup),
        Food("Long Burger", 5, R.drawable.fda_longburger),
        Food("Creamy Biscut", 5, R.drawable.fda_biscuit),
        Food("Roll Paratha", 3, R.drawable.fda_cupcake),
    )

    val vegetableList = listOf(
        Food("Fresh Peach", 9, R.drawable.pma_peach),
        Food("Avocado", 7, R.drawable.pma_avocado),
        Food("Pineapple", 5, R.drawable.pma_pineapple),
        Food("Fresh B roccoli", 3, R.drawable.pma_broccoli),
    )
}