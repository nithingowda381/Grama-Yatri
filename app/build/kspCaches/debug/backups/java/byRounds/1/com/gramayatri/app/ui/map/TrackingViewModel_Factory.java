package com.gramayatri.app.ui.map;

import com.gramayatri.app.domain.repository.RouteRepository;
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
public final class TrackingViewModel_Factory implements Factory<TrackingViewModel> {
  private final Provider<RouteRepository> routeRepositoryProvider;

  public TrackingViewModel_Factory(Provider<RouteRepository> routeRepositoryProvider) {
    this.routeRepositoryProvider = routeRepositoryProvider;
  }

  @Override
  public TrackingViewModel get() {
    return newInstance(routeRepositoryProvider.get());
  }

  public static TrackingViewModel_Factory create(
      Provider<RouteRepository> routeRepositoryProvider) {
    return new TrackingViewModel_Factory(routeRepositoryProvider);
  }

  public static TrackingViewModel newInstance(RouteRepository routeRepository) {
    return new TrackingViewModel(routeRepository);
  }
}
