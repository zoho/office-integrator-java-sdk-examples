# Step 6: Verify and state limits

End every answer with a short status the user can trust.

| Layer | Say |
|-------|-----|
| Documentation | Which official page the code follows. |
| SDK exposure | SDK version inspected (1.0.1); SDK-backed or generated REST. |
| Compile | Whether `mvn compile` passed. |
| Live service | "Not run against the live service" unless the user ran it; name unverified parts such as response casts. |
| postMessage | If used: not run against a live editor. |

Also state what the code can change remotely (creates documents, deletes sessions, sends callbacks) before the user runs it.

To check routing, run `node skill-validator.js "<request>"` in the Java skill folder.

## Known limits

- Skills are checked by compile, not by live runs.
- SDK gaps and REST fallbacks: [SDK-GAPS.md](../SDK-GAPS.md).
- SG and AE hosts are not confirmed; use a host supplied by the account.
- Other languages are not covered by these files.
