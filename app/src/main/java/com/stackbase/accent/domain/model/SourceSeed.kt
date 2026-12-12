package com.stackbase.accent.domain.model

import com.stackbase.accent.data.sources.RedditSource
import com.stackbase.accent.data.sources.WallhavenSource

/**
 * Describes a built-in source that should be preloaded into the local database on first launch.
 */
data class SourceSeed(
    val key: String,
    val providerKey: String = key,
    val iconRes: Int? = null,
    val iconUrl: String? = null,
    val title: String,
    val description: String,
    val showInExplore: Boolean,
    val enabledByDefault: Boolean,
    val isLocal: Boolean = false,
    val config: String? = null
)

/** List of default sources bundled with the app. */
val DefaultSources: List<SourceSeed> = listOf(
    WallhavenSource,
    RedditSource
)
