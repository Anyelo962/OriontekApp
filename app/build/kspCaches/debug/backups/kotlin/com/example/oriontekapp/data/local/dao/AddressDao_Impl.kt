package com.example.oriontekapp.`data`.local.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.example.oriontekapp.`data`.local.entity.AddressEntity
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class AddressDao_Impl(
  __db: RoomDatabase,
) : AddressDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfAddressEntity: EntityInsertAdapter<AddressEntity>

  private val __deleteAdapterOfAddressEntity: EntityDeleteOrUpdateAdapter<AddressEntity>

  private val __updateAdapterOfAddressEntity: EntityDeleteOrUpdateAdapter<AddressEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfAddressEntity = object : EntityInsertAdapter<AddressEntity>() {
      protected override fun createQuery(): String =
          "INSERT OR ABORT INTO `addresses` (`id`,`clientId`,`street`,`city`,`country`) VALUES (nullif(?, 0),?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: AddressEntity) {
        statement.bindLong(1, entity.id)
        statement.bindLong(2, entity.clientId)
        statement.bindText(3, entity.street)
        statement.bindText(4, entity.city)
        statement.bindText(5, entity.country)
      }
    }
    this.__deleteAdapterOfAddressEntity = object : EntityDeleteOrUpdateAdapter<AddressEntity>() {
      protected override fun createQuery(): String = "DELETE FROM `addresses` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: AddressEntity) {
        statement.bindLong(1, entity.id)
      }
    }
    this.__updateAdapterOfAddressEntity = object : EntityDeleteOrUpdateAdapter<AddressEntity>() {
      protected override fun createQuery(): String =
          "UPDATE OR ABORT `addresses` SET `id` = ?,`clientId` = ?,`street` = ?,`city` = ?,`country` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: AddressEntity) {
        statement.bindLong(1, entity.id)
        statement.bindLong(2, entity.clientId)
        statement.bindText(3, entity.street)
        statement.bindText(4, entity.city)
        statement.bindText(5, entity.country)
        statement.bindLong(6, entity.id)
      }
    }
  }

  public override suspend fun insertAddress(address: AddressEntity): Unit = performSuspending(__db,
      false, true) { _connection ->
    __insertAdapterOfAddressEntity.insert(_connection, address)
  }

  public override suspend fun deleteAddress(address: AddressEntity): Unit = performSuspending(__db,
      false, true) { _connection ->
    __deleteAdapterOfAddressEntity.handle(_connection, address)
  }

  public override suspend fun updateAddress(address: AddressEntity): Unit = performSuspending(__db,
      false, true) { _connection ->
    __updateAdapterOfAddressEntity.handle(_connection, address)
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
