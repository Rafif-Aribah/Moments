package com.example.moments.feature.home

import com.example.moments.feature.home.datasource.HomeDatasource
import com.example.moments.feature.home.repositories.HomeRepository
import com.example.priv_starter.feature.home.HomeViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import retrofit2.Retrofit

val homeModule = module {
    single { get<Retrofit>().create(HomeDatasource::class.java) }
    singleOf(::HomeRepository)
    viewModelOf(::HomeViewModel)
}