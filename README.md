# Melissa Assistant

A private, configurable personal assistant for Android, designed around an honest South African female persona, natural English/Afrikaans/Kaaps code-switching, local memory, voice interaction, and user-controlled automation.

## Current MVP

The initial implementation provides:

- Jetpack Compose Android UI
- Speech recognition and text-to-speech abstractions
- Explicit in-app permission requests
- An SQLite-backed encrypted memory design
- Encrypted backup/restore format
- Reminder scheduling
- Android app-navigation intents
- A provider-agnostic chat response interface
- Honest status reporting for every action
- A strict privacy-first architecture

## Stack

- Kotlin
- Jetpack Compose
- AndroidX WorkManager
- Room / SQLCipher
- Android SpeechRecognizer
- Android TextToSpeech
- No mandatory cloud API

## First run

1. Open the project in Android Studio.
2. Let Gradle sync.
3. Choose an Android 8.0+ device or emulator.
4. Grant microphone and notification permissions only if wanted.
5. Configure a local or optional remote model provider.

## Privacy principles

- Memory is stored on-device and may be encrypted.
- External AI providers are disabled until explicitly enabled.
- Sensitive data is excluded from backups unless the user exports it.
- Melissa reports only completed actions.
- Android permission and user confirmation gates cover consequential actions.

See `docs/ARCHITECTURE.md` for the implementation plan.
