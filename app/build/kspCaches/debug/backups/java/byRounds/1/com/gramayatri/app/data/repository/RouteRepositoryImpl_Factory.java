package com.gramayatri.app.data.repository;

import com.google.firebase.database.FirebaseDatabase;
import com.gramayatri.app.data.local.dao.RouteDao;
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
public final class RouteRepositoryImpl_Factory implements Factory<RouteRepositoryImpl> {
  private final Provider<RouteDao> routeDaoProvider;

  private final Provider<FirebaseDatabase> firebaseDatabaseProvider;

  public RouteRepositoryImpl_Factory(Provider<RouteDao> routeDaoProvider,
      Provider<FirebaseDatabase> firebaseDatabaseProvider) {
    this.routeDaoProvider = routeDaoProvider;
    this.firebaseDatabaseProvider = firebaseDatabaseProvider;
  }

  @Override
  public RouteRepositoryImpl get() {
    return newInstance(routeDaoProvider.get(), firebaseDatabaseProvider.get());
  }

  public static RouteRepositoryImpl_Factory create(Provider<RouteDao> routeDaoProvider,
      Provider<FirebaseDatabase> firebaseDatabaseProvider) {
    return new RouteRepositoryImpl_Factory(routeDaoProvider, firebaseDatabaseProvider);
  }

  public static RouteRepositoryImpl newInstance(RouteDao routeDao,
      FirebaseDatabase firebaseDatabase) {
    return new RouteRepositoryImpl(routeDao, firebaseDatabase);
  }
}
