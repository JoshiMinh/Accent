package com.stackbase.accent.core.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.stackbase.accent.data.local.AccentDatabase
import com.stackbase.accent.data.local.AlbumDao
import com.stackbase.accent.data.local.SourceDao
import com.stackbase.accent.data.local.WallpaperDao
import com.stackbase.accent.data.repository.settingsDataStore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AccentDatabase {
        return AccentDatabase.getInstance(context)
    }

    @Provides
    fun provideSourceDao(database: AccentDatabase): SourceDao = database.sourceDao()

    @Provides
    fun provideWallpaperDao(database: AccentDatabase): WallpaperDao = database.wallpaperDao()

    @Provides
    fun provideAlbumDao(database: AccentDatabase): AlbumDao = database.albumDao()

    @Provides
    @Singleton
    fun provideSettingsDataStore(@ApplicationContext context: Context): DataStore<Preferences> {
        return context.settingsDataStore
    }

    @Provides
    @Singleton
    fun provideIoDispatcher(): CoroutineDispatcher = Dispatchers.IO
}
