# Java SDK Mapping: Presentation Session Management

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1`, using `javap`. Examples: `GetSessionInfo`, `DeletePresentationSession` in `src/main/java/com/zoho/officeintegrator/v1/examples/show/`.

| Operation | `V1Operations` method | Success type |
|-----------|-----------------------|--------------|
| Session information | `getPresentationSession(String sessionId)` | `SessionMeta` |
| Delete session | `deletePresentationSession(String sessionId)` | `SessionDeleteSuccessResponse` (`getSessionDelete()`, String) |

Both return `APIResponse<ShowResponseHandler>`. Cast non-2xx results to `InvalidConfigurationException`. `SessionMeta` getters: see [../../writer-editor-skill/8-session-management/java-mapping.md](../../writer-editor-skill/8-session-management/java-mapping.md).

Initialisation: see [../../SDK-SETUP.md](../../SDK-SETUP.md).
