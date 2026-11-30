# Java SDK Mapping: Watermarking

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1` (the version in `pom.xml`), using `javap` on the resolved jar. Example: `WatermarkDocument` in `src/main/java/com/zoho/officeintegrator/v1/examples/writer/`.

| Operation | `V1Operations` method | Parameters type | Success type | Status |
|-----------|-----------------------|-----------------|--------------|--------|
| Watermark with Text | `createWatermarkDocument` | `WatermarkParameters` | `FileBodyWrapper` | confirmed in jar and example |

Returns `APIResponse<WriterResponseHandler>`. For a 2xx status cast `response.getObject()` to `FileBodyWrapper` and read `getFile().getName()` and `getFile().getStream()`; otherwise cast it to `InvalidConfigurationException`.

## Setters

- `WatermarkParameters`: `setUrl(String)`, `setDocument(StreamWrapper)`, `setWatermarkSettings(WatermarkSettings)`
- `WatermarkSettings`: `setText`, `setType`, `setOrientation`, `setFontName`, `setFontSize(Integer)`, `setFontColor`, `setOpacity(Double)`

The SDK exposes no image watermark settings.

The repository example sets the opacity to `70.00`. The Node.js sample in the docs notes an SDK error (`getWrappedResponse` on null) for this operation; this was not reproduced in Java.

## Initialisation

See the initialisation snippet in [../../SDK-SETUP.md](../../SDK-SETUP.md).
