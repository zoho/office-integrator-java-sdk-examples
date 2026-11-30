# Step 2: Credentials and setup

## Credentials

- Never ask the user to paste the API key into chat, and never write it into code, logs, tests or documentation.
- Read it from `OFFICE_INTEGRATOR_API_KEY`. Read the host from `OFFICE_INTEGRATOR_BASE_URL` (from step 1).
- When either is missing or blank, throw `IllegalStateException("Missing required environment variable: <NAME>")`. Do not print the value.
- Existing examples contain inline credential-like values. Do not copy them.

Ask the user to confirm both variables are set in their shell or secret manager. Do not read them back.

## Project setup

1. Check `pom.xml` for the SDK dependency. This repository pins `com.zoho.officeintegrator:office-integrator-sdk:1.0.1` and Java 11. Do not assume another release.
2. For a new project, add the coordinates from [sdk-workflows.md](../references/sdk-workflows.md).
3. Initialize the SDK once at startup as in [SDK-SETUP.md](../SDK-SETUP.md). The base URL decides the data center.
4. Build with `mvn compile`. Do not run examples that call the service unless the user understands the credentials and remote side effects.

## Done when

The variables are confirmed set, the SDK dependency resolves, and initialization compiles.

Next: [3-choose-editor-and-operation.md](3-choose-editor-and-operation.md).
