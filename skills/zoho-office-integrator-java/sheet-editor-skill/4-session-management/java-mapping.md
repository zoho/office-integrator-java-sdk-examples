# Java SDK Mapping: Spreadsheet Session Management

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1`, using `javap`. Examples: `GetSessionInfo`, `DeleteSpreadsheetSession` in `src/main/java/com/zoho/officeintegrator/v1/examples/sheet/`.

| Operation | `V1Operations` method | Success type |
|-----------|-----------------------|--------------|
| Session information | `getSheetSession(String sessionId)` | `SessionMeta` |
| Delete session | `deleteSheetSession(String sessionId)` | `SessionDeleteSuccessResponse` (`getSessionDelete()`, String) |

Both return `APIResponse<SheetResponseHandler>`. Cast non-2xx results to `InvalidConfigurationException`. `SessionMeta` getters: see [../../writer-editor-skill/8-session-management/java-mapping.md](../../writer-editor-skill/8-session-management/java-mapping.md).

Initialisation: see [../../SDK-SETUP.md](../../SDK-SETUP.md).
