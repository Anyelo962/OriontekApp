package com.example.oriontekapp.data.repository;

import com.example.oriontekapp.data.local.dao.AddressDao;
import com.example.oriontekapp.data.local.dao.ClientDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class ClientRepositoryImpl_Factory implements Factory<ClientRepositoryImpl> {
  private final Provider<ClientDao> clientDaoProvider;

  private final Provider<AddressDao> addressDaoProvider;

  private ClientRepositoryImpl_Factory(Provider<ClientDao> clientDaoProvider,
      Provider<AddressDao> addressDaoProvider) {
    this.clientDaoProvider = clientDaoProvider;
    this.addressDaoProvider = addressDaoProvider;
  }

  @Override
  public ClientRepositoryImpl get() {
    return newInstance(clientDaoProvider.get(), addressDaoProvider.get());
  }

  public static ClientRepositoryImpl_Factory create(Provider<ClientDao> clientDaoProvider,
      Provider<AddressDao> addressDaoProvider) {
    return new ClientRepositoryImpl_Factory(clientDaoProvider, addressDaoProvider);
  }

  public static ClientRepositoryImpl newInstance(ClientDao clientDao, AddressDao addressDao) {
    return new ClientRepositoryImpl(clientDao, addressDao);
  }
}
