package com.example.mylifecodingtest.data.di

import com.example.mylifecodingtest.data.repository.ItemRepositoryImpl
import com.example.mylifecodingtest.domain.repository.ItemRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


val datalayerModule = module {
    single<ItemRepository> { ItemRepositoryImpl() }
}

@Module
@InstallIn(SingletonComponent::class)
abstract class DataLayerModule {
    companion object {
        @Provides
        @Singleton
        fun provideRetrofit(): Retrofit {
            return Retrofit.Builder()
                .baseUrl("BASE_URL")
                .addConverterFactory(GsonConverterFactory.create()) // или MoshiConverterFactory
                .build()
        }
    }

    @Binds
    @Singleton
    abstract fun bindItemRepository(impl: ItemRepositoryImpl): ItemRepository

}