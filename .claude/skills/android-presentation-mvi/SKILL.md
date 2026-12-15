---
name: android-presentation-mvi
description: Presentation pattern in PrayerTimes - @HiltViewModel exposing StateFlow of sealed UiState, Screen composable rendering state, UI models and mappers. Use when creating/reviewing a ViewModel, screen state, or screen composable. Triggers: "ViewModel", "UiState", "StateFlow", "create a screen", "MainViewModel", "state", "MVI", "collectAsState".
---

# Presentation

## Shape (reference: `main/MainViewModel.kt`, `main/model/MainScreenUiState.kt`)
```kotlin
sealed class XUiState {
    data object Loading : XUiState()
    data class Success(val ...) : XUiState()
    data class Error(val message: String) : XUiState()
}

@HiltViewModel
class XViewModel @Inject constructor(
    @DefaultDispatcher private val dispatcher: CoroutineDispatcher,
    private val repository: XRepository,
    private val resourceProvider: ResourceProvider
) : ViewModel() {
    private val _uiState = MutableStateFlow<XUiState>(XUiState.Loading)
    val uiState: StateFlow<XUiState> = _uiState.asStateFlow()
}
```

## Rules
- Private `MutableStateFlow`, public `asStateFlow()`. Update with `update { }`.
- Collect repository `Flow` with `.onEach/.catch/.launchIn(viewModelScope)`; run heavy mapping on injected dispatcher.
- Screen: `viewModel: XViewModel = hiltViewModel()`, `val state by viewModel.uiState.collectAsState()`, `when (state)` into stateless content composables. Prefer `collectAsStateWithLifecycle` for new code.
- Callbacks (navigation, clicks) passed as lambdas from `PrayerTimesNavHost`; ViewModel never holds NavController or Activity-lifetime objects (ads/permissions via injected managers).
- UI models in `<feature>/model/` are small immutable classes (`@Immutable` for lists); strings resolved via `ResourceProvider`.
- Side-effect tracking via the feature `*Tracker` classes (`main/tracker`).
- Avoid state flicker: don't re-emit Loading when data already shown (see issue #208).
