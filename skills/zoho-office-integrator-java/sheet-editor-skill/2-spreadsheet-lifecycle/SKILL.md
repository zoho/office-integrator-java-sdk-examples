# Spreadsheet Lifecycle Skill

Create, edit, edit with JSON data, co-edit and delete spreadsheets in the Sheet editor.

Sources: [Create](https://www.zoho.com/officeintegrator/api/v1/zoho-sheet-create-spreadsheet.html), [Edit](https://www.zoho.com/officeintegrator/api/v1/zoho-sheet-edit-spreadsheet-v1.html), [Edit with JSON](https://www.zoho.com/officeintegrator/api/v1/zoho-sheet-edit-spreadsheet-with-json-data.html), [Co-edit](https://www.zoho.com/officeintegrator/api/v1/zoho-sheet-co-edit-spreadsheet-v1.html), [Delete](https://www.zoho.com/officeintegrator/api/v1/zoho-sheet-delete-spreadsheet.html). Java SDK status: [java-mapping.md](java-mapping.md).

Base host: `https://{api.office-integrator_domain}`, the host for your account's data center. Do not assume SG or AE hosts. Read `apikey` from an environment variable or secret store; never write a key value into code, docs, logs or tests.

## Create, Edit, Edit with JSON, Co-edit

All four use `POST /sheet/officeapi/v1/spreadsheet` (`multipart/form-data`).

- **Create:** no input file.
- **Edit and Co-edit:** `document` or `url` required.
- **Edit with JSON:** `document` is a JSON file (not a URL), and `callback_settings.savetype` must be `changes_only`.

| Parameter | Required | Description |
|-----------|----------|-------------|
| `apikey` | Yes | API key |
| `callback_settings` | Yes | `save_format` (`zsheet`, `xlsx`, `xls`, `ods`, `csv`, `tsv`; default `xlsx`), `save_url` (required), optional `save_url_params` (max 10 keys) |
| `editor_settings` | No | `language` (default `en`), `country` (default `IN`) |
| `permissions` | No | `document.export` (true), `document.print` (true), `document.edit` (false), `document.allowedformat` (`csv`, `tsv`, `xlsx`, `ods`) |
| `document_info` | No | `document_id`, `document_name` (default `Untitled`) |
| `user_info` | No | `display_name` (default `Guest`) |
| `ui_options` | No | `save_button`: `show` or `hide` |

Values are case-sensitive.

## Delete Spreadsheet

`DELETE /sheet/officeapi/v1/spreadsheet/<document_id>?apikey=...`. Take `document_id` from an earlier response.
