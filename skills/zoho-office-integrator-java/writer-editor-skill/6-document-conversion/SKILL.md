# Document Conversion Skill

Convert a Writer document to another format, and combine PDFs into one.

Sources: [Conversion API](https://www.zoho.com/officeintegrator/api/v1/writer-conversion-api.html), [Combine PDFs](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-combine-pdfs.html). Java SDK status: [java-mapping.md](java-mapping.md).

Base host: `https://{api.office-integrator_domain}`, the host for your account's data center. Do not assume SG or AE hosts. Read `apikey` from an environment variable or secret store; never write a key value into code, docs, logs or tests.

## Convert Document

`POST /writer/officeapi/v1/document/convert` (`multipart/form-data`). The response is the converted file as bytes.

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `apikey` | String | Yes | API key |
| `document` or `url` | File or String | Yes | Local file or public URL |
| `output_options` | JSON | Yes | See below |
| `password` | String | No | Password of a protected input document |

`output_options`:

| Key | Required | Values / default |
|-----|----------|------------------|
| `format` | Yes | `docx`, `zdoc`, `doc`, `odt`, `html`, `pdf` and more; default `docx` |
| `document_name` | Yes | Output file name |
| `password` | No | Protect the converted document |
| `include_changes` | No | `as_markups` (default), `all` (accept), `none` (reject) |
| `include_comments` | No | `all` (default), `none` |

## Combine PDFs

`POST /writer/officeapi/v1/documents/pdf/combine` (`multipart/form-data`). The response is the combined PDF as bytes.

| Parameter | Required | Description |
|-----------|----------|-------------|
| `apikey` | Yes | API key |
| `files` | Yes | Up to 5 PDFs, up to 10 MB each |
| `output_settings` | No | `{"name": <file name>}`; default `output.pdf` |
| `input_options` | No | Per-file `page_ranges`, keyed by 1-based file position, e.g. `{"1":{"page_ranges":"3,5,7"},"2":{"page_ranges":"1-3,5"}}` |
