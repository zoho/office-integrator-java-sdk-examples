# Fillable Documents Skill

Create fillable templates, edit them, and generate links where recipients fill and submit a form online without editing the document structure.

Source: the official [Fillable API](https://www.zoho.com/officeintegrator/api/v1/fillable-api.html) pages. Java SDK status: [java-mapping.md](java-mapping.md).

## Operations

| # | Operation | Method and path | Purpose |
|---|-----------|-----------------|---------|
| 1 | Create Fillable Template | `POST /writer/officeapi/v1/fillabletemplates` | Open an editor session to author a new fillable template |
| 2 | Edit Fillable Template | `POST /writer/officeapi/v1/fillabletemplates` | Open an existing template for editing |
| 3 | Co-Edit Fillable Template | `POST /writer/officeapi/v1/fillabletemplates` | Open an existing template for real-time collaboration |
| 4 | Create Fillable Link | `POST /writer/officeapi/v1/fillabletemplates/fillablelink` | Generate a form link for filling and submitting |

Requests use `multipart/form-data` on `https://{api.office-integrator_domain}`. Use the host for your account's data center, see [getting started](https://www.zoho.com/officeintegrator/api/v1/getting-started.html). Do not assume SG or AE hosts.

Operations 1 to 3 share one path. The pages differ in intent and in whether an input document is required.

## Authentication

Every request carries `apikey`. Read it from an environment variable or secret store; never write a key value into code, docs, logs or tests.

## 1. Create Fillable Template

Source: [Create Fillable Template](https://www.zoho.com/officeintegrator/api/v1/create-fillable-templates.html).

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `apikey` | String | Yes | API key |
| `callback_settings` | JSON | No | `save_url` (mandatory inside the object, max 65535 chars), `http_method_type` (`post`/`put`, default `post`), `retries` (0 to 3, default 0), `timeout` (1 to 120000 ms, default 120000), `save_url_params` (max 10 keys). Saved as `zfdoc` by default |
| `document_defaults` | JSON | No | `font_name`, `font_size` (9/10/11/13/16/18), `orientation`, `paper_size` (Letter/A4/Legal/Executive), `track_changes` (enabled/disabled), `margin`, `date_format` |
| `editor_settings` | JSON | No | `unit` (in/mm), `language`, `view` (webview/pageview) |
| `permissions` | JSON | No | `document.export`, `document.print`, `document.edit`, `review.comment`, `review.changes.resolve`, `collab.chat`, `document.pausecollaboration`, `document.fill` (all Boolean) |
| `document_info` | JSON | No | `document_name`, `document_id` |
| `user_info` | JSON | No | `user_id`, `display_name` |
| `ui_options` | JSON | No | `save_button`, `chat_panel`, `dark_mode`, `file_menu` (each `show`/`hide`) |

`save_url_params` can rename the pushed-back keys with the variables `$content`, `$format` and `$filename`, and add your own keys. Values are case-sensitive. Custom `margin` and `view` apply to new documents only.

**Response:** `document_url`, `document_id`, `save_url`, `session_id`, `session_delete_url`, `document_delete_url`.

## 2. Edit Fillable Template and 3. Co-Edit Fillable Template

Sources: [Edit](https://www.zoho.com/officeintegrator/api/v1/edit-fillable-template.html), [Co-Edit](https://www.zoho.com/officeintegrator/api/v1/coedit-fillable-template.html).

Same options and response as Create, with these differences:

| Parameter | Difference |
|-----------|------------|
| `document` or `url` | **Mandatory.** Local file or public URL. Import formats: `zfdoc`, `zdoc`, `doc`, `docx`, `rtf`, `odt`, `htm`, `html`, `txt`, `pdf` |
| `callback_settings` | **Mandatory** (with `save_url`) |
| `ui_options` | Only `save_button` and `chat_panel` |

Edit and Co-Edit are documented identically apart from intent: Co-Edit opens the template for real-time collaboration, so `collab.chat` and `document.pausecollaboration` matter there. Co-Edit's notes add that `save_url` must be reachable on port 443 or 80.

## 4. Create Fillable Link

Source: [Create Fillable Link](https://www.zoho.com/officeintegrator/api/v1/create-fillable-link.html).

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `apikey` | String | Yes | API key |
| `document` or `url` | File or String | Yes | Fillable template. Import formats: `zfdoc`, `zdoc`, `docx`, `pdf` |
| `submit_settings` | JSON | Yes | `callback_options` (`url` mandatory, max 65535 chars; `output.format` only `pdf`; an optional filename key inside `output`; `http_method_type` post/put; `retries` 0 to 3; `timeout` 1 to 120000 ms), `redirect_url`, `onsubmit_message` |
| `form_options` | JSON | No | `download`, `print`, `submit` (Boolean, default true) |
| `form_language` | String | No | Form interface language: `en`, `es`, `jp` (default `en`) |
| `prefill_data` | JSON | No | Field label to value, e.g. `{"name":"Amelia"}`. Only fillable fields that have labels can be pre-filled |
| `document_info` | JSON | No | `document_name`, `document_id` |
| `user_info` | JSON | No | `user_id`, `display_name` |

The callback URL must be publicly reachable on port 443 or 80.

**Response:** `fillable_form_url`, of the form `.../fillabletemplates/<id>/fill`.

**Submission callback:** when the form is submitted, your `callback_options.url` receives `data` (the filled values), `document_info`, `user_info` and `output_bytes` (the submitted form as PDF).

## Typical flow

1. Create (or Edit) a fillable template and author the fields in the editor.
2. Create a Fillable Link with a `submit_settings` callback that receives the submissions.
3. Share the link; submissions arrive at your `callback_options.url` as PDF.
