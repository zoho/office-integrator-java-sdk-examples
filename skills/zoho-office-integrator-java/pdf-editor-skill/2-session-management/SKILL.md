# PDF Editor Session Management Skill

Inspect and delete PDF Editor sessions.

Sources: [Document sessions](https://www.zoho.com/officeintegrator/api/v1/zoho-pdfeditor-get-document-sessions.html), [Session details](https://www.zoho.com/officeintegrator/api/v1/zoho-pdfeditor-session-details.html), [Delete session](https://www.zoho.com/officeintegrator/api/v1/zoho-pdfeditor-delete-session.html). Java SDK status: [java-mapping.md](java-mapping.md).

Base host: `https://{api.office-integrator_domain}`, the host for your account's data center. Do not assume SG or AE hosts. Every call takes `apikey` as a query parameter. Read it from an environment variable or secret store; never write a key value into code, docs, logs or tests.

Take `document_id` from the Edit PDF response and `session_id` from the Document sessions response.

| Operation | Request | Response |
|-----------|---------|----------|
| Document sessions | `GET /pdfeditor/officeapi/v1/pdf/<document_id>/sessions` | Document name, created time, and a `sessions` list (`user_info`, `status`, `info` with times and session delete URL) |
| Session details | `GET /pdfeditor/officeapi/v1/sessions/<session_id>` | `user_info`, `status`, `info` |
| Delete session | `DELETE /pdfeditor/officeapi/v1/sessions/<session_id>` | `{"session_deleted": true}` |
