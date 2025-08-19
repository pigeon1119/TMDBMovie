package com.wyg.tmdbmovies.core.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {


    @Provides
    fun provideLoggingInterceptor(): HttpLoggingInterceptor{
        return HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
    }

   @Provides
   @Singleton
   fun provideOkHttpClient(loggingInterceptor: HttpLoggingInterceptor): OkHttpClient {
       val okHttpClient = OkHttpClient.Builder()
       okHttpClient.callTimeout(40, TimeUnit.SECONDS)
       okHttpClient.connectTimeout(40, TimeUnit.SECONDS)
       okHttpClient.readTimeout(40, TimeUnit.SECONDS)
       okHttpClient.writeTimeout(40, TimeUnit.SECONDS)
       okHttpClient.addInterceptor(loggingInterceptor)
       return okHttpClient.build()
   }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient,gsonConverterFactory: GsonConverterFactory): Retrofit {
        return  Retrofit.Builder()
            .baseUrl("http://www.example.com")
            .client(okHttpClient)
            .addConverterFactory(gsonConverterFactory)
            .build()

    }

    @Provides
    fun provideConverterFactory(): GsonConverterFactory  {
        return GsonConverterFactory.create()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }

}