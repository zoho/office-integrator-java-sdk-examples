---
name: zoho-office-integrator-postmessage
description: "Use when setting up or troubleshooting browser-side communication with embedded Zoho Office Integrator editors: postMessage domain registration, XDC JavaScript wrapper setup, iframe origins, editor readiness, supported commands/events, save/export responses, and safe functionality checks. Independent of Java, PHP, Python, Node.js, or C# backend SDKs."
metadata:
  version: "1.1.0"
---

# Office Integrator client-side editor communication

## Scope and routing

Guide developers in connecting their host web page to an embedded editor using Zoho's XDC (Cross Domain Communicator) wrapper over browser messaging. Handle both capability questions and requested frontend implementation. A question alone does not authorize file changes, account configuration, dependency installation, or live commands.

This skill complements, rather than replaces, language-specific server-side SDK skills. The backend creates an editor session; the browser embeds its returned URL and communicates with the editor. Browser messaging commands are not Java/PHP/Python/Node.js/C# SDK methods. This skill does not create sessions, host save callbacks, register domains automatically, or grant editor permissions.

Verified documentation scope: Writer, Sheet, and Show. PDF Editor messaging remains **unverified**; do not reuse another editor's commands or readiness events for it.

## 1. Discover the host application

Identify the requested editor/action, frontend framework, host-page origin, account/data center, iframe element, how the editor URL is obtained, and any existing XDC integration. Ask only for missing implementation decisions. Read existing frontend guidance and dependency/script configuration before changing files.

Inspect any existing local XDC asset, usage, declarations, and version evidence first. Server-side SDK inspection cannot establish browser-command support. Resolve remaining protocol semantics from the editor-specific official references below. Do not equate an exposed `XDC.postMessage` function with support for every message name.

For each requested capability record the editor, exact command/event, payload and response contract, prerequisites/permissions, evidence, and whether it is documented, locally inspected, or live-validated. Missing local examples do not establish lack of support. Unsupported or unclear paths remain unverified until resolved.

## 2. Register allowed host domains

Before trying editor commands:

