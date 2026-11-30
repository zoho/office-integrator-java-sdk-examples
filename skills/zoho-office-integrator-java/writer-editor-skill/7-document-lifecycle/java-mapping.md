# Java SDK Mapping: Document Lifecycle

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1`, using `javap`. Examples: `CreateDocument`, `EditDocument`, `CoEditDocument`, `GetDocumentInfo`, `DeleteDocument` in `src/main/java/com/zoho/officeintegrator/v1/examples/writer/`.

| Operation | `V1Operations` method | Parameters type | Success type |
|-----------|-----------------------|-----------------|--------------|
| Create, Edit, Co-edit | `createDocument` | `CreateDocumentParameters` | `CreateDocumentResponse` |
| Document details | `getDocumentInfo(String documentId)` | none | `DocumentMeta` |
| Delete document | `deleteDocument(String documentId)` | none | `DocumentDeleteSuccessResponse` |

All return `APIResponse<WriterResponseHandler>`. For a 2xx status cast `response.getObject()` to the success type; otherwise cast it to `InvalidConfigurationException`. The three editor modes share one method; the difference is whether `setDocument`/`setUrl` is set and the permissions.

- `CreateDocumentParameters`: `setUrl`, `setDocument(StreamWrapper)`, `setCallbackSettings`, `setDocumentDefaults`, `setEditorSettings`, `setPermissions(Map<String,Object>)`, `setDocumentInfo`, `setUserInfo`, `setUiOptions`
- `CreateDocumentResponse`: `getDocumentUrl`, `getDocumentId`, `getSaveUrl`, `getSessionId`, `getSessionDeleteUrl`, `getDocumentDeleteUrl`
- `DocumentMeta`: `getDocumentId`, `getCollaboratorsCount`, `getActiveSessionsCount`, `getDocumentName`, `getDocumentType`, `getCreatedTime`, `getCreatedTimeMs`, `getExpiresOn`, `getExpiresOnMs`
- `DocumentDeleteSuccessResponse`: `getDocumentDeleted()` (Boolean)

Initialisation: see [../../SDK-SETUP.md](../../SDK-SETUP.md).
