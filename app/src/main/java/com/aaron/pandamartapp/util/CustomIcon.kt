package com.aaron.pandamartapp.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import com.aaron.pandamartapp.R

object CustomIcon {
    val Filter get() = R.drawable.baseline_tune_24
}

@Composable
// Gets the custom icon
fun getIcon(iconRes: Int): Painter {
    return painterResource(id = iconRes)
}