package com.ndroid.p2.di

import android.content.Context
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.ndroid.p2.network.RetrofitApiService
import com.ndroid.p2.repo.MyRepository
import com.ndroid.p2.repo.MyRepositoryImpl
import com.ndroid.p2.utils.PreferencesManager
import com.ndroid.p2.utils.SharePreferenceManger
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import javax.inject.Singleton


/**
 * Created by Nityen on 17-10-2025.
 */

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideApiRepository(retrofitApiService: RetrofitApiService): MyRepository {
        return MyRepositoryImpl(retrofitApiService)
    }


    @Provides
    @Singleton
    fun provideSharePreference(@ApplicationContext context: Context): PreferencesManager
    {
        return SharePreferenceManger(context)
    }

}