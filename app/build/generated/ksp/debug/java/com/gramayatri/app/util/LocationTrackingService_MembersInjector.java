package com.gramayatri.app.util;

import com.gramayatri.app.domain.repository.DistrictRepository;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class LocationTrackingService_MembersInjector implements MembersInjector<LocationTrackingService> {
  private final Provider<DistrictRepository> districtRepositoryProvider;

  public LocationTrackingService_MembersInjector(
      Provider<DistrictRepository> districtRepositoryProvider) {
    this.districtRepositoryProvider = districtRepositoryProvider;
  }

  public static MembersInjector<LocationTrackingService> create(
      Provider<DistrictRepository> districtRepositoryProvider) {
    return new LocationTrackingService_MembersInjector(districtRepositoryProvider);
  }

  @Override
  public void injectMembers(LocationTrackingService instance) {
    injectDistrictRepository(instance, districtRepositoryProvider.get());
  }

  @InjectedFieldSignature("com.gramayatri.app.util.LocationTrackingService.districtRepository")
  public static void injectDistrictRepository(LocationTrackingService instance,
      DistrictRepository districtRepository) {
    instance.districtRepository = districtRepository;
  }
}
