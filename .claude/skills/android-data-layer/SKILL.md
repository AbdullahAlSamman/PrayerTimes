---
name: android-data-layer
description: Data layer in PrayerTimes - Room (AppDB, DAOs, entities), Retrofit + Gson service, local/remote data sources, repositories with Flow, mappers. Use when adding a DAO, entity, API endpoint, data source, repository, mapper or DTO. Triggers: "Room", "DAO", "entity", "Retrofit", "endpoint", "repository", "data source", "DTO", "mapper", "migration", "cache".
---

# Data layer (`repository/`)

```
repository/PrayersRepository.kt      public API, returns Flow, cache-first
repository/local/   AppDB, *Dao, entities/, *LocalDataSource, Converters
repository/remote/  PrayerService (Retrofit), *RemoteDataSource, model/ (DTOs), PrayerTypeAdapter (Gson)
common/mappers/Mappers.kt            DTO -> entity -> UI model
```

## Rules
- Repository: `@Inject` constructor with `@IODispatcher`, local + remote data sources; cache-first (`isTodayPrayerExists` -> emit local, else fetch, insert, emit). Wrap in `flow { }.flowOn(dispatcher)`.
- Data sources wrap DAO / service one-to-one, no logic.
- Retrofit: suspend functions returning `Response<T>`; check `isSuccessful` and body, throw `ServerException`/`NetworkException`/`ConnectivityException` (see android-error-handling). Check connectivity via `utils/SystemUtils`.
- Gson with custom `TypeAdapter` for odd shapes; DTOs only in `remote/model`, entities only in `local/entities`. UI never sees DTO/entity: map in `common/mappers`.
- Room: bump `AppDB` version and add a `Migration` for schema changes; do not rely on `fallbackToDestructiveMigration` for user data (T180 migration bug). Expose `Flow` from DAO for observation, `suspend` for one-shots.
- Dates: prefer `java.time.LocalDate` (issue #147); wire formats via `utils/DateFormatter`.
- Provide Retrofit/Room via `di/NetworkModule` / `di/DatabaseModule`.
