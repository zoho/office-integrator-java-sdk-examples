# Zoho Office Integrator Java SDK Workflows

This reference maps the SDK examples in this repository and describes their common setup and execution patterns.

For per-operation request parameters and verified Java classes (Writer, Sheet, Show, PDF Editor), see the [skill index](../SKILL.md#per-operation-skills). This file covers setup and example locations.

## Example map

Examples are in `src/main/java/com/zoho/officeintegrator/v1/examples/`:

| Package | Example areas |
|---------|---------------|
| `writer/` | Create, edit, co-edit, convert, compare, preview, watermark, combine PDFs, merge and deliver, and manage document sessions |
| `sheet/` | Create, edit, co-edit, convert, preview, and manage spreadsheet sessions |
| `show/` | Create, edit, co-edit, convert, preview, and manage presentation sessions |
| `pdfeditor/` | Edit PDFs, get document information or sessions, and delete PDF documents or sessions |
| Package root | General operations such as retrieving plan details |

Use the nearest example as the starting point. For instance, `writer/CreateDocument.java` demonstrates Writer session creation, `sheet/ConvertSpreadsheet.java` demonstrates conversion and response-file handling, and `GetPlanDetails.java` demonstrates a non-editor API operation.

## Add the SDK to an application

Zoho's [server-side SDK index](https://www.zoho.com/officeintegrator/api/v1/server-side-sdks.html) links the Java SDK reference to the [“Including the SDK in your project” section of this repository's README](https://github.com/zoho/office-integrator-java-sdk-examples#including-the-sdk-in-your-project). It is not a separate Java SDK source repository; this repository contains sample code and the dependency setup reference.

The README for the current `pdf-api-examples` branch configures the SDK through Zoho's Maven repository. It lists SDK version `1.0.1`, which is also the version in this branch's `pom.xml`. For another branch or release, check that branch's README and `pom.xml` rather than copying this version blindly.

Maven:

```xml
<repositories>
    <repository>
        <id>office-integrator-sdk</id>
        <url>https://maven.zohodl.com</url>
    </repository>
</repositories>
<dependencies>
    <dependency>
        <groupId>com.zoho.officeintegrator</groupId>
        <artifactId>office-integrator-sdk</artifactId>
        <version>1.0.1</version>
    </dependency>
</dependencies>
```

Gradle:

```gradle
repositories {
    maven { url "https://maven.zohodl.com" }
}
dependencies {
    implementation "com.zoho.officeintegrator:office-integrator-sdk:1.0.1"
}
```

The repository's example project itself is built with Maven. Use the consumer application's build tool to add the SDK dependency; use this repository's sample classes to learn operation-specific request and response patterns.

## Build and run

The `pom.xml` compiler source and target are Java 11. The README on this branch says Java 8 or later, so treat that as a documentation mismatch: use the Maven configuration when compiling this checkout, and verify SDK/runtime compatibility before setting a consumer application's minimum Java version. Compile from the repository root:

```sh
mvn compile
```

Run an example with the exec Maven plugin and the example's fully qualified class name:

```sh
mvn exec:java -Dexec.mainClass=com.zoho.officeintegrator.v1.examples.writer.CreateDocument
```

Use `pom.xml` as the source of truth for the SDK version and dependencies used by this checkout. Keep any Maven setup examples in `README.md` consistent with it.

## Create an account and API key

The Java examples require a Zoho Office Integrator account and an API key. Follow the [official account setup guide](https://www.zoho.com/officeintegrator/api/v1/getting-started.html):

1. [Sign up for a Zoho account](https://www.zoho.com/officeintegrator/api/v1/create-zoho-account.html) with your name, email address, and password. Complete the email verification step.
2. Sign in to Office Integrator and complete the API key registration form. Select **Generate API Key**; the key is then available from the account dashboard. See [the official API key instructions](https://www.zoho.com/officeintegrator/api/v1/generate-api-key.html).
3. Keep the key private. Zoho says each application/service integrating the Office editors should have a separate Zoho account and unique API key. Do not commit the key or put it in logs.
4. Configure your application to read the key from an environment variable or approved secret manager. Set the SDK environment/API base URL to the endpoint for the account's data center; do not assume the US endpoint applies to every account. The [official getting-started guide](https://www.zoho.com/officeintegrator/api/v1/getting-started.html) lists the confirmed hosts below. Singapore and UAE are added as unverified candidate domains because they are not listed in that guide.

| Data center | API base URL | Status |
|-------------|--------------|--------|
| US | `https://api.office-integrator.com` | Listed in official docs |
| EU | `https://api.office-integrator.eu` | Listed in official docs |
| IN | `https://api.office-integrator.in` | Listed in official docs |
| CN | `https://api.office-integrator.com.cn` | Listed in official docs |
| AU | `https://api.office-integrator.com.au` | Listed in official docs |
| JP | `https://api.office-integrator.jp` | Listed in official docs |
| SA | `https://api.office-integrator.sa` | Listed in official docs |
| CA | `https://api.office-integrator.ca` | Listed in official docs |
| SG | `https://api.office-integrator.sg` | Unverified; not listed in official docs |
| AE | `https://api.office-integrator.ae` | Unverified; not listed in official docs |

The examples currently initialize `DataCenter.Production` with the US host. Change that host to the matching endpoint when using a different data center.

## SDK initialization and authentication

Examples initialize the SDK with `Initializer.Builder`, an `Auth` token configured with the `Authentication.TokenFlow` schema, a `DataCenter.Production` environment, and an SDK logger. Initialize once during application startup before invoking SDK operations.

The checked-in examples include inline credential-like values for demonstration. Do not reuse or reproduce those values. New or modified code should read the API key from an environment variable or an approved secret manager, validate that it is present, and avoid logging it.

## Request and response patterns

Operations are invoked through `V1Operations`. Examples construct operation-specific parameter objects, call an operation, and inspect the resulting `APIResponse` status code. On success, use the operation's documented response-handler type; on failure, follow the returned error type and report its message and relevant error metadata. Do not assume every operation uses the same response-handler class.

For file conversions, the response may contain a `FileBodyWrapper`; write its stream to the intended output location and close streams reliably. Conversion requests may use a source URL or an uploaded document stream, depending on the operation and SDK API.

For editor sessions, callback URLs, callback headers, and callback parameters must be supplied by the integrating application. Do not copy the sample callback URL or sample callback values into production code; validate the receiving endpoint and protect any credentials included in callback configuration.

## Coverage boundaries

The checkout has 17 Writer, 8 Sheet, 8 Show, 5 PDF, and 1 plan-details operation examples. Writer includes combine PDFs, comparison, merge templates, merge fields, merge-and-deliver, and merge-and-download as well as editor/session operations. Check the actual operation and request options: edit and co-edit examples may use the same SDK method.

No dedicated save-callback receiving handler was found in this Java checkout. Callback request options do not implement a receiving server. A new handler needs the consumer application's web framework, authentication, request validation, and safe storage; do not copy PHP, Flask, Express, or ASP.NET APIs into Java guidance.

For a workflow without a local example, check SDK `1.0.1` operations and model signatures first, then operation-specific official documentation. State whether the gap is a missing sample or an unavailable SDK method; do not claim exhaustive API coverage from this example map.

## Common Errors

| Error | Cause | Fix |
|-------|-------|-----|
| SDK classes or methods cannot be resolved | Code was written against a different SDK version than the one in `pom.xml`, or Maven dependencies have not been resolved | Check the configured dependency and use the API exposed by that version; run `mvn compile` |
| Authentication or API configuration fails | The API key is missing, invalid, or configured for a different Office Integrator environment | Supply a valid key through secure configuration and verify the configured environment and API endpoint |
| An example succeeds locally but does not behave as expected remotely | The operation may require service-side resources, callback handling, permissions, or a valid source document | Check the operation's parameters and response details, then verify the service-side configuration and resource state |
