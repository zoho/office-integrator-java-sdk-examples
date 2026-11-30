# Repository guidance

## Start here: guided flow

When a user wants to build something with Office Integrator, follow these steps in order. Ask one question at a time and wait for each answer. The files are under `skills/zoho-office-integrator-java/flow/`.

1. [Account and data center](skills/zoho-office-integrator-java/flow/1-account-datacenter.md): goal, account and API key, data center.
2. [Credentials and setup](skills/zoho-office-integrator-java/flow/2-credentials-setup.md): environment variables, SDK dependency, initialization.
3. [Choose editor and operation](skills/zoho-office-integrator-java/flow/3-choose-editor-and-operation.md): Writer, Sheet, Show or PDF Editor menu with official API pages, then clarify inputs and confirm the plan.
4. [Generate code](skills/zoho-office-integrator-java/flow/4-generate-code.md): SDK-first, REST fallback only per `SDK-GAPS.md`.
5. [postMessage](skills/zoho-office-integrator-java/flow/5-postmessage.md): optional browser control of embedded Writer, Sheet or Show. PDF Editor has none.
6. [Verify and limits](skills/zoho-office-integrator-java/flow/6-verify-and-limits.md): state what is documented, compiled and unverified.

The sections below are the repository rules that apply throughout.

## Project overview

This repository contains Java examples for the Zoho Office Integrator SDK. The examples are under `src/main/java/com/zoho/officeintegrator/v1/examples/`, organized by product:

- `writer/` — document creation, editing, conversion, merge, and related operations
- `sheet/` — spreadsheet creation, editing, conversion, and related operations
- `show/` — presentation creation, editing, conversion, and related operations
- `pdfeditor/` — PDF editing and document-session operations
- The package root includes general examples such as plan details

Sample input files are under `src/main/resources/`.

## Implementation guidance

- Keep examples consistent with their product package and neighboring examples.
- Check `pom.xml` for the SDK version and available dependencies before using SDK classes or methods. Keep setup instructions in `README.md` aligned with the actual Maven configuration.
- Initialize the SDK before making API calls. Follow the existing `Initializer`, `Auth`, and `Environment` patterns for structure only; never copy inline credential values from existing examples, and read credentials as described in "Credential handling".
- Handle both successful and unsuccessful API responses. Follow the response-handler types used by the operation and report API error details without logging credentials or other sensitive values.
- Reuse existing sample resources where appropriate. Do not commit generated output files, downloaded dependencies, or local configuration.
- Keep changes focused; do not make unrelated SDK upgrades or broad example rewrites.
- Missing examples do not establish missing SDK support. Verify the installed operation signature and request/response types before implementing an absent workflow; do not copy methods from another language.
- If the installed SDK does not expose the requested operation, say "not exposed by this SDK version", cite the inspected version and the class or package searched, and mention the closest supported operation if one exists. If an official API page documents the operation and the repository has a skill for it, you may then generate REST code from that skill by following `skills/zoho-office-integrator-java/SDK-GAPS.md`; label it as not SDK-backed and unvalidated. Without a documented API page or skill, do not generate code for it.

## Capability verification

Apply the verification steps in this section to every SDK operation and custom configuration, not just one feature. Categories to consider: document defaults, editor settings, UI options, permissions, identity, inputs/outputs, conversions, merge/comparison/watermarks, callbacks, sessions, and SDK initialization. These are discovery categories, not a promise of support in every editor.

For support questions and code generation:

1. Identify the operation or configuration in question.
2. Inspect the resolved Java SDK version's method signature, request/response types, and setters first.
3. Inspect nested models and dictionary keys; a generic permissions/options map does not prove any arbitrary key is supported, and a string setter does not prove which values the service accepts.
4. Check local examples.
5. Check official documentation for remaining uncertainty.
6. Report the inspected version and evidence as **confirmed supported**, **not exposed by this SDK version**, or **unverified**; distinguish API exposure from live-service validation.

Missing examples or undocumented options do not prove missing SDK support. Verify Writer, Sheet, Show, and PDF Editor separately; never transfer a capability between editors by assumption.

For a request that asks for a complete list of capabilities across one or more products (for example, "list all Writer operations"), enumerate the resolved SDK's operations and reachable configuration models rather than stopping at the examples or the category list above.

If the SDK version cannot be determined from `pom.xml` or the dependency cannot be resolved, report the capability status as **unverified**, state the reason, and do not write code that calls SDK classes or methods that were not inspected.

Follow the detailed SDK-first process in the linked skill. If the linked skill or workflow reference cannot be accessed, follow the steps in this document and mark any step that depended on the missing file as **unverified**.

## Validation

Use Java 11 or later and Maven. Compile changes with:

```sh
mvn compile
```

To run an example, use its fully qualified class name:

```sh
mvn exec:java -Dexec.mainClass=com.zoho.officeintegrator.v1.examples.writer.CreateDocument
```

Examples that call the service require a valid Office Integrator API key and may create or modify remote resources. Do not run them unless the required credentials and service-side effects are understood.

## Credential handling

Some existing examples contain inline credential-like values for demonstration. Treat such values as sensitive: do not copy them into new code, documentation, logs, or test output. New or modified examples should obtain credentials from an environment variable or an approved secret manager, and should throw an `IllegalStateException` with the message `Missing required environment variable: <NAME>` when a required credential environment variable is unset or blank, and must not print the credential value.

## Skills Validation Framework

The skill registry (`skills/zoho-office-integrator-java/.skill-registry.json`) maps a request to the per-operation skills. To check routing for a request:

```bash
node skills/zoho-office-integrator-java/skill-validator.js "Merge a Writer template and email the PDF"
```

It reports the matched skills and any routing problems. It does not call the service. See the [Java SDK skill](skills/zoho-office-integrator-java/SKILL.md) for the skill index.

## Related AI guidance

For Office Integrator Java SDK dependency setup and example workflows, see the [Java SDK skill](skills/zoho-office-integrator-java/SKILL.md) and its [workflow reference](skills/zoho-office-integrator-java/references/sdk-workflows.md).

Supporting guides (see the scope note in the [docs index](skills/zoho-office-integrator-java/docs/README.md) for their limits):

- [Account selection flow](skills/zoho-office-integrator-java/docs/ACCOUNT_SELECTION_FLOW.md): choosing the account and data center. Check hosts against flow step 1; SG and AE are unconfirmed.
- [Dependency management](skills/zoho-office-integrator-java/docs/DEPENDENCY-MANAGEMENT-SKILL.md): dependency upgrades and CVE fixes.
- [Code generator prompt](skills/zoho-office-integrator-java/docs/CODE-GENERATOR-PROMPT.md): short Java prompt for a code generator.
