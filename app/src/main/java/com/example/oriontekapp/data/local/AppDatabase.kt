package com.example.oriontekapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.oriontekapp.data.local.dao.AddressDao
import com.example.oriontekapp.data.local.dao.ClientDao
import com.example.oriontekapp.data.local.entity.AddressEntity
import com.example.oriontekapp.data.local.entity.ClientEntity

@Database(
    entities = [ClientEntity::class, AddressEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun clientDao(): ClientDao
    abstract fun addressDao(): AddressDao
}
