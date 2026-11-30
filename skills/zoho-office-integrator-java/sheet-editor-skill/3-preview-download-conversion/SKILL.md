# Spreadsheet Preview, Download and Conversion Skill

Sources: [Preview](https://www.zoho.com/officeintegrator/api/v1/zoho-sheet-preview-spreadsheet.html), [Download](https://www.zoho.com/officeintegrator/api/v1/sheet-download-api.html), [Conversion](https://www.zoho.com/officeintegrator/api/v1/sheet-conversion-api.html). Java SDK status: [java-mapping.md](java-mapping.md).

Base host: `https://{api.office-integrator_domain}`, the host for your account's data center. Do not assume SG or AE hosts. Read `apikey` from an environment variable or secret store; never write a key value into code, docs, logs or tests.

## Preview

`POST /sheet/officeapi/v1/spreadsheet/preview` (`multipart/form-data`).

| Parameter | Required | Description |
|-----------|----------|-------------|
| `apikey` | Yes | API key |
| `document` or `url` | Yes | Local file or public URL |
| `language` | No | Default `en` |
| `permissions` | No | `document.export`, `document.print` |

## Download

`GET /sheet/officeapi/v1/spreadsheet/<document_id>/download?apikey=...&format=...`. `format` is required: `zsheet`, `xlsx`, `xls`, `ods`, `csv`, `tsv` or `pdf`. The response is bytes.

## Convert

`POST /sheet/officeapi/v1/spreadsheet/convert` (`multipart/form-data`). The response is bytes.

| Parameter | Required | Description |
|-----------|----------|-------------|
| `apikey` | Yes | API key |
| `document` or `url` | Yes | Local file or public URL |
| `output_options` | Yes | `format` (`xlsx`, `xls`, `csv`, `tsv`, `ods`, `html`, `pdf`; default `xlsx`) and `document_name`, both required |
