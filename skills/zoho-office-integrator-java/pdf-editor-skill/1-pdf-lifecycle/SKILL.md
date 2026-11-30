# PDF Editor Lifecycle Skill

Open a PDF in the PDF Editor, read its details, or delete it.

Sources: [Edit PDF](https://www.zoho.com/officeintegrator/api/v1/zoho-pdfeditor-edit-document.html), [Document info](https://www.zoho.com/officeintegrator/api/v1/zoho-pdfeditor-document-info.html), [Delete PDF](https://www.zoho.com/officeintegrator/api/v1/zoho-pdfeditor-delete-pdf.html). Java SDK status: [java-mapping.md](java-mapping.md).

Base host: `https://{api.office-integrator_domain}`, the host for your account's data center. Do not assume SG or AE hosts. Read `apikey` from an environment variable or secret store; never write a key value into code, docs, logs or tests.

## Edit PDF

`POST /pdfeditor/officeapi/v1/pdf` (`multipart/form-data`).

| Parameter | Required | Description |
|-----------|----------|-------------|
| `apikey` | Yes | API key |
| `document` or `url` | Yes | Local file or public URL |
| `callback_settings` | Yes | `save_format` (`pdf` or `pdfform`, required), `save_url` (required, max 65535 chars), optional `save_url_params`, `http_method_type` (`post`/`put`), `retries` (0 to 3), `timeout` (1 to 120000 ms) |
| `editor_settings` | No | `unit` (`in`/`mm`), `language` |
| `document_info` | No | `document_id`, `document_name` |
| `user_info` | No | `user_id`, `display_name` |
| `ui_options` | No | `save_button`, `file_menu`: `show` or `hide` |

Values are case-sensitive. The response has the session delete URL, save URL, document and session IDs.

`save_url` must be a public domain on port 443 or 80. By default Zoho pushes `content` (bytes), `filename` and `format`. Defining `save_url_params` replaces those names; use `$content`, `$format` and `$filename` to map them.

## Document Info

`GET /pdfeditor/officeapi/v1/pdf/<document_id>?apikey=...` returns `document_name`, `document_id`, `document_type`, `collaborators_count`, `active_sessions_count` and created and expiry times.

## Delete PDF

`DELETE /pdfeditor/officeapi/v1/pdf/<document_id>?apikey=...` returns `{"document_deleted": true}`.
