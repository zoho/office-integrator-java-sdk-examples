# Java SDK Mapping: Session Management

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1`, using `javap`. Examples: `GetSessionInfo`, `GetDocumentSessions`, `DeleteDocumentSession` in `src/main/java/com/zoho/officeintegrator/v1/examples/writer/`.

| Operation | `V1Operations` method | Success type |
|-----------|-----------------------|--------------|
| Session information | `getSession(String sessionId)` | `SessionMeta` |
| Document sessions | `getAllSessions(String documentId)` | `AllSessionsResponse` |
| Delete session | `deleteSession(String sessionId)` | `DocumentSessionDeleteSuccessResponse` |

All return `APIResponse<WriterResponseHandler>`. For a 2xx status cast `response.getObject()` to the success type; otherwise cast it to `InvalidConfigurationException`.

- `SessionMeta`: `getStatus`, `getInfo()` (`SessionInfo`), `getUserInfo()` (`SessionUserInfo`)
- `SessionInfo`: `getDocumentId`, `getCreatedTime(Ms)`, `getExpiresOn(Ms)`, `getSessionUrl`, `getSessionDeleteUrl`
- `AllSessionsResponse`: `getDocumentId`, `getCollaboratorsCount`, `getActiveSessionsCount`, `getDocumentName`, `getDocumentType`, `getCreatedTime(Ms)`, `getExpiresOn(Ms)`, `getSessions()` (`List<SessionMeta>`)
- `DocumentSessionDeleteSuccessResponse`: `getSessionDeleted()` (Boolean). The unrelated `SessionDeleteSuccessResponse` has a String `getSessionDelete()`; use the Boolean one for Writer, as the repository example does.

Initialisation: see [../../SDK-SETUP.md](../../SDK-SETUP.md).
