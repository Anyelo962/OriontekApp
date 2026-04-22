package com.example.oriontekapp.presentation.clientform.viewmodel;

import com.example.oriontekapp.domain.usecase.GetClientUseCase;
import com.example.oriontekapp.domain.usecase.SaveClientUseCase;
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
public final class ClientFormViewModel_Factory implements Factory<ClientFormViewModel> {
  private final Provider<GetClientUseCase> getClientUseCaseProvider;

  private final Provider<SaveClientUseCase> saveClientUseCaseProvider;

  private ClientFormViewModel_Factory(Provider<GetClientUseCase> getClientUseCaseProvider,
      Provider<SaveClientUseCase> saveClientUseCaseProvider) {
    this.getClientUseCaseProvider = getClientUseCaseProvider;
    this.saveClientUseCaseProvider = saveClientUseCaseProvider;
  }

  @Override
  public ClientFormViewModel get() {
    return newInstance(getClientUseCaseProvider.get(), saveClientUseCaseProvider.get());
  }

  public static ClientFormViewModel_Factory create(
      Provider<GetClientUseCase> getClientUseCaseProvider,
      Provider<SaveClientUseCase> saveClientUseCaseProvider) {
    return new ClientFormViewModel_Factory(getClientUseCaseProvider, saveClientUseCaseProvider);
  }

  public static ClientFormViewModel newInstance(GetClientUseCase getClientUseCase,
      SaveClientUseCase saveClientUseCase) {
    return new ClientFormViewModel(getClientUseCase, saveClientUseCase);
  }
}
