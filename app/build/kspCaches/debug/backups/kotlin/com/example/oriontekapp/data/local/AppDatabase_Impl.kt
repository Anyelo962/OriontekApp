package com.example.oriontekapp.`data`.local

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import com.example.oriontekapp.`data`.local.dao.AddressDao
import com.example.oriontekapp.`data`.local.dao.AddressDao_Impl
import com.example.oriontekapp.`data`.local.dao.ClientDao
import com.example.oriontekapp.`data`.local.dao.ClientDao_Impl
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class AppDatabase_Impl : AppDatabase() {
  private val _clientDao: Lazy<ClientDao> = lazy {
    ClientDao_Impl(this)
  }

  private val _addressDao: Lazy<AddressDao> = lazy {
    AddressDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(1,
        "1437a5248574a016df1ba265f2895721", "2876377068b4d157aaec3d5f6ec0a7e4") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `clients` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `email` TEXT NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `addresses` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `clientId` INTEGER NOT NULL, `street` TEXT NOT NULL, `city` TEXT NOT NULL, `country` TEXT NOT NULL, FOREIGN KEY(`clientId`) REFERENCES `clients`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_addresses_clientId` ON `addresses` (`clientId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1437a5248574a016df1ba265f2895721')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `clients`")
        connection.execSQL("DROP TABLE IF EXISTS `addresses`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        connection.execSQL("PRAGMA foreign_keys = ON")
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection):
          RoomOpenDelegate.ValidationResult {
        val _columnsClients: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsClients.put("id", TableInfo.Column("id", "INTEGER", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsClients.put("name", TableInfo.Column("name", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsClients.put("email", TableInfo.Column("email", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysClients: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesClients: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoClients: TableInfo = TableInfo("clients", _columnsClients, _foreignKeysClients,
            _indicesClients)
        val _existingClients: TableInfo = read(connection, "clients")
        if (!_infoClients.equals(_existingClients)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |clients(com.example.oriontekapp.data.local.entity.ClientEntity).
              | Expected:
              |""".trimMargin() + _infoClients + """
              |
              | Found:
              |""".trimMargin() + _existingClients)
        }
        val _columnsAddresses: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsAddresses.put("id", TableInfo.Column("id", "INTEGER", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsAddresses.put("clientId", TableInfo.Column("clientId", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsAddresses.put("street", TableInfo.Column("street", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsAddresses.put("city", TableInfo.Column("city", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsAddresses.put("country", TableInfo.Column("country", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysAddresses: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysAddresses.add(TableInfo.ForeignKey("clients", "CASCADE", "NO ACTION",
            listOf("clientId"), listOf("id")))
        val _indicesAddresses: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesAddresses.add(TableInfo.Index("index_addresses_clientId", false, listOf("clientId"),
            listOf("ASC")))
        val _infoAddresses: TableInfo = TableInfo("addresses", _columnsAddresses,
            _foreignKeysAddresses, _indicesAddresses)
        val _existingAddresses: TableInfo = read(connection, "addresses")
        if (!_infoAddresses.equals(_existingAddresses)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |addresses(com.example.oriontekapp.data.local.entity.AddressEntity).
              | Expected:
              |""".trimMargin() + _infoAddresses + """
              |
              | Found:
              |""".trimMargin() + _existingAddresses)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "clients", "addresses")
  }

  public override fun clearAllTables() {
    super.performClear(true, "clients", "addresses")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(ClientDao::class, ClientDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(AddressDao::class, AddressDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override
      fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>):
      List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun clientDao(): ClientDao = _clientDao.value

  public override fun addressDao(): AddressDao = _addressDao.value
}
