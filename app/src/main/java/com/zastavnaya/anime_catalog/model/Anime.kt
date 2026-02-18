package com.zastavnaya.anime_catalog.model

import androidx.annotation.StringRes
import androidx.annotation.DrawableRes

data class Anime (
    @StringRes val titleResourceId: Int,
    @StringRes val descriptionResourceId: Int,
    @DrawableRes val imageResourceId: Int
)