package com.example.appnews.Data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("top-headlines")
    suspend fun getTopNews(
        @Query("country") country: String = "es",
        @Query("lang") language: String = "es",
        @Query("category") category: String = "general",
        @Query("apikey") apiKey: String = "0d84a6a14b506629dbc4af0cacfb4c7f"
    ): NewsResponse

    companion object {
        private var apiService: ApiService? = null
        private const val BASE_URL = "https://gnews.io/api/v4/"

        fun getInstance(): ApiService {
            if (apiService == null) {
                apiService = Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
                    .create(ApiService::class.java)
            }
            return apiService!!
        }
    }
}