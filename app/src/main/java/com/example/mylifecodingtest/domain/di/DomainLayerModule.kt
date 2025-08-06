package com.example.mylifecodingtest.domain.di

import com.example.mylifecodingtest.domain.useCase.GetDataUseCase
import com.example.mylifecodingtest.domain.useCase.GetItemUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import org.koin.dsl.module
import javax.inject.Singleton

val domainLayer = module {

    single<GetDataUseCase> { GetItemUseCaseImpl(get()) }
}

@Module
@InstallIn(SingletonComponent::class)
interface DomainLayerModule{

    @Binds
    @Singleton
    fun bindGetDataUseCase(impl: GetItemUseCaseImpl) : GetDataUseCase
}