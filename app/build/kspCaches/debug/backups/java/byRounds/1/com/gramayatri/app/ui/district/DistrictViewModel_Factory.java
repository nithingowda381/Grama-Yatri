package com.gramayatri.app.ui.district;

import com.gramayatri.app.data.local.DataStoreManager;
import com.gramayatri.app.domain.repository.AuthRepository;
import com.gramayatri.app.domain.repository.DistrictRepository;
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
public final class DistrictViewModel_Factory implements Factory<DistrictViewModel> {
  private final Provider<DataStoreManager> dataStoreManagerProvider;

  private final Provider<DistrictRepository> districtRepositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  public DistrictViewModel_Factory(Provider<DataStoreManager> dataStoreManagerProvider,
      Provider<DistrictRepository> districtRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    this.dataStoreManagerProvider = dataStoreManagerProvider;
    this.districtRepositoryProvider = districtRepositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public DistrictViewModel get() {
    return newInstance(dataStoreManagerProvider.get(), districtRepositoryProvider.get(), authRepositoryProvider.get());
  }

  public static DistrictViewModel_Factory create(
      Provider<DataStoreManager> dataStoreManagerProvider,
      Provider<DistrictRepository> districtRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    return new DistrictViewModel_Factory(dataStoreManagerProvider, districtRepositoryProvider, authRepositoryProvider);
  }

  public static DistrictViewModel newInstance(DataStoreManager dataStoreManager,
      DistrictRepository districtRepository, AuthRepository authRepository) {
    return new DistrictViewModel(dataStoreManager, districtRepository, authRepository);
  }
}
