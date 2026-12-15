package com.adrienmandroid.composecv.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

//The screen and bottomBar element informations
data class BottomNavElement(
    val route: String,
    @StringRes val name: Int,
    @DrawableRes val imageSelected: Int,
    @DrawableRes val imageUnSelected: Int,
)