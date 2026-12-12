package com.stackbase.accent.domain.model

import com.stackbase.accent.domain.model.WallpaperItem

data class AlbumDetail(
    val id: Long,
    val title: String,
    val wallpaperCount: Int,
    val wallpapers: List<WallpaperItem>
)


