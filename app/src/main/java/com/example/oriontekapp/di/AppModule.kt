package com.example.oriontekapp.di

import com.example.oriontekapp.data.repository.ClientRepositoryImpl
import com.example.oriontekapp.domain.repository.IClientRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindClientRepository(impl: ClientRepositoryImpl): IClientRepository
}
