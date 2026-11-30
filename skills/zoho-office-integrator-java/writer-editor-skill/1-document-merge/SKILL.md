# Document Merge Skill

Server-side document generation: merge a Writer template with data to produce personalised documents (offer letters, invoices, certificates, contracts).

**Core capability:** template + data → merged document.

Source of truth: the official [Merge API](https://www.zoho.com/officeintegrator/api/v1/merge-api.html) pages, including [Get Fields](https://www.zoho.com/officeintegrator/api/v1/get-list-of-fields-in-the-document.html). This file is language-neutral; Java class names are in [java-mapping.md](java-mapping.md).

## Operations covered

| # | Operation | Method and path | Purpose |
|---|-----------|-----------------|---------|
| 1 | Merge Document | `POST /writer/officeapi/v1/document/merge` | Merge and download the result |
| 2 | Merge and Deliver via Webhook | `POST /writer/officeapi/v1/document/merge/webhook` | Post merged documents to your webhook |
| 3 | Get Fields | `POST /writer/officeapi/v1/fields` | List merge fields in a template |
| 4 | Create Template | `POST /writer/officeapi/v1/templates` | Open a Writer session to build a template |

All requests use `multipart/form-data` on `https://{api.office-integrator_domain}`. Use the host for your account's data center, see [getting started](https://www.zoho.com/officeintegrator/api/v1/getting-started.html). Do not assume SG or AE hosts.

## Authentication

Every request carries the `apikey` parameter. Read it from an environment variable or secret store. Never write a key value into code, docs, logs or tests.

## Shared inputs

**Template (one required)**

| Parameter | Type | Description |
|-----------|------|-------------|
| `file_content` | File | Local template file |
| `file_url` | String | Publicly accessible template URL |

**Merge data (exactly one source required)**

| Parameter | Type | Description |
|-----------|------|-------------|
| `merge_data` | JSON object | Records under a `data` key, e.g. `{"data":[{"name":"Amelia"}]}` |
| `merge_data_json_content` | File | JSON file |
| `merge_data_csv_content` | File | CSV file |
| `merge_data_json_url` | URL | JSON file URL |
| `merge_data_csv_url` | URL | CSV file URL |

## 1. Merge Document

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `apikey` | String | Yes | API key |
| `output_format` | String | Yes | `zdoc`, `pdf` or `docx` |
| template | see above | Yes | `file_content` or `file_url` |
| merge data | see above | Yes | Any one source |
| `password` | String | No | Password-protect the merged document |

**Response:** the merged document as downloadable bytes. Errors are described in [Error Codes](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-errors.html).

```bash
curl --request POST "{BASE_URL}/writer/officeapi/v1/document/merge" \
  --form "apikey=$OFFICE_INTEGRATOR_API_KEY" \
  --form "output_format=pdf" \
  --form "file_url=https://example.com/template.zdoc" \
  --form 'merge_data={"data":[{"name":"Amelia","email":"amelia@example.com"}]}'
```

## 2. Merge and Deliver via Webhook

Same template and merge-data inputs as above, plus:

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `apikey` | String | Yes | API key |
| `output_format` | String | Yes | `pdf` or `docx` (no `zdoc` per the docs table) |
| `merge_to` | String | Yes | `separatedoc` (one document per record) or `singledoc` (all records in one) |
| `webhook` | JSON | Yes | `{"invoke_url": "<url>", "invoke_period": "oncomplete" \| "oneveryrecord"}`; `invoke_period` defaults to `oncomplete` |
| `password` | String | No | Password-protect output |

**Response:** JSON with `merge_report_data_url` (status of the job, fetched with GET and the API key) and `records`, each with the record data, `download_link` (GET with the API key) and `status` (for example `inprogress`).

> The documentation's parameter table lists `pdf / docx`, but its own Node.js sample passes `zdoc`. Treat `zdoc` as unverified for this operation.

## 3. Get Fields

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `apikey` | String | Yes | API key |
| template | see above | Yes | `file_content` or `file_url`; the file must contain merge fields |

**Response:**

```json
{ "merge": [ { "id": "Name", "display_name": "Name", "type": "String" } ] }
```

## 4. Create Template

Opens a Writer editor session for building a reusable template.

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `apikey` | String | Yes | API key |
| merge data | see above | Yes (any one) | Sample data for the template's merge fields |
| `document` / `url` | File / String | No | Starting file from disk or public URL |
| `callback_settings` | JSON | No | `save_format` (default `zdoc`), `save_url` (required inside the object, max 65535 chars), `http_method_type`, `retries`, `timeout`, `save_url_params` (max 10 keys) |
| `document_defaults` | JSON | No | `orientation`, `paper_size`, `font_name`, `font_size`, `track_changes`, `margin`, `date_format` |
| `editor_settings` | JSON | No | `unit`, `language`, `view` |
| `permissions` | JSON | No | For example `document.export`, `document.print`, `document.edit`, `review.comment`, `collab.chat`, `document.fill` |
| `document_info` | JSON | No | `document_name`, `document_id` |
| `user_info` | JSON | No | `user_id`, `display_name` |
| `ui_options` | JSON | No | `save_button`, `chat_panel`, `dark_mode`, `file_menu` (`show` or `hide`) |

The documentation page was only partly read (the later part of the `callback_settings` table was truncated). Check the [official page](https://www.zoho.com/officeintegrator/api/v1/create-template.html) before relying on limits not listed above.

## Choosing an operation

- Need the file back in the same call → Merge Document.
- Need results pushed to your server, or large batches → Merge and Deliver.
- Need to know which fields a template expects before building data → Get Fields.
- Need users to author the template → Create Template.

## Related

- [java-mapping.md](java-mapping.md), Java SDK mapping and verification status
- [SDK-SETUP.md](../../SDK-SETUP.md), shared Java setup and minimal example