1. Have an authorized administrator sign in to the **Office Integrator dashboard for the account used to create the editor session**.
2. Locate its **Security Controls / postMessage domain configuration** and follow the current [official domain-registration instructions](https://help.zoho.com/portal/en/kb/office-integrator/common/common-customization/articles/how-to-add-postmessage-domains). Verify current labels and account availability rather than inventing a fixed menu path.
3. Register the trusted application's host-page domain/origin in the format required by that screen. Use the actual deployment scheme/host/port; distinguish development, staging, production, and subdomains. The host-page allowlist is not the editor's target origin or the save-callback URL.
4. Prefer exact trusted entries. Do not recommend a catch-all pattern. Regex domain configuration is documented separately; use it only when requested, tightly scoped, and verified against intended and unintended origins.
5. Ask the administrator to confirm the saved configuration. Do not claim registration succeeded without evidence. If the setting is unavailable, check account permissions and feature/plan availability with the administrator or Zoho support rather than bypassing it.

Browser CORS headers, iframe permissions, and a backend callback URL do not substitute for this registration. Do not request API keys or dashboard credentials in chat.

## 3. Load the documented JavaScript wrapper

Writer and Sheet setup documentation currently references this browser script:

```html
<script src="https://js.zohocdn.com/officeplatform/v1/js/common/xdc-1.0.min.js"></script>
```

This is the documented XDC browser wrapper, not the Node.js server-side SDK and not a verified npm package. Do not invent an npm installation command. Show's setup page currently illustrates `https://writer.zoho.com/writer/js/common/xdc-1.0.min.js`; verify the correct asset for that editor before substituting URLs or claiming both assets are interchangeable.

Load the selected script once and wait for successful completion before using `XDC`. Surface script-load/CSP/network errors explicitly. Follow the application's existing script-loader and lifecycle conventions. If using subresource integrity, verify the hash matches the exact asset; do not copy a stale hash or disable CSP to make loading work.

## 4. Configure the iframe target and readiness

Use the documented wrapper calls:

```javascript
XDC.setTarget({
  origin: trustedEditorOrigin,
  window: editorIframe.contentWindow
});
```

The variables above are application-supplied, validated references, not globals supplied by XDC. Ensure the iframe exists, `contentWindow` is available, and the origin is a trusted exact editor origin before configuring the target. An origin is scheme + host + optional port, not a document path or the host application's domain.

Do not hard-code a universal Zoho origin. Writer documentation illustrates `https://api.office-integrator.com`, Sheet illustrates `https://sheet.zoho.com`, and Show illustrates `https://show.zoho.com`. Account data centers, approved custom domains, and redirects require verification against the actual editor deployment; do not construct regional hosts by assumption. Never use `"*"` or an untrusted query parameter as the target origin.

Register the documented editor readiness listener early enough not to miss the event, before starting iframe navigation where the application lifecycle allows. Configure the target before sending commands. Do not treat the iframe's DOM `load` event or an arbitrary delay as proof that the editor is ready.

| Editor | Loading event | Ready event |
|--------|---------------|-------------|
| Writer | `DocumentLoadInProgress` | `DocumentLoadComplete` |
| Sheet | `SpreadsheetLoadInProgress` | `SpreadsheetLoadComplete` |
| Show | `ShowPresentationLoading` | `ShowPresentationLoaded` |
| PDF Editor | Unverified | Unverified |

Use `XDC.receiveMessage(eventName, handler)` for documented notifications. Disable action controls until readiness is established; surface a bounded readiness timeout as unconfirmed startup, not success. Account for navigation, reload, unmount, and duplicate listeners using the wrapper's verified lifecycle capabilities; do not invent an unsubscribe API. Do not assume one XDC target supports simultaneous independent editor frames without checking.

## 5. Select editor-specific commands and completion handling

When the user wants a command or event object, ask which editor (Writer, Sheet or Show) and the use case, then follow [common-patterns.md](common-patterns.md) and use the matching reference: [Writer](writer-commands.md), [Sheet](sheet-commands.md) or [Show](show-commands.md). They hold every documented command's `data` fields, completion style and receive events. PDF Editor has no documented postMessage API; do not generate code for it.

The table below is a summary only:

| Editor | Example commands | Completion and notification notes |
|--------|------------------|-----------------------------------|
| Writer | `DocumentStats`, `InsertContent`, `FindAndReplace`, `ReviewChanges`, `GetAllChanges`, `SaveDocument`, `ExportDocument` | Validate each command's payload/result. Save completion uses `SaveDocumentResponse`; modification notification is `DocumentModified`. |
| Sheet | `CellContent`, `SaveSpreadsheet`, `ExportSpreadsheet` | Documentation names `CellContentResponse`, `SaveSpreadsheetResponse`, and `ExportSpreadsheetResponse` for completion; modification notification is `SpreadsheetModified`. Verify the exact event contract for the chosen command. |
| Show | `FindAndReplace`, `SaveShowPresentation`, `ExportShowPresentation` | The current API list illustrates `oncomplete` and `onexception`; do not substitute Writer/Sheet save events. |
| PDF Editor | None documented | No official browser postMessage API; excluded. |

Send commands with `XDC.postMessage({ message, data, oncomplete, onexception })` only as specified by that command. Some operations complete through a named receive event rather than `oncomplete`; register that handler before sending. Do not blindly require a payload or callback shape copied from a different operation. Validate documented result/error fields; callback execution alone is not proof of success.

For content operations, verify all argument semantics, including coordinates, types, field/range identifiers, and sanitization requirements; do not guess indexing or forward arbitrary untrusted HTML. Document requested configuration defaults, limits, and interactions when established by evidence.

Use finite operation deadlines, sanitized visible errors, and explicit pending/completed/failed state. A timeout is indeterminate: do not automatically retry saves, inserts, or replacements that might already have succeeded. Do not infer request IDs or concurrency guarantees absent a verified protocol contract.

## 6. Keep messaging secure

- Keep service API keys on the backend; do not place them in host-page scripts or message payloads. Treat editor session URLs and document content as sensitive; do not dump them into logs or diagnostic screenshots.
- Do not read or modify the cross-origin editor DOM. Use only supported messaging APIs.
- With any additional raw `message` listener, verify both `event.origin` and `event.source` against the approved editor and iframe and validate the payload schema. Do not invent raw messages to bypass the XDC protocol.
- Keep CSP script/frame origins and iframe restrictions narrowly aligned with verified requirements. Do not remove protections globally to resolve a setup error.
- Messaging does not override session permissions. Save/export/content changes may mutate documents, trigger backend callbacks, or download sensitive content; review their effects before execution.

## 7. Verify functionality without claiming more than was checked

For a setup/generation request:

1. Perform local syntax/build checks using existing frontend tooling. Do not install new browser libraries or run server-side example batch runners merely to verify frontend wiring.
2. Check script loading, target selection, event names, readiness gating, error handling, and timeout behavior. A mock proves only host wiring, not domain registration or service compatibility.
3. With explicit approval for a live editor session, verify wrapper loading and the editor-specific ready notification. Use a disposable document and the registered host origin.
4. If needed, use the [official Writer demo](https://writer.zoho.com/writer/jsp/embededitordemo.jsp) to explore its documented commands with non-sensitive sample data only. It is not proof that the consumer application's allowlist, origin, or permissions are correct.
5. Prefer a documented non-mutating check where available, such as Writer `DocumentStats`, when approved. Do not invent a ping command for Sheet/Show; loading readiness alone verifies readiness, not every command.
6. Only with approval for their effects, exercise the requested save/export/content operation, confirm the editor-specific result, and verify any expected callback or download separately. An XDC callback alone does not prove durable storage at the receiving application.
7. Report pass/fail/unconfirmed per layer: documentation, local wiring, dashboard registration, ready event, requested command, and persistence/download. Do not label the full integration verified after syntax checks alone.

For unanswered capabilities or blocked verification, propose a work item with editor/action, wrapper/asset evidence, inspected sources, blocker, next action, and completion criterion. Record it in the consumer's tracker only when requested. Do not invent an implementation or mark the service unsupported.

## Official references

Documentation reviewed on 2026-11-24; recheck current contracts when implementing.

- [Domain registration](https://help.zoho.com/portal/en/kb/office-integrator/common/common-customization/articles/how-to-add-postmessage-domains): linked by all three editor setup guides. Its article body was not readable in this session; dashboard click-by-click labels and account entitlement remain unverified.
- [Regex domain configuration](https://help.zoho.com/portal/en/kb/office-integrator/admin-dashboard/articles/wildcard-regex-pattern-support-for-post-message-domain-configuration): additional configuration, not a recommendation to use broad patterns.
- [Writer setup](https://www.zoho.com/officeintegrator/api/v1/postmessage-api.html) and [commands/events](https://www.zoho.com/officeintegrator/api/v1/postmessage-api-list.html).
- [Sheet setup](https://www.zoho.com/officeintegrator/api/v1/sheet-postmessage-api.html) and [commands/events](https://www.zoho.com/officeintegrator/api/v1/sheet-postmessage-api-list.html).
- [Show setup](https://www.zoho.com/officeintegrator/api/v1/show-postmessage-api.html) and [commands/events](https://www.zoho.com/officeintegrator/api/v1/show-postmessage-api-list.html).

## Packaging

Keep this skill separate from backend language skills. It is self-contained and can accompany any of the five SDK integrations. Linking it in workspace guidance does not guarantee assistant discovery; register/install it using the target assistant's supported skill mechanism. This workspace root is not a Git repository, so this shared skill is not automatically included when publishing a child repository alone.
