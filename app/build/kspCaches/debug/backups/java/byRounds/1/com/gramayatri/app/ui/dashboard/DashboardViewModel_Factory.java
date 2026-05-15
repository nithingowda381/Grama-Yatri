package com.gramayatri.app.ui.dashboard;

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
public final class DashboardViewModel_Factory implements Factory<DashboardViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<DistrictRepository> districtRepositoryProvider;

  private final Provider<DataStoreManager> dataStoreManagerProvider;

  public DashboardViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<DistrictRepository> districtRepositoryProvider,
      Provider<DataStoreManager> dataStoreManagerProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.districtRepositoryProvider = districtRepositoryProvider;
    this.dataStoreManagerProvider = dataStoreManagerProvider;
  }

  @Override
  public DashboardViewModel get() {
    return newInstance(authRepositoryProvider.get(), districtRepositoryProvider.get(), dataStoreManagerProvider.get());
  }

  public static DashboardViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<DistrictRepository> districtRepositoryProvider,
      Provider<DataStoreManager> dataStoreManagerProvider) {
    return new DashboardViewModel_Factory(authRepositoryProvider, districtRepositoryProvider, dataStoreManagerProvider);
  }

  public static DashboardViewModel newInstance(AuthRepository authRepository,
      DistrictRepository districtRepository, DataStoreManager dataStoreManager) {
    return new DashboardViewModel(authRepository, districtRepository, dataStoreManager);
  }
}
