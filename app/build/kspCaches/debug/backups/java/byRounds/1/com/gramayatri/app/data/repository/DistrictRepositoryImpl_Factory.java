package com.gramayatri.app.data.repository;

import com.google.firebase.database.FirebaseDatabase;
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
public final class DistrictRepositoryImpl_Factory implements Factory<DistrictRepositoryImpl> {
  private final Provider<FirebaseDatabase> dbProvider;

  public DistrictRepositoryImpl_Factory(Provider<FirebaseDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public DistrictRepositoryImpl get() {
    return newInstance(dbProvider.get());
  }

  public static DistrictRepositoryImpl_Factory create(Provider<FirebaseDatabase> dbProvider) {
    return new DistrictRepositoryImpl_Factory(dbProvider);
  }

  public static DistrictRepositoryImpl newInstance(FirebaseDatabase db) {
    return new DistrictRepositoryImpl(db);
  }
}
