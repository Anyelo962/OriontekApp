package com.example.oriontekapp.`data`.local.dao

import androidx.collection.LongSparseArray
import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.appendPlaceholders
import androidx.room.util.getColumnIndex
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.room.util.recursiveFetchLongSparseArray
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.SQLiteStatement
import com.example.oriontekapp.`data`.local.entity.AddressEntity
import com.example.oriontekapp.`data`.local.entity.ClientEntity
import com.example.oriontekapp.`data`.local.entity.ClientWithAddresses
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlin.text.StringBuilder
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class ClientDao_Impl(
  __db: RoomDatabase,
) : ClientDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfClientEntity: EntityInsertAdapter<ClientEntity>

  private val __deleteAdapterOfClientEntity: EntityDeleteOrUpdateAdapter<ClientEntity>

  private val __updateAdapterOfClientEntity: EntityDeleteOrUpdateAdapter<ClientEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfClientEntity = object : EntityInsertAdapter<ClientEntity>() {
      protected override fun createQuery(): String =
          "INSERT OR ABORT INTO `clients` (`id`,`name`,`email`) VALUES (nullif(?, 0),?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: ClientEntity) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.name)
        statement.bindText(3, entity.email)
      }
    }
    this.__deleteAdapterOfClientEntity = object : EntityDeleteOrUpdateAdapter<ClientEntity>() {
      protected override fun createQuery(): String = "DELETE FROM `clients` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: ClientEntity) {
        statement.bindLong(1, entity.id)
      }
    }
    this.__updateAdapterOfClientEntity = object : EntityDeleteOrUpdateAdapter<ClientEntity>() {
      protected override fun createQuery(): String =
          "UPDATE OR ABORT `clients` SET `id` = ?,`name` = ?,`email` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: ClientEntity) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.name)
        statement.bindText(3, entity.email)
        statement.bindLong(4, entity.id)
      }
    }
  }

  public override suspend fun insertClient(client: ClientEntity): Long = performSuspending(__db,
      false, true) { _connection ->
    val _result: Long = __insertAdapterOfClientEntity.insertAndReturnId(_connection, client)
    _result
  }

  public override suspend fun deleteClient(client: ClientEntity): Unit = performSuspending(__db,
      false, true) { _connection ->
    __deleteAdapterOfClientEntity.handle(_connection, client)
  }

  public override suspend fun updateClient(client: ClientEntity): Unit = performSuspending(__db,
      false, true) { _connection ->
    __updateAdapterOfClientEntity.handle(_connection, client)
  }

  public override fun getClientsWithAddresses(): Flow<List<ClientWithAddresses>> {
    val _sql: String = "SELECT * FROM clients ORDER BY name ASC"
    return createFlow(__db, true, arrayOf("addresses", "clients")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfEmail: Int = getColumnIndexOrThrow(_stmt, "email")
        val _collectionAddresses: LongSparseArray<MutableList<AddressEntity>> =
            LongSparseArray<MutableList<AddressEntity>>()
        while (_stmt.step()) {
          val _tmpKey: Long
          _tmpKey = _stmt.getLong(_columnIndexOfId)
          if (!_collectionAddresses.containsKey(_tmpKey)) {
            _collectionAddresses.put(_tmpKey, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipaddressesAscomExampleOriontekappDataLocalEntityAddressEntity(_connection,
            _collectionAddresses)
        val _result: MutableList<ClientWithAddresses> = mutableListOf()
        while (_stmt.step()) {
          val _item: ClientWithAddresses
          val _tmpClient: ClientEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpEmail: String
          _tmpEmail = _stmt.getText(_columnIndexOfEmail)
          _tmpClient = ClientEntity(_tmpId,_tmpName,_tmpEmail)
          val _tmpAddressesCollection: MutableList<AddressEntity>
          val _tmpKey_1: Long
          _tmpKey_1 = _stmt.getLong(_columnIndexOfId)
          _tmpAddressesCollection = checkNotNull(_collectionAddresses.get(_tmpKey_1))
          _item = ClientWithAddresses(_tmpClient,_tmpAddressesCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getClientWithAddresses(id: Long): Flow<ClientWithAddresses?> {
    val _sql: String = "SELECT * FROM clients WHERE id = ?"
    return createFlow(__db, true, arrayOf("addresses", "clients")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfEmail: Int = getColumnIndexOrThrow(_stmt, "email")
        val _collectionAddresses: LongSparseArray<MutableList<AddressEntity>> =
            LongSparseArray<MutableList<AddressEntity>>()
        while (_stmt.step()) {
          val _tmpKey: Long
          _tmpKey = _stmt.getLong(_columnIndexOfId)
          if (!_collectionAddresses.containsKey(_tmpKey)) {
            _collectionAddresses.put(_tmpKey, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipaddressesAscomExampleOriontekappDataLocalEntityAddressEntity(_connection,
            _collectionAddresses)
        val _result: ClientWithAddresses?
        if (_stmt.step()) {
          val _tmpClient: ClientEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpEmail: String
          _tmpEmail = _stmt.getText(_columnIndexOfEmail)
          _tmpClient = ClientEntity(_tmpId,_tmpName,_tmpEmail)
          val _tmpAddressesCollection: MutableList<AddressEntity>
          val _tmpKey_1: Long
          _tmpKey_1 = _stmt.getLong(_columnIndexOfId)
          _tmpAddressesCollection = checkNotNull(_collectionAddresses.get(_tmpKey_1))
          _result = ClientWithAddresses(_tmpClient,_tmpAddressesCollection)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  private
      fun __fetchRelationshipaddressesAscomExampleOriontekappDataLocalEntityAddressEntity(_connection: SQLiteConnection,
      _map: LongSparseArray<MutableList<AddressEntity>>) {
    if (_map.isEmpty()) {
      return
    }
    if (_map.size() > 999) {
      recursiveFetchLongSparseArray(_map, true) { _tmpMap ->
        __fetchRelationshipaddressesAscomExampleOriontekappDataLocalEntityAddressEntity(_connection,
            _tmpMap)
      }
      return
    }
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT `id`,`clientId`,`street`,`city`,`country` FROM `addresses` WHERE `clientId` IN (")
    val _inputSize: Int = _map.size()
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    val _stmt: SQLiteStatement = _connection.prepare(_sql)
    var _argIndex: Int = 1
    for (i in 0 until _map.size()) {
      val _item: Long = _map.keyAt(i)
      _stmt.bindLong(_argIndex, _item)
      _argIndex++
    }
    try {
      val _itemKeyIndex: Int = getColumnIndex(_stmt, "clientId")
      if (_itemKeyIndex == -1) {
        return
      }
      val _columnIndexOfId: Int = 0
      val _columnIndexOfClientId: Int = 1
      val _columnIndexOfStreet: Int = 2
      val _columnIndexOfCity: Int = 3
      val _columnIndexOfCountry: Int = 4
      while (_stmt.step()) {
        val _tmpKey: Long
        _tmpKey = _stmt.getLong(_itemKeyIndex)
        val _tmpRelation: MutableList<AddressEntity>? = _map.get(_tmpKey)
        if (_tmpRelation != null) {
          val _item_1: AddressEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpClientId: Long
          _tmpClientId = _stmt.getLong(_columnIndexOfClientId)
          val _tmpStreet: String
          _tmpStreet = _stmt.getText(_columnIndexOfStreet)
          val _tmpCity: String
          _tmpCity = _stmt.getText(_columnIndexOfCity)
          val _tmpCountry: String
          _tmpCountry = _stmt.getText(_columnIndexOfCountry)
          _item_1 = AddressEntity(_tmpId,_tmpClientId,_tmpStreet,_tmpCity,_tmpCountry)
          _tmpRelation.add(_item_1)
        }
      }
    } finally {
      _stmt.close()
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
