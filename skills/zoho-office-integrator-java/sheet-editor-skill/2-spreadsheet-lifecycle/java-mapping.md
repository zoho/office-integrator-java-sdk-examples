# Java SDK Mapping: Spreadsheet Lifecycle

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1`, using `javap`. Examples: `CreateSpreadsheet`, `EditSpreadsheet`, `CoEditSpreadsheet`, `DeleteSpreadsheet` in `src/main/java/com/zoho/officeintegrator/v1/examples/sheet/`.

| Operation | `V1Operations` method | Parameters type | Success type |
|-----------|-----------------------|-----------------|--------------|
| Create, Edit, Co-edit | `createSheet` | `CreateSheetParameters` | `CreateSheetResponse` |
| Edit with JSON | `createSheet` (inferred) | `CreateSheetParameters` | `CreateSheetResponse` |
| Delete | `deleteSheet(String documentId)` | none | `FileDeleteSuccessResponse` |

All return `APIResponse<SheetResponseHandler>`. For a 2xx status cast `response.getObject()` to the success type; otherwise cast it to `InvalidConfigurationException`.

- `CreateSheetParameters`: `setUrl`, `setDocument(StreamWrapper)`, `setCallbackSettings(SheetCallbackSettings)`, `setEditorSettings(SheetEditorSettings)`, `setPermissions(Map<String,Object>)`, `setDocumentInfo(DocumentInfo)`, `setUserInfo(SheetUserSettings)`, `setUiOptions(SheetUiOptions)`
- `SheetCallbackSettings`: `setSaveFormat`, `setSaveUrl`, `setSaveUrlParams(Map)`, `setSaveUrlHeaders(Map)`
- `CreateSheetResponse`: `setDocumentUrl`, `setDocumentId`, `setSaveUrl`, `setSessionId`, `setSessionDeleteUrl`, `setDocumentDeleteUrl`, `setGridviewUrl` (matching getters)
- `FileDeleteSuccessResponse`: `getDocDelete()` (String)

**Gap:** the docs require `callback_settings.savetype = changes_only` for Edit with JSON, but `SheetCallbackSettings` has no `savetype` setter. Edit with JSON may not be fully supported by this SDK version; there is also no repository example for it. If the user needs Edit with JSON, generate it as a REST call from [SKILL.md](SKILL.md) following [SDK-GAPS.md](../../SDK-GAPS.md), labelled as not SDK-backed and unvalidated.

Initialisation: see [../../SDK-SETUP.md](../../SDK-SETUP.md).
