package com.example.oriontekapp.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.oriontekapp.data.local.entity.ClientEntity
import com.example.oriontekapp.data.local.entity.ClientWithAddresses
import kotlinx.coroutines.flow.Flow

@Dao
interface ClientDao {
    @Transaction
    @Query("SELECT * FROM clients ORDER BY name ASC")
    fun getClientsWithAddresses(): Flow<List<ClientWithAddresses>>

    @Transaction
    @Query("SELECT * FROM clients WHERE id = :id")
    fun getClientWithAddresses(id: Long): Flow<ClientWithAddresses?>

    @Insert
    suspend fun insertClient(client: ClientEntity): Long

    @Update
    suspend fun updateClient(client: ClientEntity)

    @Delete
    suspend fun deleteClient(client: ClientEntity)
}
