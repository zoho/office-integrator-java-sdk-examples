# Java SDK Mapping: Document Preview

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1`, using `javap`. Example: `PreviewDocument` in `src/main/java/com/zoho/officeintegrator/v1/examples/writer/`.

| Operation | `V1Operations` method | Parameters type | Success type | Status |
|-----------|-----------------------|-----------------|--------------|--------|
| Preview | `createDocumentPreview` | `PreviewParameters` | `PreviewResponse` | confirmed in jar and example |

Returns `APIResponse<WriterResponseHandler>`. For a 2xx status cast `response.getObject()` to `PreviewResponse`; otherwise cast it to `InvalidConfigurationException`.

- `PreviewParameters`: `setUrl`, `setDocument(StreamWrapper)`, `setDocumentInfo(PreviewDocumentInfo)`, `setPermissions(Map<String,Object>)`
- `PreviewDocumentInfo`: `setDocumentName`
- `PreviewResponse`: `getPreviewUrl`, `getDocumentId`, `getSessionId`, `getSessionDeleteUrl`, `getDocumentDeleteUrl`

No `setLang` was found on `PreviewParameters`; the `lang` parameter is not settable through this SDK version. If it is required, use a REST call per [SDK-GAPS.md](../../SDK-GAPS.md).

Initialisation: see [../../SDK-SETUP.md](../../SDK-SETUP.md).
