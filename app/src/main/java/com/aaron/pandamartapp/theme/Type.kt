package com.aaron.pandamartapp.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.aaron.pandamartapp.R

// Font family
val ebGaramond = FontFamily(
    Font(R.font.ebgaramond_regular, FontWeight.Normal),
    Font(R.font.ebgaramond_medium, FontWeight.Medium),
    Font(R.font.ebgaramond_semibold, FontWeight.SemiBold),
    Font(R.font.ebgaramond_bold, FontWeight.Bold),
    Font(R.font.ebgaramond_extrabold, FontWeight.ExtraBold)
)




// Set of Material typography styles to start with
val Typography = Typography(
    // Top Header
    headlineLarge = TextStyle(
        fontFamily = ebGaramond,
        fontWeight = FontWeight.Normal,
        fontSize = 30.sp,
        color = White
    ),

    // Header for sections
    headlineMedium = TextStyle(
        fontFamily = ebGaramond,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        color = White
    ),

    // Card titles
    titleLarge = TextStyle(
        fontFamily = ebGaramond,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        color = White
    ),


    bodyLarge = TextStyle(
        fontFamily = ebGaramond,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp,
        color = White
    ),

    // Main texts
    bodyMedium = TextStyle(
        fontFamily = ebGaramond,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp,
        color = White
    ),

    bodySmall = TextStyle(
        fontFamily = ebGaramond,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 14.sp,
        letterSpacing = 0.5.sp,
        color = White
    ),
)