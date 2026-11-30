# Document Lifecycle Skill

Create, edit and co-edit a document in the Writer editor, then get its details or delete it.

Sources: [Create](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-create-document.html), [Edit](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-edit-document.html), [Co-edit](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-co-edit-document.html), [Document details](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-document-details.html), [Delete document](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-delete-document.html). Java SDK status: [java-mapping.md](java-mapping.md).

Base host: `https://{api.office-integrator_domain}`, the host for your account's data center. Do not assume SG or AE hosts. Read `apikey` from an environment variable or secret store; never write a key value into code, docs, logs or tests.

## Create, Edit, Co-edit

All three use `POST /writer/officeapi/v1/documents` (`multipart/form-data`) and return a document URL, document ID, save URL, session ID and delete URLs.

- **Create:** no input file; opens a new blank document.
- **Edit:** `document` or `url` is required. Password-protected `docx` is supported, maximum 10 MB.
- **Co-edit:** same input as Edit. Several users open the same `document_id` at once. Set `permissions` `document.edit` to `false` for co-view.

| Parameter | Required | Description |
|-----------|----------|-------------|
| `apikey` | Yes | API key |
| `document` or `url` | Edit, Co-edit | Input file |
| `callback_settings` | No | `save_format`, `save_url`, `http_method_type`, `retries`, `timeout`, `save_url_params`, `save_url_headers` |
| `document_defaults` | No | e.g. `track_changes`, `track_changes_mode`, `language`, `date_format`; Create also `orientation`, `paper_size`, `font_name`, `font_size`, `margin` |
| `editor_settings` | No | `unit` (`in`/`mm`), `language`, `view` (`pageview`/`webview`, new documents only) |
| `permissions` | No | e.g. `document.export`, `document.print`, `document.edit`, `review.changes.resolve`, `review.comment`, `collab.chat`, `document.pausecollaboration`, `document.fill` |
| `document_info` | No | `document_name`, `document_id` |
| `user_info` | No | `user_id`, `display_name` |
| `ui_options` | No | `save_button`, `chat_panel`, `dark_mode`, `file_menu`: `show` or `hide` |

Values are case-sensitive. Custom margin applies to new documents only.

## Document Details

`GET /writer/officeapi/v1/documents/<document_id>?apikey=...` returns `document_id`, `collaborators_count`, `active_sessions_count`, `document_name`, `document_type` (`document`, `merge_template` or `fillable_template`), and created and expiry times.

## Delete Document

`DELETE /writer/officeapi/v1/documents/<document_id>?apikey=...` returns `{"doc_delete": true}`. Take the `document_id` from any earlier API response.
