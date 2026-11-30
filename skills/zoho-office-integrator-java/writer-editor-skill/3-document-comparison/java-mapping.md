# Java SDK Mapping: Document Comparison

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1` (the version in `pom.xml`), using `javap` on the resolved jar. Example: `CompareDocument` in `src/main/java/com/zoho/officeintegrator/v1/examples/writer/`.

| Operation | `V1Operations` method | Parameters type | Success type | Status |
|-----------|-----------------------|-----------------|--------------|--------|
| Compare | `compareDocument` | `CompareDocumentParameters` | `CompareDocumentResponse` | confirmed in jar and example |

Returns `APIResponse<WriterResponseHandler>`. For a 2xx status cast `response.getObject()` to `CompareDocumentResponse`; otherwise cast it to `InvalidConfigurationException`.

## Setters and getters

- `CompareDocumentParameters`: `setDocument1(StreamWrapper)`, `setUrl1(String)`, `setDocument2(StreamWrapper)`, `setUrl2(String)`, `setTitle(String)`, `setLang(String)`
- `CompareDocumentResponse`: `getCompareUrl()`, `getSessionDeleteUrl()`

The response also exposes a session delete URL, which the REST page excerpt did not mention.

## Initialisation

See the initialisation snippet in [../../SDK-SETUP.md](../../SDK-SETUP.md).
