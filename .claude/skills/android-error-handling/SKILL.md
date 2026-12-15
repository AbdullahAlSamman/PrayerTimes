---
name: android-error-handling
description: Error handling pattern in PrayerTimes - typed exceptions from repositories mapped to UI error state in ViewModels. Use when handling network/DB/server failures, adding exceptions, or showing error screens. Triggers: "error", "exception", "ConnectivityException", "ServerException", "ErrorScreen", "catch", "failure state".
---

# Error handling

The project uses exceptions, not a `Result<T,E>` wrapper.

## Flow
1. Data layer (`repository/`) throws typed exceptions from `common/Exceptions.kt`: `ConnectivityException` (offline), `ServerException` (bad body/5xx), `NetworkException` (other HTTP).
2. Repository exposes `Flow<T>`; no swallowing. `flowOn(@IODispatcher)`.
3. ViewModel collects with `.catch { }`, maps exception -> `MainScreenUiState.Error(message)` via `ResourceProvider` strings; logs with `Timber.e(e)`.
4. Screen renders `ErrorScreen` from state. Composables never catch.

## Rules
- Catch specific exceptions first; never catch `CancellationException` (rethrow).
- Never `printStackTrace()` or `println`; use Timber.
- New failure type = new class in `Exceptions.kt` + one mapping branch in the ViewModel + a string.
- Error text from `strings.xml`, never raw `e.message` shown to users.
