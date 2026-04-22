package com.example.oriontekapp.presentation.clientdetail.viewmodel;

import com.example.oriontekapp.domain.usecase.DeleteClientUseCase;
import com.example.oriontekapp.domain.usecase.GetClientUseCase;
import com.example.oriontekapp.domain.usecase.ManageAddressUseCase;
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
public final class ClientDetailViewModel_Factory implements Factory<ClientDetailViewModel> {
  private final Provider<GetClientUseCase> getClientUseCaseProvider;

  private final Provider<ManageAddressUseCase> manageAddressUseCaseProvider;

  private final Provider<DeleteClientUseCase> deleteClientUseCaseProvider;

  private ClientDetailViewModel_Factory(Provider<GetClientUseCase> getClientUseCaseProvider,
      Provider<ManageAddressUseCase> manageAddressUseCaseProvider,
      Provider<DeleteClientUseCase> deleteClientUseCaseProvider) {
    this.getClientUseCaseProvider = getClientUseCaseProvider;
    this.manageAddressUseCaseProvider = manageAddressUseCaseProvider;
    this.deleteClientUseCaseProvider = deleteClientUseCaseProvider;
  }

  @Override
  public ClientDetailViewModel get() {
    return newInstance(getClientUseCaseProvider.get(), manageAddressUseCaseProvider.get(), deleteClientUseCaseProvider.get());
  }

  public static ClientDetailViewModel_Factory create(
      Provider<GetClientUseCase> getClientUseCaseProvider,
      Provider<ManageAddressUseCase> manageAddressUseCaseProvider,
      Provider<DeleteClientUseCase> deleteClientUseCaseProvider) {
    return new ClientDetailViewModel_Factory(getClientUseCaseProvider, manageAddressUseCaseProvider, deleteClientUseCaseProvider);
  }

  public static ClientDetailViewModel newInstance(GetClientUseCase getClientUseCase,
      ManageAddressUseCase manageAddressUseCase, DeleteClientUseCase deleteClientUseCase) {
    return new ClientDetailViewModel(getClientUseCase, manageAddressUseCase, deleteClientUseCase);
  }
}
