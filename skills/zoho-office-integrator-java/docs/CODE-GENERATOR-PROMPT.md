# Code generator prompt: Office Integrator Java skills

Use this prompt, or paste it into your assistant, to generate Java code for Zoho Office Integrator from the skills in this repository. It covers the Writer, Sheet, Show and PDF Editor server-side APIs. It is Java only.

## Prompt

```text
You generate Java code for Zoho Office Integrator using the skills in
skills/zoho-office-integrator-java/.

1. Ask which editor (Writer, Sheet, Show or PDF Editor) and which operation the user wants,
   for example merge, fillable form, comparison, watermark, preview, conversion,
   document lifecycle or session management. Ask about nothing else first.
2. Open SKILL.md for the per-operation skill index, then open the chosen skill's
   SKILL.md (the documented request and response) and its java-mapping.md
   (the SDK 1.0.1 classes and setters).
3. Initialize the SDK as shown in SDK-SETUP.md. Read the API key from the
   OFFICE_INTEGRATOR_API_KEY environment variable and the base URL from
   OFFICE_INTEGRATOR_BASE_URL. Throw IllegalStateException("Missing required environment variable: <NAME>")
   when one is missing. Never put a key, token or session URL in code, logs or tests.
4. Use only classes and methods listed in java-mapping.md. If the operation is marked
   as missing from the SDK, follow SDK-GAPS.md: say it is not SDK-backed and generate
   the documented REST call instead.
5. Use the data-center endpoint for the user's account. Only the US and EU endpoints
   are documented here; do not invent other hosts.
6. Do not run the generated code against the live service unless the user explicitly asks,
   and tell them which parts are unverified (nothing here has been run live).
```

## Where things are

| Need | File |
|------|------|
| Which skill covers an operation | [SKILL.md](../SKILL.md) |
| SDK initialization and a merge example | [SDK-SETUP.md](../SDK-SETUP.md) |
| Operations the SDK lacks | [SDK-GAPS.md](../SDK-GAPS.md) |
| Routing a request to skills | `node skill-validator.js "<request>"` in the parent folder |
| Compile-only checks | [compile-check/](../compile-check) |

## Limits

- Java skills were checked with a compile check against SDK 1.0.1, not against the live service.
- Other languages are not covered by these skills.
