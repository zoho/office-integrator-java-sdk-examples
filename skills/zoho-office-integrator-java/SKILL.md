---
name: zoho-office-integrator-java
description: "Use when checking any Java SDK capability or custom configuration, adding the Zoho Office Integrator Java SDK to Maven or Gradle projects, or generating and troubleshooting Java integrations. Covers Writer, Sheet, Show, PDF Editor, document defaults, editor/UI settings, permissions, inputs/outputs, conversions, merge, callbacks, sessions, authentication, V1Operations, and APIResponse."
metadata:
  version: "1.4.0"
---

## How It Works

1. Determine whether the request is a capability/configuration question, dependency setup, code generation, or adapting an example. Use the SDK-first process for capability questions and before generating SDK calls.
2. Load `references/sdk-workflows.md` for the Maven/Gradle coordinates, product example map, initialization and response patterns, and build/run commands.
3. Check `pom.xml` and the README for the version and APIs in this checkout; do not assume another SDK release or language's API surface.
4. For first-time setup, follow the linked official account/API-key guidance; keep credentials external to source code and explain any API calls that can create remote resources.

## SDK-first capability verification

Use this process for all capability/configuration questions, editor comparisons, and code generation, not a single named option. A capability question alone does not request file changes.

1. Identify the editor (Writer, Sheet, Show, or PDF Editor), operation, option, and requested behavior. Verify each editor independently; do not infer Sheet/Show/PDF support from Writer.
2. Resolve the actual Java SDK version from the project's dependency resolution and local artifact, not just the `pom.xml` declaration or README. Inspect SDK source or attached sources first; if unavailable, inspect the resolved JAR's class signatures with `jar tf` and `javap`. Trace `V1Operations` to the relevant request model, nested defaults/settings, setter, serialization metadata, and response/stream types. Public signatures alone may not establish accepted values or serialization.
3. Check local Java examples for usage after SDK inspection. Missing examples or a failed text search do not prove a feature is unavailable.
4. Consult official operation documentation only for unresolved behavior, accepted values, or SDK/service differences. A setter accepting `String` does not prove any particular value is valid, and a generic map does not prove arbitrary keys are supported. Explain any version mismatch or conflicting evidence; documentation does not replace SDK inspection.
5. Report **confirmed supported** only when SDK exposure and the requested option/value semantics are established; **not exposed by this SDK version** only after inspecting the relevant API/model path (not as a claim about all versions or the service); otherwise report **unverified**, including absent dependencies or incomplete inspection. Include the inspected version, exact symbol and local artifact/source evidence, plus documentation evidence where needed. State whether only static inspection, compilation, or live behavior was verified.
6. Inspect without invoking service operations or executing examples. If the SDK is unavailable, state that limit; do not install or upgrade packages merely to answer a support question without user approval. Ask before installation when needed. Never invent setters or transfer methods from another language.

## Configuration and capability discovery

Use the following checklist to discover relevant options, not as a support matrix. Applicability must be verified for the requested editor, operation, and installed Java SDK version.

- **SDK setup:** authentication, data-center environment, logging, and exposed client configuration.
- **Document defaults:** fonts, size, paper, orientation, margins, language, date format, and review defaults where exposed.
- **Editor and UI:** language/locale, country, units, view mode, menus, save controls, chat, and theme options.
- **Permissions and collaboration:** edit, export, print, comments, review resolution, fill, collaboration controls, and allowed formats.
- **Identity and lifecycle:** document/user identifiers, display names, session creation/retrieval, document details, and deletion.
- **Inputs and outputs:** URL versus upload/stream, passwords, format/name, conversion settings, and inclusion of comments or revisions.
- **Document workflows:** compare, watermark, merge templates/fields/data, delivery/download, and combine operations.
- **Callbacks and webhooks:** save format/URL, method, headers/parameters, retry/timeout, and completion notifications. Request options do not implement a receiving server.

For a focused question, inspect only the relevant paths. For a broad "all capabilities/options" request, enumerate the resolved SDK's operations and all reachable configuration models, nested objects, enums, serialization metadata, and documented map keys; the checklist and examples are not exhaustive. Do not equate commented-out or unattached settings in examples with an active capability.

For each inspected option, record the editor/operation, SDK version, exact symbol or map-key path, type, accepted values/ranges, requiredness/default, dependencies or conflicting settings, status, and evidence. Mark unknown fields explicitly; distinguish omission from explicit `false` or empty values. If an SDK path is absent, limit that finding to the inspected API; mark service semantics unverified when evidence is incomplete. Do not invent a raw-request workaround or silently enable unrelated settings. Report uninspected areas rather than claiming complete coverage.

## Triggers

Use this skill for: "add the Office Integrator Java SDK to Maven", "configure the Office Integrator SDK in Gradle", "find the Java SDK Maven coordinates", "create a Zoho Office Integrator account", "generate an Office Integrator API key", "use the Zoho Office Integrator Java SDK", "create or edit a Writer document", "convert a spreadsheet", "create a Show presentation", "edit a PDF", "manage a document session", "co-edit a document", "merge a document", "configure an Office Integrator callback", `V1Operations`, or `APIResponse`.

## References

| Reference | Load when the query is about… |
|-----------|-------------------------------|
| `references/sdk-workflows.md` | SDK dependency setup, repository examples, operation patterns, build/run commands, or common integration issues |

## Per-operation skills

Each folder has a language-neutral `SKILL.md` (from the official API docs) and a `java-mapping.md` (SDK 1.0.1 classes, compile-checked, not run live). Start with [SDK-SETUP.md](SDK-SETUP.md) for initialization. The full list with keywords and SDK gaps is in `.skill-registry.json`; `node skill-validator.js "<prompt>"` routes a request to the matching skills.

Operations the SDK lacks are generated from the skill as REST calls; see [SDK-GAPS.md](SDK-GAPS.md).

- [Writer skills](writer-editor-skill/README.md): merge, fillable, comparison, watermark, preview, conversion, lifecycle, sessions.
- [Sheet skills](sheet-editor-skill/README.md): merge (no SDK support), lifecycle, preview/download/conversion, sessions.
- [Show skills](show-editor-skill/README.md): lifecycle, preview/conversion, sessions.
- [PDF Editor skills](pdf-editor-skill/README.md): lifecycle, sessions.

The step-by-step flow (account, data center, setup, editor menu with official API pages, code, postMessage, verification) starts in [AGENTS.md](../../AGENTS.md); the menu is [flow/3-choose-editor-and-operation.md](flow/3-choose-editor-and-operation.md). Browser-side commands for Writer, Sheet and Show are in the separate [postMessage skill](../zoho-office-integrator-postmessage/SKILL.md); PDF Editor has none.
