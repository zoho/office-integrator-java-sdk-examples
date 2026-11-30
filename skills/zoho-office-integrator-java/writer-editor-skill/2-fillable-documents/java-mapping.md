# Java SDK Mapping: Fillable Documents

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1` (the version in `pom.xml`), using `javap` on the resolved jar. The repository has no fillable example, so nothing here was exercised by an example or against the live service.

| Operation | `V1Operations` method | Parameters type | Success type | Status |
|-----------|-----------------------|-----------------|--------------|--------|
| Create Fillable Template | `createFillableTemplateDocument` | `CreateDocumentParameters` | `CreateDocumentResponse` (fields match the documented response; cast not run live) | method confirmed in jar |
| Edit Fillable Template | none dedicated | likely `CreateDocumentParameters` with `setDocument`/`setUrl` | unverified | **unverified**: no dedicated method |
| Co-Edit Fillable Template | none dedicated | as above | unverified | **unverified**: no dedicated method |
| Create Fillable Link | `createFillableLink` | `FillableLinkParameters` | `FillableLinkResponse` (`getFillableFormUrl()`) | confirmed in jar |

Edit and Co-Edit share the REST path with Create (the docs confirm one path and an identical response), and `CreateDocumentParameters` accepts a document or URL, so `createFillableTemplateDocument` is the likely route. That is an inference. Say it is inferred. If the user wants a guaranteed path, generate Edit and Co-Edit as REST calls from [SKILL.md](SKILL.md) per [SDK-GAPS.md](../../SDK-GAPS.md), labelled as not SDK-backed and unvalidated.

All calls return `APIResponse<WriterResponseHandler>`. For a 2xx status cast `response.getObject()` to the success type; otherwise cast it to `InvalidConfigurationException`.

## Setters (from the jar)

**`CreateDocumentParameters`**
`setUrl`, `setDocument(StreamWrapper)`, `setCallbackSettings(CallbackSettings)`, `setDocumentDefaults(DocumentDefaults)`, `setEditorSettings(EditorSettings)`, `setPermissions(Map<String,Object>)`, `setDocumentInfo(DocumentInfo)`, `setUserInfo(UserInfo)`, `setUiOptions(UiOptions)`.

**`CreateDocumentResponse` getters**
`getDocumentUrl`, `getDocumentId`, `getSaveUrl`, `getSessionId`, `getSessionDeleteUrl`, `getDocumentDeleteUrl`.

**`FillableLinkParameters`**
`setDocument(StreamWrapper)`, `setUrl`, `setDocumentInfo(DocumentInfo)`, `setUserInfo(UserInfo)`, `setPrefillData(Map<String,Object>)`, `setFormLanguage(String)`, `setSubmitSettings(FillableSubmissionSettings)`, `setFormOptions(FillableFormOptions)`.

**`FillableSubmissionSettings`**
`setCallbackOptions(FillableCallbackSettings)`, `setRedirectUrl`, `setOnsubmitMessage`.

**`FillableCallbackSettings`**
`setUrl`, `setOutput(FillableLinkOutputSettings)`, `setHttpMethodType`, `setRetries(Integer)`, `setTimeout(Integer)`.

**`FillableFormOptions`**
`setDownload`, `setPrint`, `setSubmit` (`Boolean`).

`FillableLinkOutputSettings` has `setFormat`. Other nested types were not inspected.

The `WriterResponseHandler` implementations are `CreateDocumentResponse`, `FillableLinkResponse`, `FileBodyWrapper`, `PreviewResponse` and others; `CreateDocumentResponse` is the only one that fits: its getters match the documented template response (`document_url`, `document_id`, `save_url`, `session_id`, `session_delete_url`, `document_delete_url`). No example or live call confirms the cast.

## Initialisation

Initialise once at start-up with `Logger`, `Auth` (parameter `apikey`, `Authentication.TokenFlow`), `DataCenter.Production(<endpoint>)` and `Initializer.Builder`. See the initialisation snippet in [../../SDK-SETUP.md](../../SDK-SETUP.md).
