# Java SDK Setup and Minimal Example

Minimal Java example for Merge Document. Types come from the repository's `MergeAndDownload` example. See [java-mapping.md](writer-editor-skill/1-document-merge/java-mapping.md) for the other operations.

## Prerequisites

- Java 11+, Maven, and the SDK dependency declared in the repository `pom.xml`.
- An Office Integrator API key in the `OFFICE_INTEGRATOR_API_KEY` environment variable.
- Your data-center endpoint in `OFFICE_INTEGRATOR_BASE_URL` (see [getting started](https://www.zoho.com/officeintegrator/api/v1/getting-started.html)).

## Example

```java
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.IOUtils;

import com.zoho.api.authenticator.Auth;
import com.zoho.api.authenticator.Token;
import com.zoho.officeintegrator.Initializer;
import com.zoho.officeintegrator.dc.DataCenter;
import com.zoho.officeintegrator.dc.Environment;
import com.zoho.officeintegrator.logger.Logger;
import com.zoho.officeintegrator.logger.Logger.Levels;
import com.zoho.officeintegrator.util.APIResponse;
import com.zoho.officeintegrator.v1.Authentication;
import com.zoho.officeintegrator.v1.FileBodyWrapper;
import com.zoho.officeintegrator.v1.InvalidConfigurationException;
import com.zoho.officeintegrator.v1.MergeAndDownloadDocumentParameters;
import com.zoho.officeintegrator.v1.V1Operations;
import com.zoho.officeintegrator.v1.WriterResponseHandler;

public class MergeQuickStart {

    public static void main(String[] args) throws Exception {
        initializeSdk();

        V1Operations sdkOperations = new V1Operations();
        MergeAndDownloadDocumentParameters parameters = new MergeAndDownloadDocumentParameters();

        parameters.setFileUrl("https://demo.office-integrator.com/zdocs/OfferLetter.zdoc");
        parameters.setMergeDataJsonUrl("https://demo.office-integrator.com/data/candidates.json");
        parameters.setOutputFormat("pdf");

        APIResponse<WriterResponseHandler> response = sdkOperations.mergeAndDownloadDocument(parameters);
        int status = response.getStatusCode();

        if (status >= 200 && status <= 299) {
            FileBodyWrapper body = (FileBodyWrapper) response.getObject();
            File output = new File(System.getProperty("user.dir"), body.getFile().getName());
            try (InputStream in = body.getFile().getStream(); OutputStream out = new FileOutputStream(output)) {
                IOUtils.copy(in, out);
            }
            System.out.println("Merged document saved to " + output.getPath());
        } else {
            InvalidConfigurationException error = (InvalidConfigurationException) response.getObject();
            System.out.println("Merge failed: " + error.getMessage()
                    + " code=" + error.getCode()
                    + " key=" + error.getKeyName()
                    + " param=" + error.getParameterName());
        }
    }

    // Initialise once at application start-up, before any API call.
    static void initializeSdk() throws Exception {
        Logger logger = new Logger.Builder().level(Levels.INFO).build();

        List<Token> tokens = new ArrayList<Token>();
        tokens.add(new Auth.Builder()
                .addParam("apikey", requireEnv("OFFICE_INTEGRATOR_API_KEY"))
                .authenticationSchema(new Authentication.TokenFlow())
                .build());

        Environment environment = new DataCenter.Production(requireEnv("OFFICE_INTEGRATOR_BASE_URL"));

        new Initializer.Builder()
                .environment(environment)
                .tokens(tokens)
                .logger(logger)
                .initialize();
    }

    static String requireEnv(String name) {
        String value = System.getenv(name);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException("Missing required environment variable: " + name);
        }
        return value;
    }
}
```

## Input variations

| Need | Setter |
|------|--------|
| Template from disk | `setFileContent(new StreamWrapper(path))` |
| Merge data from a JSON file | `setMergeDataJsonContent(new StreamWrapper(path))` |
| Password-protect output | `setPassword(...)` |
| Output as `docx` or `zdoc` | `setOutputFormat("docx")` |

`StreamWrapper` is `com.zoho.officeintegrator.util.StreamWrapper`. Inline `setMergeData(Map)` and the CSV setters also exist in SDK 1.0.1 (see [java-mapping.md](writer-editor-skill/1-document-merge/java-mapping.md)).

## Troubleshooting

| Symptom | Check |
|---------|-------|
| `Missing required environment variable` | Export both variables above |
| Non-2xx with `InvalidConfigurationException` | Read `getKeyName()` and `getParameterName()`; see [Error Codes](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-errors.html) |
| Template not found | `file_url` must be publicly accessible |

Further reading: [SKILL.md](SKILL.md), [merge skill](writer-editor-skill/1-document-merge/SKILL.md).
