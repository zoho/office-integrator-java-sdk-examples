# Watermarking Skill

Apply a semi-transparent text watermark to a document to mark it as sensitive, draft or confidential.

Source: the official [Watermark API](https://www.zoho.com/officeintegrator/api/v1/watermark-api.html) and [Watermark with Text](https://www.zoho.com/officeintegrator/api/v1/watermark-with-text.html). Java SDK status: [java-mapping.md](java-mapping.md).

The official table of contents lists only text watermarks. Do not describe image watermarks as supported.

## Operation

`POST /writer/officeapi/v1/document/watermark` on `https://{api.office-integrator_domain}`. Use the host for your account's data center, see [getting started](https://www.zoho.com/officeintegrator/api/v1/getting-started.html). Do not assume SG or AE hosts.

## Authentication

The request carries `apikey`. Read it from an environment variable or secret store; never write a key value into code, docs, logs or tests.

## Parameters

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `apikey` | String | Yes | API key |
| `document` or `url` | File or String | Yes | Local file or public URL |
| `watermark_settings` | JSON | Yes | Watermark details, below |

**`watermark_settings`**

| Key | Type | Required | Values | Default |
|-----|------|----------|--------|---------|
| `text` | String | Yes | for example `DRAFT`, `CONFIDENTIAL` | none |
| `type` | String | Yes | `text` | `text` |
| `orientation` | String | No | `diagonal`, `horizontal`, `vertical` | `diagonal` |
| `font_name` | String | No | any font | `Arial` |
| `font_size` | Integer | No | 8 to 144 points | 36 |
| `font_color` | String | No | hex (`#04AB8F`) or RGB | `#000000` |
| `opacity` | Double | No | 0.0 to 100.0 | 0.0 |

```bash
curl --request POST "{BASE_URL}/writer/officeapi/v1/document/watermark" \
  --form "apikey=$OFFICE_INTEGRATOR_API_KEY" \
  --form "document=@file.docx" \
  --form 'watermark_settings={"text":"DRAFT","type":"text"}'
```

## Response

The watermarked document as downloadable bytes (the SDK example saves the returned file). The response section of the page was not read in full.

Errors: see [Error Codes](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-errors.html).

## Notes

- The documented default opacity is 0.0, which would make the text invisible. Set `opacity` explicitly. How the service treats the default was not tested.
