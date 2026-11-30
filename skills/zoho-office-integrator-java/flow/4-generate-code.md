# Step 4: Generate code

Use after the plan is confirmed.

1. Open the chosen skill's `SKILL.md` for the documented request, parameters, defaults and response. Cite its official page in the answer and in a code comment.
2. Open the same folder's `java-mapping.md` for the SDK 1.0.1 classes and setters. Use only symbols listed there, or ones inspected with `javap`.
3. Initialize the SDK as in [SDK-SETUP.md](../SDK-SETUP.md). Credentials come from environment variables (step 2).
4. Handle both success and error responses with the handler types the mapping lists. Report API error details without logging credentials.
5. If the skill marks the operation as missing from the SDK, follow [SDK-GAPS.md](../SDK-GAPS.md): say "not exposed by SDK 1.0.1", cite what was inspected, and generate the documented REST call. Label it not SDK-backed and unvalidated.
6. Compile with `mvn compile`. Do not run against the live service unless the user asks and understands the side effects.

## Do not

- Copy methods from another language's SDK or another editor.
- Invent request fields, error codes or response fields the page does not list.
- Put a key, token or session URL in code, logs or tests.
- Claim the API does something it doesn't. If the request needs a step the API pages don't list (for example sending email or storing files), say that it belongs in the user's application code and keep it separate from the SDK call.

Next: [5-postmessage.md](5-postmessage.md) for an embedded editor, otherwise [6-verify-and-limits.md](6-verify-and-limits.md).
