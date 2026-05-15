package com.gramayatri.app.ui;

import com.gramayatri.app.data.local.DataStoreManager;
import com.gramayatri.app.domain.repository.AuthRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "KotlinInternalInJava"
})
public final class MainViewModel_Factory implements Factory<MainViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<DataStoreManager> dataStoreManagerProvider;

  public MainViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<DataStoreManager> dataStoreManagerProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.dataStoreManagerProvider = dataStoreManagerProvider;
  }

  @Override
  public MainViewModel get() {
    return newInstance(authRepositoryProvider.get(), dataStoreManagerProvider.get());
  }

  public static MainViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<DataStoreManager> dataStoreManagerProvider) {
    return new MainViewModel_Factory(authRepositoryProvider, dataStoreManagerProvider);
  }

  public static MainViewModel newInstance(AuthRepository authRepository,
      DataStoreManager dataStoreManager) {
    return new MainViewModel(authRepository, dataStoreManager);
  }
}
