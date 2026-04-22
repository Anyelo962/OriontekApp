package com.example.oriontekapp.di;

import com.example.oriontekapp.data.local.AppDatabase;
import com.example.oriontekapp.data.local.dao.AddressDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class DatabaseModule_ProvideAddressDaoFactory implements Factory<AddressDao> {
  private final Provider<AppDatabase> dbProvider;

  private DatabaseModule_ProvideAddressDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public AddressDao get() {
    return provideAddressDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideAddressDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new DatabaseModule_ProvideAddressDaoFactory(dbProvider);
  }

  public static AddressDao provideAddressDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideAddressDao(db));
  }
}
