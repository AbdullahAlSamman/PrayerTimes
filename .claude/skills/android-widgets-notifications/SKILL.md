---
name: android-widgets-notifications
description: Prayer alarms, notifications and Glance notification views in PrayerTimes - AlarmHandler, receivers, WorkManager worker, NotificationHandler, channels, permissions. Use when changing prayer reminders, notification layout/sound, boot rescheduling, or Glance views. Triggers: "alarm", "notification", "Glance", "AlarmReceiver", "WorkManager", "boot", "channel", "exact alarm", "notification permission".
---

# Alarms & notifications (`handlers/`)

Flow: `AlarmHandler` schedules exact alarms (`AlarmItem`) -> `AlarmReceiver` fires -> enqueues `AlarmWorker` (Hilt worker via `AlarmWorkerFacotry`) -> `NotificationHandler.showAlarmNotification` builds the notification. `BootCompletedReceiver` reschedules after reboot.

## Rules
- Notification body is a Glance view rendered to RemoteViews: `GlanceRemoteViews().compose(context, ...)` in `NotificationHandler`, views in `NotificationGlanceViews.kt` (`@OptIn(ExperimentalGlanceRemoteViewsApi)`). Layout direction is forced RTL (T194): verify RTL and landscape/tablet (T169) when editing.
- One channel per `NotificationType` (id, name, sound via `getNotificationChannelID/Name/Sound`); creating a new sound/type = new channel id (channels are immutable once created).
- Permissions: POST_NOTIFICATIONS and exact-alarm go through `permissions/` (`PermissionsManager`, `PermissionScreen`); never schedule before granted.
- Receivers stay tiny: no heavy work, hand off to the worker.
- Reschedule when settings change, date changes, timezone/DST changes, and on boot.
- Inject handlers via `di/HandlersModule`; test scheduling logic with fakes (no real AlarmManager).
