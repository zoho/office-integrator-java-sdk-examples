# Java SDK Mapping: PDF Editor Lifecycle

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1`, using `javap`. Examples: `EditPDFDocument`, `GetPDFDocumentInfo`, `DeletePDFDocument` in `src/main/java/com/zoho/officeintegrator/v1/examples/pdfeditor/`.

| Operation | `V1Operations` method | Parameters type | Success type |
|-----------|-----------------------|-----------------|--------------|
| Edit PDF | `editPdf` | `EditPdfParameters` | `CreateDocumentResponse` |
| Document info | `getPdfDocumentInfo(String documentId)` | none | `DocumentMeta` |
| Delete PDF | `deletePdfDocument(String documentId)` | none | `DocumentDeleteSuccessResponse` |

All return `APIResponse<PdfEditorResponseHandler>`. For a 2xx status cast `response.getObject()` to the success type; otherwise cast it to `InvalidConfigurationException`.

- `EditPdfParameters`: `setUrl`, `setDocument(StreamWrapper)`, `setCallbackSettings(CallbackSettings)`, `setEditorSettings(PdfEditorSettings)`, `setDocumentInfo(DocumentInfo)`, `setUserInfo(UserInfo)`, `setUiOptions(PdfEditorUiOptions)`
- `PdfEditorSettings`: `setUnit`, `setLanguage`
- `PdfEditorUiOptions`: `setSaveButton`, `setFileMenu` (compile-checked)
- `CreateDocumentResponse`, `DocumentMeta`, `DocumentDeleteSuccessResponse`: see [../../writer-editor-skill/7-document-lifecycle/java-mapping.md](../../writer-editor-skill/7-document-lifecycle/java-mapping.md).

Initialisation: see [../../SDK-SETUP.md](../../SDK-SETUP.md).
