# Spreadsheet Session Management Skill

Sources: [Session information](https://www.zoho.com/officeintegrator/api/v1/zoho-sheet-session-information.html), [Delete session](https://www.zoho.com/officeintegrator/api/v1/zoho-sheet-delete-user-session.html). Java SDK status: [java-mapping.md](java-mapping.md).

Base host: `https://{api.office-integrator_domain}`, the host for your account's data center. Do not assume SG or AE hosts. Every call takes `apikey` as a query parameter. Read it from an environment variable or secret store; never write a key value into code, docs, logs or tests.

Take `session_id` from a Create, Edit, Co-edit or Preview response.

| Operation | Request |
|-----------|---------|
| Session information | `GET /sheet/officeapi/v1/sessions/<session_id>` |
| Delete session | `DELETE /sheet/officeapi/v1/session/<session_id>` |

The documentation spells the paths differently: `sessions` (plural) for information and `session` (singular) for delete. These are quoted as published; do not "correct" them without checking against the live service.

There is no document-level session list for Sheet.
