package com.example.oriontekapp.di

import android.content.Context
import androidx.room.Room
import com.example.oriontekapp.data.local.AppDatabase
import com.example.oriontekapp.data.local.dao.AddressDao
import com.example.oriontekapp.data.local.dao.ClientDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "oriontek_db"
        ).build()

    @Provides
    fun provideClientDao(db: AppDatabase): ClientDao = db.clientDao()

    @Provides
    fun provideAddressDao(db: AppDatabase): AddressDao = db.addressDao()
}
