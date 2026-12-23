# Changelog

## 1.0.14

- Open the AI and Minecraft pages (ai.cbgpu.com, minecraft.cbgpu.com) inside the app, without the native bridge.
- Timetable widget shows every period (it stopped at the sixth), in two columns on long days.
- Meal and timetable widgets read the same service as the website.
- School sign-in can be saved on the phone (only after asking) and signs in again by itself once
  the page's own security check passes.

## 1.0.13

- Authenticate timetable widgets and bind their labels, class preferences and caches to the server-selected verified school.
- Clear pending widget results across school/account changes and retain the official brand.

## 1.0.12

- Apply the supplied official CBGPU brand artwork to adaptive/legacy launcher icons, light/dark splash screens, native notifications and widgets without stretching the mark.
- Preserve the existing signing certificate, login storage and application ID.

## 1.0.11

- Replace the Android Flutter engine with a standalone Kotlin shell and Rust JNI policy core while retaining the current CBGPU design.
- Preserve package identity, existing signing certificate, WebView cookies, widget IDs and native session migration.
- Bind native notifications, alarms and private widgets to the current signed-in account.
- Require trusted main-frame origins for native bridge calls and retain HttpOnly shared-session rotation.
- Add real Android emulator coverage for WebView/JNI, cookie isolation, Keystore migration and legacy push suppression.

## 1.0.10

- Add capability-negotiated native workspace tabs with the website’s existing labels, Lucide geometry, Pretendard typeface and theme colors.
- Preserve the WebView and login session while navigating through the client router.
- Keep old APK navigation unchanged and hide native tabs for dialogs, the keyboard and full-screen AI.

## 1.0.9

- Open the screen carried by a push notification when it is tapped (signup and GPU request notifications open the phone admin screen).


## 1.0.8

- Expose the installed Android version to the trusted app website so it can show updates only when a newer signed build is available.
- Preserve optional dismissal and the system APK installation flow.

## Unreleased

- Extract CBGPU-app into an independently maintained organization repository.
- Preserve component authorship/history and add component-scoped CI and setup.
- See docs/MIGRATION.md for the original source commit and history mapping.
