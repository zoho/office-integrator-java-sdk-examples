# Java SDK Mapping: Document Merge

Maps each operation in [SKILL.md](SKILL.md) to the Java SDK types.

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1` (the version in `pom.xml`), using `javap` on the resolved jar. Examples are in `src/main/java/com/zoho/officeintegrator/v1/examples/writer/`. Signatures confirmed here do not prove the live service accepts every value.

| Operation | `V1Operations` method | Parameters type | Success type | Example in repo | Status |
|-----------|-----------------------|-----------------|--------------|-----------------|--------|
| Merge Document | `mergeAndDownloadDocument` | `MergeAndDownloadDocumentParameters` | `FileBodyWrapper` | `MergeAndDownload` | confirmed in jar and example |
| Merge and Deliver | `mergeAndDeliverViaWebhook` | `MergeAndDeliverViaWebhookParameters` | `MergeAndDeliverViaWebhookSuccessResponse` | `MergeAndDeliver` | confirmed in jar and example |
| Get Fields | `getMergeFields` | `GetMergeFieldsParameters` | `MergeFieldsResponse` | `GetMergeFields` | confirmed in jar and example |
| Create Template | `createMailMergeTemplate` | `MailMergeTemplateParameters` | not inspected | none | confirmed in jar, no example |

All calls return `APIResponse<WriterResponseHandler>`. For a 2xx status cast `response.getObject()` to the success type; otherwise cast it to `InvalidConfigurationException` (`getMessage()`, `getCode()`, `getKeyName()`, `getParameterName()`).

## Setters (from the jar)

**Merge Document and Merge and Deliver**
`setFileContent(StreamWrapper)`, `setFileUrl(String)`, `setOutputFormat(String)`, `setMergeData(Map<String,Object>)`, `setMergeDataJsonContent(StreamWrapper)`, `setMergeDataCsvContent(StreamWrapper)`, `setMergeDataJsonUrl(String)`, `setMergeDataCsvUrl(String)`, `setPassword(String)`.
Webhook only: `setMergeTo(String)`, `setWebhook(MailMergeWebhookSettings)` with `setInvokeUrl`, `setInvokePeriod`.

**Get Fields**
`setFileContent(StreamWrapper)`, `setFileUrl(String)`.

**Create Template** (`MailMergeTemplateParameters`)
`setUrl(String)`, `setDocument(StreamWrapper)`, `setMergeDataJsonContent`, `setMergeDataCsvContent`, `setMergeDataJsonUrl`, `setMergeDataCsvUrl`, `setCallbackSettings(CallbackSettings)`, `setDocumentDefaults(DocumentDefaults)`, `setEditorSettings(EditorSettings)`, `setPermissions(Map<String,Object>)`, `setDocumentInfo(DocumentInfo)`, `setUserInfo(UserInfo)`, `setUiOptions(UiOptions)`.
There is no inline `setMergeData` on this class, although the REST page lists `merge_data` as a source for the Sheet variant; use a JSON or CSV file or URL here.

`StreamWrapper` is `com.zoho.officeintegrator.util.StreamWrapper`.

## Notes

- The existing `CreateMergeTemplate` example calls `createDocument` with empty parameters. That is not the template operation; use `createMailMergeTemplate`.
- The SDK also has `createFillableTemplateDocument(CreateDocumentParameters)`, relevant to the fillable-documents skill.
- The success type of `createMailMergeTemplate` (likely `CreateDocumentResponse`, with `getDocumentUrl()`, `getSessionId()`, `getDocumentId()`) was not verified. Check before casting.

## Merge to PDF, then email

Office Integrator has no email operation. Merge to PDF with `mergeAndDownloadDocument` (`setOutputFormat("pdf")`), save the returned file, then hand it to your own mail code. Initialise the SDK as in [SDK-SETUP.md](../../SDK-SETUP.md); its quick start already shows the merge and save. Compile-checked in [MergeAndEmailCheck.java](../../compile-check/MergeAndEmailCheck.java); not run live. The mail sender is a placeholder interface, not an SDK type.

```java
FileBodyWrapper body = (FileBodyWrapper) response.getObject();
File pdf = new File(System.getProperty("java.io.tmpdir"), body.getFile().getName());
try (InputStream in = body.getFile().getStream(); OutputStream out = new FileOutputStream(pdf)) {
    IOUtils.copy(in, out);
}
mailer.send(recipient, "Your document", pdf); // your application's mail code
```

For many records, use Merge and Deliver via Webhook and send each email from the webhook handler. Merged files can contain personal data; do not log their content, and delete temporary files after sending.

## Initialisation

Initialise once at start-up with `Logger`, `Auth` (parameter `apikey`, `Authentication.TokenFlow`), `DataCenter.Production(<endpoint>)` and `Initializer.Builder`. See [SDK-SETUP.md](../../SDK-SETUP.md).
