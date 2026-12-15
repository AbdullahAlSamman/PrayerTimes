---
name: android-module-structure
description: Where code lives in the single-module PrayerTimes app - package-by-feature layout, dependency direction, version catalog. Use when adding a class/screen/feature, deciding a package, or touching Gradle dependencies. Triggers: "where does X live", "new feature", "add a package", "libs.versions.toml", "dependency".
---

# Project structure (single module `:app`)

No multi-module, no KMP, no convention plugins. Gradle deps go in `gradle/libs.versions.toml` (version catalog), referenced as `libs.*` in `app/build.gradle.kts`.

## Packages (`com.gals.prayertimes`)
| Package | Holds |
|---|---|
| `main/` | Home screen: `MainScreen`, `MainViewModel`, `model/` UI state, `tracker/`, `screens/` |
| `settings/{calendar,notification,privacypolicy,components}` | settings screens, each with own ViewModel |
| `repository/` | repositories; `local/` Room (AppDB, DAOs, entities, data sources); `remote/` Retrofit service, DTOs, adapters |
| `common/` | shared exceptions, qualifiers, `mappers/` (entity/DTO -> UI) |
| `handlers/{alarm,notification}` | alarms, receivers, workers, Glance notification views |
| `permissions/`, `ads/`, `tracking/`, `logging/` | cross-cutting features |
| `navigation/` | Navigation3 host, `Navigator`, nav state |
| `di/` | Hilt modules |
| `ui/theme`, `utils/` | theme, small helpers |

## Rules
- Feature code stays in its feature package; promote to `common/` or `utils/` only when 2+ features use it.
- Direction: UI (screen) -> ViewModel -> repository -> data sources. UI never touches DAO/Retrofit.
- Mapping lives in `common/mappers/`.
- New screen = new package folder with `XScreen`, `XViewModel`, optional `model/`.
