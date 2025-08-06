package com.example.mylifecodingtest.presintation.di

import com.example.mylifecodingtest.presintation.ItemsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val presintationLayer = module {

    viewModel { ItemsViewModel(get()) }
}