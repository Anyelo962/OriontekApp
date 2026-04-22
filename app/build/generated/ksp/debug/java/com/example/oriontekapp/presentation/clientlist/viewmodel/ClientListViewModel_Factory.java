package com.example.oriontekapp.presentation.clientlist.viewmodel;

import com.example.oriontekapp.domain.usecase.DeleteClientUseCase;
import com.example.oriontekapp.domain.usecase.GetClientsUseCase;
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
public final class ClientListViewModel_Factory implements Factory<ClientListViewModel> {
  private final Provider<GetClientsUseCase> getClientsUseCaseProvider;

  private final Provider<DeleteClientUseCase> deleteClientUseCaseProvider;

  private ClientListViewModel_Factory(Provider<GetClientsUseCase> getClientsUseCaseProvider,
      Provider<DeleteClientUseCase> deleteClientUseCaseProvider) {
    this.getClientsUseCaseProvider = getClientsUseCaseProvider;
    this.deleteClientUseCaseProvider = deleteClientUseCaseProvider;
  }

  @Override
  public ClientListViewModel get() {
    return newInstance(getClientsUseCaseProvider.get(), deleteClientUseCaseProvider.get());
  }

  public static ClientListViewModel_Factory create(
      Provider<GetClientsUseCase> getClientsUseCaseProvider,
      Provider<DeleteClientUseCase> deleteClientUseCaseProvider) {
    return new ClientListViewModel_Factory(getClientsUseCaseProvider, deleteClientUseCaseProvider);
  }

  public static ClientListViewModel newInstance(GetClientsUseCase getClientsUseCase,
      DeleteClientUseCase deleteClientUseCase) {
    return new ClientListViewModel(getClientsUseCase, deleteClientUseCase);
  }
}
