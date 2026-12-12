package com.stackbase.accent.data.sources

import com.stackbase.accent.domain.model.SourceKeys
import com.stackbase.accent.domain.model.SourceSeed

val PinterestSource = SourceSeed(
    key = "${SourceKeys.PINTEREST}:wallpaper_board",
    providerKey = SourceKeys.PINTEREST,
    iconUrl = "https://www.google.com/s2/favicons?sz=128&domain=pinterest.com",
    title = "Pinterest",
    description = "Ultra HD wallpapers from Pinterest",
    showInExplore = true,
    enabledByDefault = true,
    config = "https://www.pinterest.com/wallpapersden/ultra-hd-wallpapers-collections/"
)