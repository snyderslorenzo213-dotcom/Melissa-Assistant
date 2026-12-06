# Architecture

Melissa is a local-first Android assistant. Cloud model providers and Android actions are optional, configurable adapters rather than mandatory dependencies.

## Core modules

- `app/src/main/java/.../ui`: Jetpack Compose interface
- `app/src/main/java/.../assistant`: chat orchestration and persona rules
- `app/src/main/java/.../memory`: local preferences and encrypted memories
- `app/src/main/java/.../voice`: speech recognition and speech synthesis
- `app/src/main/java/.../actions`: reminders and Android intents
- `app/src/main/java/.../backup`: encrypted export/import

## Memory model

Use explicit memory entries instead of passing unbounded chat history to a model:

- key
- type (preference, event, project, person, reminder, fact)
- value
- language
- confidence
- source
- created/updated timestamps
- optional expiry

New memories require a user-visible save/edit control. Never silently write sensitive or consequential facts.

## Provider contract

```kotlin
interface ChatProvider {
    suspend fun reply(messages: List<ChatMessage>): ProviderReply
}

sealed interface ProviderReply {
    data class Success(val text: String) : ProviderReply
    data class Failure(val message: String) : ProviderReply
}
```

The default provider should be a clear offline fallback that cannot claim knowledge it does not have. Optional providers can be OpenAI-compatible APIs or locally hosted models.

## Voice

Speech recognition and speech synthesis use Android system services initially. For better language coverage, an Afrikaans/Kaaps voice pack can be added by the user. The app must expose when its selected voice is unavailable and fall back explicitly.

## Action safety

- Opening a permitted app is a direct action.
- Navigation, calls, messages and scheduling require explicit consent or Android's platform confirmation flow.
- Reminders are created locally and delivered via exact alarms only with the required permission.
- Every result has `completed`, `cancelled`, or `failed` state.

## Backup

Export the persona, preferences and memories as an encrypted ZIP or binary document using a user-provided password. Import validates schema/version and never enables actions by itself.
