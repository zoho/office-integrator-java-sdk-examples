# SDK Gaps: Generating Operations the SDK Lacks

Some documented operations have no method in SDK 1.0.1 (see the `sdkGaps` entries in `.skill-registry.json` and the notes in each `java-mapping.md`). The skill's `SKILL.md` still matches the official API documentation, so code can be generated from it directly. Do not wait for an SDK release.

## Rules for generated code

1. **Say it is not SDK-backed.** State "not exposed by SDK 1.0.1" (name the version and what was inspected), then generate REST code from the operation's `SKILL.md`. Put the same note in a comment at the top of the generated class.
2. **Use the documented request exactly:** method, path, `multipart/form-data` fields and JSON field names come from `SKILL.md`, not from guesses or another language's SDK.
3. **Credentials and host:** read `apikey` from `OFFICE_INTEGRATOR_API_KEY` and the host from `OFFICE_INTEGRATOR_BASE_URL`; throw `IllegalStateException("Missing required environment variable: <NAME>")` when missing. Never inline a key. Use the host for the account's data center; SG and AE are unverified.
4. **Prefer the SDK where it covers the call.** Use REST only for the missing operation; keep other calls on `V1Operations`.
5. **Handle responses:** check the HTTP status, parse the documented JSON response, and surface the documented error codes. Do not assume fields that the page does not list.
6. **Mark as unvalidated.** Nothing generated this way has been run against the live service. Tell the user which parts are unverified.
7. **Re-check after an SDK upgrade.** If the SDK later adds the operation, move the call to `V1Operations` and update the mapping.

## Java 11 sketch

Plain `java.net.http.HttpClient` needs no extra dependency. Multipart bodies must be built by hand or with a library already in the project; JSON parts are sent as form fields whose value is the JSON string.

```java
String apiKey = requireEnv("OFFICE_INTEGRATOR_API_KEY");
String baseUrl = requireEnv("OFFICE_INTEGRATOR_BASE_URL");
// Build a multipart/form-data body: field "apikey" plus the fields listed in the skill's SKILL.md.
// Send with HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString()).
```

`requireEnv` throws `IllegalStateException("Missing required environment variable: <NAME>")`. A compiled GET example (PDF Editor document sessions) is in [compile-check/PdfSessionsListRest.java](compile-check/PdfSessionsListRest.java). It compiles with `javac --release 11` and fails fast on a missing environment variable; it has not been run against the live service. Compile and test any generated class before use.

## Operations that need this today

| Skill | Operation | Reason |
|-------|-----------|--------|
| Sheet 1-merge | Get Fields, Create Template, Merge Spreadsheet | No Sheet merge methods |
| Sheet 2-spreadsheet-lifecycle | Edit with JSON | `savetype` has no setter on `SheetCallbackSettings` |
| PDF Editor 2-session-management | Document sessions list | No PDF sessions-list method |
| Writer 2-fillable-documents | Edit and Co-Edit Fillable Template | No dedicated method (SDK route inferred) |
| Writer 5-document-preview | `lang` parameter | No setter on `PreviewParameters` |
