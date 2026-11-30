# Java SDK Mapping: Spreadsheet Preview, Download and Conversion

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1`, using `javap`. Examples: `PreviewSpreadSheet`, `ConvertSpreadsheet` in `src/main/java/com/zoho/officeintegrator/v1/examples/sheet/`. No example exists for download.

| Operation | `V1Operations` method | Parameters type | Success type |
|-----------|-----------------------|-----------------|--------------|
| Preview | `createSheetPreview` | `SheetPreviewParameters` | `SheetPreviewResponse` |
| Download | `downloadSheet(String documentId, SheetDownloadParameters)` | `SheetDownloadParameters` | `FileBodyWrapper` (the only file-body class among `SheetResponseHandler` implementations; no example, not run) |
| Convert | `convertSheet` | `SheetConversionParameters` | `FileBodyWrapper` |

All return `APIResponse<SheetResponseHandler>`. Cast non-2xx results to `InvalidConfigurationException`.

- `SheetPreviewParameters`: `setUrl`, `setDocument`, `setLanguage`, `setPermissions(Map)`
- `SheetPreviewResponse`: `getGridviewUrl`, `getPreviewUrl`, `getDocumentId`, `getSessionId`, `getSessionDeleteUrl`, `getDocumentDeleteUrl`
- `SheetDownloadParameters`: `setFormat`
- `SheetConversionParameters`: `setUrl`, `setDocument`, `setOutputOptions(SheetConversionOutputOptions)`
- `SheetConversionOutputOptions`: `setFormat`, `setDocumentName`
- `FileBodyWrapper`: `getFile()` returns a `StreamWrapper`

Initialisation: see [../../SDK-SETUP.md](../../SDK-SETUP.md).
