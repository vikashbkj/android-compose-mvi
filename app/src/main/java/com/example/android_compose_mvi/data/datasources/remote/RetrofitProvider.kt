package com.example.android_compose_mvi.data.datasources.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitProvider {
    private fun provideLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
    }

    private fun provideOKHttpClient(): OkHttpClient {
        return OkHttpClient
            .Builder()
            .addInterceptor(provideLoggingInterceptor())
            .callTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    private fun converterFactory(): GsonConverterFactory {
        val converterFactory = GsonConverterFactory.create()
        return converterFactory
    }

    private fun provideRetrofit(): Retrofit {
        return Retrofit.Builder().baseUrl("https://jsonplaceholder.typicode.com/").addConverterFactory(converterFactory()).build()
    }
}