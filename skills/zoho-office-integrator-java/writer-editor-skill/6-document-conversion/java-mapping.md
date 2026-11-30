# Java SDK Mapping: Document Conversion

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1`, using `javap`. Examples: `ConvertDocument`, `CombinePDFDocuments` in `src/main/java/com/zoho/officeintegrator/v1/examples/writer/`.

| Operation | `V1Operations` method | Parameters type | Success type | Status |
|-----------|-----------------------|-----------------|--------------|--------|
| Convert | `convertDocument` | `DocumentConversionParameters` | `FileBodyWrapper` (unverified cast) | confirmed in jar and example |
| Combine PDFs | `combinePdf` | `CombinePdfParameters` | `FileBodyWrapper` (unverified cast) | confirmed in jar and example |

Both return `APIResponse<WriterResponseHandler>`. The success type is `FileBodyWrapper`: it is the only file-body class among the `WriterResponseHandler` implementations, and the Sheet and Show conversion examples cast to it. Neither Writer example was run. Otherwise cast to `InvalidConfigurationException`.

- `DocumentConversionParameters`: `setDocument(StreamWrapper)`, `setUrl`, `setPassword`, `setOutputOptions(DocumentConversionOutputOptions)`
- `DocumentConversionOutputOptions`: `setFormat`, `setDocumentName`, `setPassword`, `setIncludeChanges`, `setIncludeComments`
- `CombinePdfParameters`: `setFiles(List<StreamWrapper>)`, `setInputOptions(Map<String,Object>)`, `setOutputSettings(CombinePdfOutputSettings)`
- `CombinePdfOutputSettings`: `setName`
- `FileBodyWrapper`: `getFile()` returns a `StreamWrapper`

Initialisation: see [../../SDK-SETUP.md](../../SDK-SETUP.md).
