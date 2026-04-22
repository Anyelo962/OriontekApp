package com.example.oriontekapp.di;

import com.example.oriontekapp.data.local.AppDatabase;
import com.example.oriontekapp.data.local.dao.ClientDao;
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
public final class DatabaseModule_ProvideClientDaoFactory implements Factory<ClientDao> {
  private final Provider<AppDatabase> dbProvider;

  private DatabaseModule_ProvideClientDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ClientDao get() {
    return provideClientDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideClientDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new DatabaseModule_ProvideClientDaoFactory(dbProvider);
  }

  public static ClientDao provideClientDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideClientDao(db));
  }
}
