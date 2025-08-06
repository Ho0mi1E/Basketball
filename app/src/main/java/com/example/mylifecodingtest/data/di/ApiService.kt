package com.example.mylifecodingtest.data.di

import com.example.mylifecodingtest.data.model.TransferItem
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    // Получить список пользователей
    @GET("users")
    suspend fun getUsers(): List<TransferItem>

    // Получить пользователя по ID
    @GET("users/{id}")
    suspend fun getUserById(@Path("id") userId: Int): TransferItem

    // Получить список постов с параметром страницы
    @GET("posts")
    suspend fun getPosts(@Query("page") page: Int, @Query("limit") limit: Int): List<TransferItem>
}