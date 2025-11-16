package com.ndroid.p2.di

import android.util.Log
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.ndroid.p2.network.AppConstant
import com.ndroid.p2.network.RetrofitApiService
import com.ndroid.p2.utils.SharePreferenceManger
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton


/**
 * Created by Nityen on 17-10-2025.
 */


@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {


    @Provides
    @Singleton
    fun provideAuthInterceptor(sharePreferenceManger: SharePreferenceManger): Interceptor {
        return Interceptor { chain ->
            val originalRequest = chain.request()
            val token = sharePreferenceManger.accessToken

            val requestBuilder = originalRequest.newBuilder()

            Log.d("token", "access token: $token")
            if (!token.isNullOrEmpty()) {
                requestBuilder.addHeader("Authorization", "Bearer $token")
            }

            chain.proceed(requestBuilder.build())

        }
    }

    @Provides
    @Singleton
    fun provideHttpClient(authInterceptor: Interceptor): OkHttpClient {
        val loggerInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

//        // Header interceptor for common headers
//        val headerInterceptor = okhttp3.Interceptor { chain ->
//            val originalRequest = chain.request()
//            val requestBuilder = originalRequest.newBuilder()
//                .addHeader("Content-Type", "application/json")
//                .addHeader("Accept", "application/json")
//                // Add more common headers here
//                // .addHeader("Authorization", "Bearer your_token_here")
//                // .addHeader("User-Agent", "YourApp/1.0")
//
//            chain.proceed(requestBuilder.build())
//        }

        return OkHttpClient.Builder()
             // Add header interceptor first
            .addInterceptor(authInterceptor)    // Add auth interceptor
            .addInterceptor(loggerInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }


    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        val contentType = "application/json".toMediaType()

        val json = Json {
            ignoreUnknownKeys = true
            isLenient = true
        }


        return Retrofit.Builder()
            .baseUrl(AppConstant.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofitApiService(retrofit: Retrofit): RetrofitApiService {
        return retrofit.create(RetrofitApiService::class.java)
    }
}