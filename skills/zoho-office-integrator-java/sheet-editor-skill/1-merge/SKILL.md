# Sheet Merge Skill

Generate spreadsheets from a Zoho Sheet merge template and data: list a template's merge fields, create a template, and merge data into it.

Source: official Zoho Sheet pages, [Create Template](https://www.zoho.com/officeintegrator/api/v1/zoho-sheet-create-template.html), [Get Fields](https://www.zoho.com/officeintegrator/api/v1/zoho-sheet-get-fields.html), [Merge Spreadsheet](https://www.zoho.com/officeintegrator/api/v1/zoho-sheet-merge-template.html). Java SDK status: [java-mapping.md](java-mapping.md).

These operations are published under Sheet but not as a separate category in the docs, so they are grouped here. Do not assume the Writer merge features (webhook delivery, password protection) exist for Sheet; none are documented on these pages.

## Operations

| # | Operation | Method and path | Purpose |
|---|-----------|-----------------|---------|
| 1 | Get Fields | `POST /sheet/officeapi/v1/spreadsheet/mergefields` | List merge fields in a template |
| 2 | Create Template | `POST /sheet/officeapi/v1/spreadsheet/createmergetemplate` | Open a Sheet editor session to build a merge template |
| 3 | Merge Spreadsheet | `POST /sheet/officeapi/v1/spreadsheet/merge` | Merge data into a template and download the result |

Requests use `multipart/form-data` on `https://{api.officeintegrator_domain}`. Use the host for your account's data center, see [getting started](https://www.zoho.com/officeintegrator/api/v1/getting-started.html). Do not assume SG or AE hosts.

## Authentication

Every request carries `apikey`. Read it from an environment variable or secret store; never write a key value into code, docs, logs or tests. Get Fields shows `apikey` as a query parameter in its sample; the other two show it as a form field.

## 1. Get Fields

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `apikey` | String | Yes | API key |
| `file_content` or `file_url` | File or String | Yes | Local template file or public URL |

**Response**

```json
{ "fields": [ { "field_name": "name" }, { "field_name": "course" } ] }
```

Note the response key is `fields` with `field_name`, unlike Writer's `merge` list with `id`, `display_name` and `type`.

## 2. Create Template

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `apikey` | String | Yes | API key |
| `merge_data` | JSON | Yes (any one source) | Field definitions under a `fields` key: `{"fields":[{"field_name":"Name"}]}` |
| `merge_data_json_content` / `merge_data_csv_content` | File | Yes (any one source) | Field definitions as a file |
| `merge_data_json_url` / `merge_data_csv_url` | URL | Yes (any one source) | Field definitions by URL |
| `file_content` or `file_url` | File or String | No | Starting spreadsheet |
| `callback_settings` | JSON | Yes per the page | `save_format` (for example `zsheet`), `save_url`, optional `save_url_params` |
| `editor_settings` | JSON | No | `language`, `country` |
| `permissions` | JSON | No | `document.export`, `document.print`, `document.edit` |
| `document_info` | JSON | No | `document_name`, `document_id` |
| `user_info` | JSON | No | `display_name` |
| `ui_options` | JSON | No | `save_button` (`show` or `hide`) |

The page notes this API is almost the same as the Sheet editor API except for the file parameter name, and that it does not support password-protected files. Its parameter table marks `callback_settings` under "Mandatory Parameters" and `file_content`/`file_url` under "Optional Parameters".

**Response:** JSON with `document_url` (open it to edit the template, note `type=mergetemplate`), `gridview_url`, `session_id`, `session_delete_url`, `document_id`, `document_delete_url`, `save_url` and `download_url`.

## 3. Merge Spreadsheet

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `apikey` | String | Yes | API key |
| `output_format` | String | Yes | `zsheet`, `pdf` or `xlsx` |
| `file_content` or `file_url` | File or String | Yes | The merge template |
| merge data | see below | Yes (any one source) | Data for the template |

Merge data sources: `merge_data` (`{"data":[{...}]}`), `merge_data_json_content`, `merge_data_csv_content`, `merge_data_json_url`, `merge_data_csv_url`.

**Response:** the merged file (xlsx or pdf) as downloadable bytes.

```bash
curl --location "{BASE_URL}/sheet/officeapi/v1/spreadsheet/merge" \
  --form "apikey=$OFFICE_INTEGRATOR_API_KEY" \
  --form "output_format=pdf" \
  --form 'merge_data={"data":[{"Name":"John","City":"Chennai","Course":"History"}]}' \
  --form "file_content=@template.zsheet"
```

## Typical flow

1. Create Template, then build the template in the editor using the returned `document_url`.
2. Get Fields, to confirm the field names the template expects.
3. Merge Spreadsheet with data whose keys match those field names.
