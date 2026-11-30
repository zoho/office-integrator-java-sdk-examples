# Java SDK Mapping: Presentation Preview and Conversion

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1`, using `javap`. Examples: `PreviewPresentation`, `ConvertPresentation` in `src/main/java/com/zoho/officeintegrator/v1/examples/show/`.

| Operation | `V1Operations` method | Parameters type | Success type |
|-----------|-----------------------|-----------------|--------------|
| Preview | `createPresentationPreview` | `PresentationPreviewParameters` | `PreviewResponse` |
| Convert | `convertPresentation` | `ConvertPresentationParameters` | `FileBodyWrapper` |

Both return `APIResponse<ShowResponseHandler>`. Cast non-2xx results to `InvalidConfigurationException`.

- `PresentationPreviewParameters`: `setUrl`, `setDocument`, `setLanguage`, `setDocumentInfo(DocumentInfo)`
- `ConvertPresentationParameters`: `setUrl`, `setDocument`, `setFormat`
- `PreviewResponse`: `getPreviewUrl`, `getDocumentId`, `getSessionId`, `getSessionDeleteUrl`, `getDocumentDeleteUrl`
- `FileBodyWrapper`: `getFile()` returns a `StreamWrapper`

Initialisation: see [../../SDK-SETUP.md](../../SDK-SETUP.md).
