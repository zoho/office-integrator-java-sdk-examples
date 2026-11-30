# Session Management Skill

Inspect and delete editor sessions of a Writer document.

Sources: [Session information](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-session-information.html), [Document sessions](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-get-document-sessions.html), [Delete session](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-delete-user-session.html). Java SDK status: [java-mapping.md](java-mapping.md).

Base host: `https://{api.office-integrator_domain}`, the host for your account's data center. Do not assume SG or AE hosts. Every call takes `apikey` as a query parameter. Read it from an environment variable or secret store; never write a key value into code, docs, logs or tests.

Find `session_id` and `document_id` in earlier Preview, Edit, Co-edit or Comparison responses.

| Operation | Request | Response |
|-----------|---------|----------|
| Session information | `GET /writer/officeapi/v1/sessions/<session_id>` | `status` (`active`, `inactive`, `invalid`), `user_info`, `info` (document ID, created and expiry times, session URL, session delete URL) |
| Document sessions | `GET /writer/officeapi/v1/documents/<document_id>/sessions` | Document ID, name, type, `active_sessions_count`, times, and a `sessions` list shaped like the session information |
| Delete session | `DELETE /writer/officeapi/v1/sessions/<session_id>` | `{"session_delete": true}` |

Status meanings: `active` means the session is opened; `inactive` means the session URL has not been opened yet; `invalid` means no such session exists for that API key.
