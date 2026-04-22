package com.example.oriontekapp.domain.usecase;

import com.example.oriontekapp.domain.repository.IClientRepository;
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
public final class GetClientsUseCase_Factory implements Factory<GetClientsUseCase> {
  private final Provider<IClientRepository> repositoryProvider;

  private GetClientsUseCase_Factory(Provider<IClientRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetClientsUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetClientsUseCase_Factory create(Provider<IClientRepository> repositoryProvider) {
    return new GetClientsUseCase_Factory(repositoryProvider);
  }

  public static GetClientsUseCase newInstance(IClientRepository repository) {
    return new GetClientsUseCase(repository);
  }
}
