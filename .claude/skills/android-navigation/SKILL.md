---
name: android-navigation
description: Navigation3 setup in PrayerTimes - NavDestination keys, entryProvider, Navigator, NavigationState, permission gating. Use when adding a route/screen, navigating, or changing the nav drawer. Triggers: "navigate", "route", "NavDestination", "Navigation3", "NavKey", "entry", "back stack", "drawer".
---

# Navigation (androidx.navigation3, `navigation/`)

- Routes: `@Serializable sealed class NavDestination : NavKey` in `PrayerTimesNavHost` (`data object` for no-arg, `data class` with args, e.g. `Permission(nextDestination)`).
- Wiring: `entryProvider<NavKey> { entry<NavDestination.X> { XScreen(...) } }` inside `PrayerTimesNavHost`, shown with `NavDisplay`. Dialogs via `DialogSceneStrategy`.
- Navigate only through `Navigator` (`navigate`, `goBack`, `navigateToGrantPermission`); state in `NavigationState` with `topLevelRoutes`. Do not touch the back stack directly.
- Screens receive lambdas (`onBackClicked`), never the navigator.
- Drawer items: `NavigationMenuTarget` enum + `NavigationDrawerMenu.kt`; map target -> destination in the `Home` entry.
- Permission-gated screens: route through `navigateToGrantPermission(granted, destination)`.

## Add a screen
- [ ] Add `data object` to `NavDestination`
- [ ] Add `entry<...>` in `PrayerTimesNavHost`
- [ ] Add to `topLevelRoutes` only if drawer top-level
- [ ] Add menu target if reachable from drawer
