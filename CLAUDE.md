# PrayerTimes (Android, Kotlin)

Single-module app `:app`, package `com.gals.prayertimes`. Compose + Navigation3, Hilt, Room, Retrofit/Gson, Glance, WorkManager, Timber. minSdk 26. Arabic/RTL UI.

## Commands
- Unit tests (CI): `./gradlew app:testDebugUnitTest`
- Build: `./gradlew app:assembleDebug`
- CI: `.github/workflows/run-quality-checks.yaml` (PRs to `develop`).

## Layout (`app/src/main/java/com/gals/prayertimes/`)
`ads common di handlers(alarm,notification) logging main navigation permissions repository(local,remote) settings tracking ui/theme utils`

## Conventions
- Branches: `<bug|feature|tech|release>/T<issue>_<kebab-desc>`, base `develop`. Issue titles `[Bug]`/`[Tech]`/`[UI]`/`[Feature]`.
- Do not commit unless asked.
- MVI-ish: `@HiltViewModel` exposes `StateFlow<sealed UiState>`; composables render state only.
- Errors: exceptions in `common/Exceptions.kt`, mapped to UI state in ViewModel.
- Dispatchers injected via qualifiers (`@DefaultDispatcher`, `@IODispatcher`), never hardcoded.
- Logging: Timber. UI is RTL; use `start/end`, never `left/right`.
- User-facing strings in `res/values/strings.xml`, never hardcoded in code.
- Tests: JUnit4 + MockK + Turbine + coroutines-test (`app/src/test`).

## Skills (`.claude/skills`)
android-compose-ui, android-data-layer, android-di-hilt, android-error-handling, android-localization, android-module-structure, android-navigation, android-presentation-mvi, android-testing, android-widgets-notifications, caveman (opt-in).

## Tooling setup
- rtk (token-saving Bash hook): `brew install rtk && rtk init -g`, restart Claude Code, verify `rtk init --show`. Only Bash is rewritten; `rtk bypass <cmd>` if output looks garbled. Do not `cargo install rtk` (wrong crate).
- graphify (optional trial, PyPI `graphifyy`): Kotlin/Java supported; exclude `build/ .gradle/ .idea/`.
