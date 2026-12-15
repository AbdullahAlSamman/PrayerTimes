---
name: android-di-hilt
description: Hilt dependency injection in PrayerTimes - modules in `di/`, @HiltViewModel, dispatcher qualifiers, WorkManager/hilt-work. Use when adding a dependency, provider, ViewModel, qualifier or worker. Triggers: "inject", "Hilt", "@Provides", "@Module", "HiltViewModel", "hiltViewModel", "DI module", "qualifier".
---

# Hilt DI

## Rules
- All modules live in `app/src/main/java/com/gals/prayertimes/di/` (`DatabaseModule`, `NetworkModule`, `DispatchersModule`, `HandlersModule`, ...). One module per concern, `@InstallIn(SingletonComponent::class)`.
- `object` modules with `@Provides` for third-party/factory-built types; `@Binds` (abstract class) for interface -> impl.
- Own classes: constructor `@Inject` (see `PrayersRepository`), no module needed.
- ViewModels: `@HiltViewModel class X @Inject constructor(...)`; get in the screen composable with `hiltViewModel()`. Never pass ViewModels down the tree.
- Dispatchers: inject `@DefaultDispatcher` / `@IODispatcher` (`common/CustomAnnotations.kt`) as `CoroutineDispatcher`. Never `Dispatchers.IO` directly (tests need to swap).
- Workers: `@HiltWorker` + `@AssistedInject`; factory wired in `handlers/alarm/AlarmWorkerFacotry.kt`.
- Context: `@ApplicationContext`.

## Example
```kotlin
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides fun providePrayerDao(appDB: AppDB): PrayerDao = appDB.prayerDao
}
```

## Checklist
- [ ] Constructor `@Inject` if possible, else `@Provides` in matching `di/` module
- [ ] Qualifier for any duplicated type (dispatchers, screen updaters)
- [ ] Test constructs the class manually with fakes/MockK (no Hilt in unit tests)
