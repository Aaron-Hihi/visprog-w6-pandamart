package com.aaron.pandamartapp.model

import com.aaron.pandamartapp.routing.AppView

data class NavCardModel(
    val title: String,
    val description: String,
    val imageRes: Int,
    val route: AppView
)