# Document Preview Skill

Open a document in read-only (preview) mode in the Zoho Writer editor, from an uploaded file or a public URL.

Source: [Preview Document](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-preview-document.html). Java SDK status: [java-mapping.md](java-mapping.md).

## Operation

`POST /writer/officeapi/v1/document/preview` (`multipart/form-data`) on `https://{api.office-integrator_domain}`. Use the host for your account's data center. Do not assume SG or AE hosts.

## Authentication

The request carries `apikey`. Read it from an environment variable or secret store; never write a key value into code, docs, logs or tests.

## Parameters

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `apikey` | String | Yes | API key |
| `document` or `url` | File or String | Yes | Local file or public URL |
| `lang` | String | No | Editor interface language, default `en` |
| `document_info` | JSON | No | `document_name` (String, default `Untitled`) |
| `permissions` | JSON | No | `document.print` (Boolean, default `true`) |

Parameter names and values are case-sensitive.

## Response

Preview URL, document ID, session ID, session delete URL and document delete URL. Use the delete URLs for cleanup; see the lifecycle and session-management skills.

## Errors

See [error codes](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-errors.html).
