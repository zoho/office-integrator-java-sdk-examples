# Presentation Lifecycle Skill

Create, edit, co-edit and delete presentations in the Show editor.

Sources: [Create](https://www.zoho.com/officeintegrator/api/v1/zoho-show-create-presentation.html), [Edit](https://www.zoho.com/officeintegrator/api/v1/zoho-show-edit-presentation-v1.html), [Co-edit](https://www.zoho.com/officeintegrator/api/v1/zoho-show-co-edit-presentation-v1.html), [Delete](https://www.zoho.com/officeintegrator/api/v1/zoho-show-delete-presentation.html). Java SDK status: [java-mapping.md](java-mapping.md).

Base host: `https://{api.office-integrator_domain}`, the host for your account's data center. Do not assume SG or AE hosts. Read `apikey` from an environment variable or secret store; never write a key value into code, docs, logs or tests.

## Create, Edit, Co-edit

All three use `POST /show/officeapi/v1/presentation` (`multipart/form-data`). Create takes no input file; Edit and Co-edit require `document` or `url`.

| Parameter | Required | Description |
|-----------|----------|-------------|
| `apikey` | Yes | API key |
| `callback_settings` | Yes | `save_format` (`zslides`, `pptx`, `pps`, `ppsx`, `odp`, `sxi` and more; default `zslides`), `save_url` (required, max 65535 chars), optional `http_method_type`, `retries`, `timeout`, `save_url_params`, `save_url_headers` |
| `editor_settings` | No | `language` (default `en`) |
| `permissions` | No | `document.export` (true), `document.print` (true), `document.edit` (false) |
| `document_info` | No | `document_id` (letters, numbers, hyphen, underscore, dot), `document_name` (default `Untitled`) |
| `user_info` | No | `user_id`, `display_name` |

Values are case-sensitive.

## Delete Presentation

`DELETE /show/officeapi/v1/presentation/<document_id>?apikey=...`. Take `document_id` from an earlier response.
