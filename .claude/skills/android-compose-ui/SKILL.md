---
name: android-compose-ui
description: Compose UI conventions for PrayerTimes - stateless composables, theme in ui/theme, RTL, previews via utils/CustomPreview, landscape/portrait screens, recomposition hygiene. Use when writing or reviewing composables, previews, animations or theming. Triggers: "composable", "Compose", "Modifier", "preview", "recomposition", "LazyColumn", "theme", "landscape", "tablet", "edge-to-edge".
---

# Compose UI

- UI is dumb: composables render state and forward lambdas. No business logic, no repository calls, no formatting of dates/prayers (do it in ViewModel/mappers).
- Split Root (gets ViewModel via `hiltViewModel()`, collects state) and stateless content composable that takes plain params; previews target the content one.
- Theme from `ui/theme` (`Theme.kt`, `Color.kt`, `Typography.kt`, `Shapes.kt`); no hardcoded colors/fonts in screens. Dimensions via `res/values/dimens.xml` or `dp` constants.
- Separate `PrayerPortraitScreen` / `PrayerLandscapeScreen` exist; keep both in sync and test tablet landscape (T169). Use `utils/ScreenConfiguration`.
- Edge-to-edge is enabled (T188): apply `WindowInsets` padding at the screen level.
- RTL: `start/end`, `Arrangement.Start/End`; text from `stringResource`.
- Lists: stable `key`, `@Immutable`/`@Stable` on UI models, hoist lambdas, `remember` derived values, `derivedStateOf` for computed flags.
- Effects: `LaunchedEffect(key)` with real keys; no side effects in composition.
- Accessibility: `contentDescription` for icons/images (from strings), 48dp touch targets.
- Previews: use `utils/CustomPreview.kt` annotations (RTL, orientations); previews must not need Hilt.
- Deprecated style API cleanup is tracked in #195.
