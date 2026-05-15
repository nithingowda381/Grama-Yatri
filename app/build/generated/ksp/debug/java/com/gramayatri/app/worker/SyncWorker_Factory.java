package com.gramayatri.app.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.gramayatri.app.domain.repository.RouteRepository;
import dagger.internal.DaggerGenerated;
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
public final class SyncWorker_Factory {
  private final Provider<RouteRepository> routeRepositoryProvider;

  public SyncWorker_Factory(Provider<RouteRepository> routeRepositoryProvider) {
    this.routeRepositoryProvider = routeRepositoryProvider;
  }

  public SyncWorker get(Context appContext, WorkerParameters workerParams) {
    return newInstance(appContext, workerParams, routeRepositoryProvider.get());
  }

  public static SyncWorker_Factory create(Provider<RouteRepository> routeRepositoryProvider) {
    return new SyncWorker_Factory(routeRepositoryProvider);
  }

  public static SyncWorker newInstance(Context appContext, WorkerParameters workerParams,
      RouteRepository routeRepository) {
    return new SyncWorker(appContext, workerParams, routeRepository);
  }
}
