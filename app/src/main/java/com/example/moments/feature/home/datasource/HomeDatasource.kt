package com.example.moments.feature.home.datasource

import com.example.moments.feature.home.models.PostModel
import retrofit2.http.GET
import retrofit2.http.Path

interface HomeDatasource {
    @GET("posts") suspend fun posts(): List<PostModel>
    @GET("posts/{id}") suspend fun post(@Path("id") id: Int): PostModel
}