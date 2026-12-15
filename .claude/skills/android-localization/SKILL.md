---
name: android-localization
description: String resources and RTL rules for PrayerTimes (Arabic-first UI). Use when adding or changing user-facing text, strings.xml, layout direction, or formatting numbers/dates. Triggers: "add a string", "strings.xml", "Arabic", "RTL", "translate", "stringResource", "hardcoded text".
---

# Strings & RTL

- All user-facing text lives in `app/src/main/res/values/strings.xml` (the app is Arabic UI; default values file holds Arabic text). Never hardcode text in Kotlin/Compose.
- Names: lower snake_case, `[feature]_[description]_[role]` for new strings (e.g. `calendar_month_title`). Existing `text_*` names stay as-is.
- Compose: `stringResource(R.string.x)`. ViewModels have no Context; use `utils/ResourceProvider` (injected) to resolve strings, as `MainViewModel` does.
- Placeholders indexed: `%1$s`, `%2$d`, so word order can change.
- Plurals via `<plurals>` + `pluralStringResource` (Arabic has 6 forms; define `zero/one/two/few/many/other`).
- RTL: use `start`/`end` paddings and `Arrangement.Start/End`, never `left/right`. Glance notification views are forced RTL (T194); verify new Glance layouts in RTL.
- Previews: use the RTL helpers in `utils/CustomPreview.kt`.
- If adding another language later, add `values-<lang>/strings.xml` with every key.
