---
name: android-testing
description: Unit testing in PrayerTimes - JUnit4, MockK, Turbine, coroutines-test with TestDispatcherRule; ViewModel and repository tests in app/src/test. Use when writing or reviewing tests. Triggers: "write a test", "unit test", "MockK", "Turbine", "runTest", "TestDispatcherRule", "testDebugUnitTest", "coEvery".
---

# Testing

Run: `./gradlew app:testDebugUnitTest` (also the CI job). Tests in `app/src/test/java/com/gals/prayertimes/` (`viewmodel/`, `settings/...`); helpers in `viewmodel/utils` (`TestDispatcherRule`, `Helper.kt` builders like `testPrayerEntity`).

## Pattern (reference: `viewmodel/MainViewModelTest.kt`)
- JUnit4: `@get:Rule val rule = TestDispatcherRule()` (UnconfinedTestDispatcher as Main), `@Before` builds the ViewModel manually with `mockk()` deps. No Hilt in unit tests.
- Pass the same test dispatcher to the `@DefaultDispatcher`/`@IODispatcher` constructor params.
- MockK: `coEvery { repo.getPrayer(any()) } returns flowOf(entity)`, `every`, `just runs`; `coVerify` for interactions.
- Flows: Turbine `flow.test { assertEquals(...); awaitItem() }`; `runTest { }` for suspend code. Use `delay` only with virtual time.
- Naming: backtick sentence `Given ..., when ..., then ...`.
- Share builders in `Helper.kt`; fakes for `ResourceProvider`/`ScreenUpdater` (`TestScreenUpdater`).
- Cover: every new ViewModel state transition, mapper, and repository cache/network/error branch.
- Date/time: inject clock/date strings; never depend on "now" (DST bug #208 needs fixed-date tests).
