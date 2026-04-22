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
public final class ManageAddressUseCase_Factory implements Factory<ManageAddressUseCase> {
  private final Provider<IClientRepository> repositoryProvider;

  private ManageAddressUseCase_Factory(Provider<IClientRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ManageAddressUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ManageAddressUseCase_Factory create(
      Provider<IClientRepository> repositoryProvider) {
    return new ManageAddressUseCase_Factory(repositoryProvider);
  }

  public static ManageAddressUseCase newInstance(IClientRepository repository) {
    return new ManageAddressUseCase(repository);
  }
}
