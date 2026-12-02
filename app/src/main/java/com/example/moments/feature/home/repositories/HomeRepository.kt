package com.example.moments.feature.home.repositories

import com.example.moments.feature.home.datasource.HomeDatasource

class HomeRepository(private val api: HomeDatasource) {
    suspend fun posts() = api.posts()
    suspend fun post(id: Int) = api.post(id)
}