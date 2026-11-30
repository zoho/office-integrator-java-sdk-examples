# Java SDK Mapping: PDF Editor Session Management

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1`, using `javap`. Examples: `GetPDFDocumentSession`, `DeletePDFDocumentSession` in `src/main/java/com/zoho/officeintegrator/v1/examples/pdfeditor/`.

| Operation | `V1Operations` method | Success type | Status |
|-----------|-----------------------|--------------|--------|
| Session details | `getPdfDocumentSession(String sessionId)` | `SessionMeta` | confirmed in jar and example |
| Delete session | `deletePdfDocumentSession(String sessionId)` | `DocumentSessionDeleteSuccessResponse` | confirmed in jar and example |
| Document sessions | none | none | **not exposed by this SDK version** |

The jar's PDF operations are `editPdf`, `getPdfDocumentSession`, `deletePdfDocumentSession`, `getPdfDocumentInfo`, `deletePdfDocument` and `combinePdf`. There is no PDF document-sessions list method. The closest alternative is the Writer `getAllSessions`, but it targets the Writer endpoint, so do not use it for PDF Editor documents. To list PDF document sessions, generate a REST call from [SKILL.md](SKILL.md) following [SDK-GAPS.md](../../SDK-GAPS.md), labelled as not SDK-backed and unvalidated. A compiled example is [PdfSessionsListRest.java](../../compile-check/PdfSessionsListRest.java).

All return `APIResponse<PdfEditorResponseHandler>`. Cast non-2xx results to `InvalidConfigurationException`. Class getters: see [../../writer-editor-skill/8-session-management/java-mapping.md](../../writer-editor-skill/8-session-management/java-mapping.md).

Initialisation: see [../../SDK-SETUP.md](../../SDK-SETUP.md).
