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
public final class DeleteClientUseCase_Factory implements Factory<DeleteClientUseCase> {
  private final Provider<IClientRepository> repositoryProvider;

  private DeleteClientUseCase_Factory(Provider<IClientRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public DeleteClientUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static DeleteClientUseCase_Factory create(Provider<IClientRepository> repositoryProvider) {
    return new DeleteClientUseCase_Factory(repositoryProvider);
  }

  public static DeleteClientUseCase newInstance(IClientRepository repository) {
    return new DeleteClientUseCase(repository);
  }
}
