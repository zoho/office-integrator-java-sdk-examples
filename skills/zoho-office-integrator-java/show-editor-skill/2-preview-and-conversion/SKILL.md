# Presentation Preview and Conversion Skill

Sources: [Preview](https://www.zoho.com/officeintegrator/api/v1/zoho-show-preview-presentation.html), [Conversion](https://www.zoho.com/officeintegrator/api/v1/show-conversion-api.html). Java SDK status: [java-mapping.md](java-mapping.md).

Base host: `https://{api.office-integrator_domain}`, the host for your account's data center. Do not assume SG or AE hosts. Read `apikey` from an environment variable or secret store; never write a key value into code, docs, logs or tests.

## Preview

`POST /show/officeapi/v1/presentation/preview` (`multipart/form-data`).

| Parameter | Required | Description |
|-----------|----------|-------------|
| `apikey` | Yes | API key |
| `document` or `url` | Yes | Local file or public URL |
| `language` | No | Default `en` |
| `document_info` | No | `document_id`, `document_name` (default `Untitled`) |

## Convert

`POST /show/officeapi/v1/presentation/convert` (`multipart/form-data`). The response is bytes.

| Parameter | Required | Description |
|-----------|----------|-------------|
| `apikey` | Yes | API key |
| `document` or `url` | Yes | Local file or public URL |
| `format` | Yes | Output format; the docs link to a list of supported formats |
