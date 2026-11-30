# Document Comparison Skill

Compare two versions of a document. The API takes both versions and returns a comparison viewer URL that opens in Writer with the differences highlighted.

Source: the official [Comparison API](https://www.zoho.com/officeintegrator/api/v1/writer-comparison-api.html). Java SDK status: [java-mapping.md](java-mapping.md).

## Operation

`POST /writer/officeapi/v1/document/compare`, `multipart/form-data`, on `https://{api.office-integrator_domain}`. Use the host for your account's data center, see [getting started](https://www.zoho.com/officeintegrator/api/v1/getting-started.html). Do not assume SG or AE hosts.

## Authentication

The request carries `apikey`. Read it from an environment variable or secret store; never write a key value into code, docs, logs or tests.

## Parameters

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `apikey` | String | Yes | API key |
| `document1` or `url1` | File or String | Yes | The old version, from disk or a public URL |
| `document2` or `url2` | File or String | Yes | The updated version, from disk or a public URL |
| `title` | String | No | Title for the comparison. If omitted, Writer combines the two document names |
| `lang` | String | No | Interface language, default `en` ([supported languages](https://www.zoho.com/officeintegrator/help/supported-languages.html)) |

```bash
curl --request POST "{BASE_URL}/writer/officeapi/v1/document/compare" \
  --form "apikey=$OFFICE_INTEGRATOR_API_KEY" \
  --form "document1=@Sample_V1.docx" \
  --form "document2=@Sample_V2.docx"
```

## Response

A comparison viewer URL. Opening it in a browser shows both documents with changes highlighted. The documentation does not show the JSON key in what was read; the SDK response type exposes it as the compare URL.

Errors: see the [comparison error codes](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-errors.html#comparedoc_errors).

## Notes

- This is a viewer URL, not a downloadable diff file.
- Each version can independently come from a file or a URL.
