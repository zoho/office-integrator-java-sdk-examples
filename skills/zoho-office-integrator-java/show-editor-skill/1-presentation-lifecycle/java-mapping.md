# Java SDK Mapping: Presentation Lifecycle

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1`, using `javap`. Examples: `CreatePresentation`, `EditPresentation`, `CoEditPresentation`, `DeletePresentation` in `src/main/java/com/zoho/officeintegrator/v1/examples/show/`.

| Operation | `V1Operations` method | Parameters type | Success type |
|-----------|-----------------------|-----------------|--------------|
| Create, Edit, Co-edit | `createPresentation` | `CreatePresentationParameters` | `CreateDocumentResponse` |
| Delete | `deletePresentation(String documentId)` | none | `FileDeleteSuccessResponse` |

Both return `APIResponse<ShowResponseHandler>`. For a 2xx status cast `response.getObject()` to the success type; otherwise cast it to `InvalidConfigurationException`.

- `CreatePresentationParameters`: `setUrl`, `setDocument(StreamWrapper)`, `setCallbackSettings(CallbackSettings)`, `setEditorSettings(ZohoShowEditorSettings)`, `setPermissions(Map<String,Object>)`, `setDocumentInfo(DocumentInfo)`, `setUserInfo(UserInfo)`
- `ZohoShowEditorSettings`: `setLanguage` (compile-checked)
- `CreateDocumentResponse`: see [../../writer-editor-skill/7-document-lifecycle/java-mapping.md](../../writer-editor-skill/7-document-lifecycle/java-mapping.md).
- `FileDeleteSuccessResponse`: `getDocDelete()` (String)

Initialisation: see [../../SDK-SETUP.md](../../SDK-SETUP.md).
