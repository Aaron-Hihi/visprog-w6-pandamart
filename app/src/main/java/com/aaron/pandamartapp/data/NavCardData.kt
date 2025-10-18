package com.aaron.pandamartapp.data

import com.aaron.pandamartapp.R
import com.aaron.pandamartapp.model.NavCardModel
import com.aaron.pandamartapp.routing.AppView

object NavCardData {
    val navCardList: List<NavCardModel> = listOf(
        NavCardModel(
            "Food Delivery",
            "Delivery from 99 $",
            R.drawable.home_fdaicon,
            AppView.FoodDeliveryActivity
        ),

        NavCardModel(
            "Pandamart",
            "New users $10 off",
            R.drawable.home_pmaicon,
            AppView.PandamartActivity
        )
    )
}