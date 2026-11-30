# Step 5: Browser-side postMessage (optional)

Applies to Writer, Sheet and Show only. PDF Editor has no documented postMessage API; say so and skip.

Ask: "Do you want to embed the editor in a web page and control it from your page?" If no, go to [6-verify-and-limits.md](6-verify-and-limits.md).

If yes, use the postMessage skill: [zoho-office-integrator-postmessage](../../zoho-office-integrator-postmessage/SKILL.md).

1. Confirm the editor (Writer, Sheet or Show).
2. Ask the use case in plain words: insert content, read stats, save, export, listen for changes, fill a form.
3. Match it in the editor's command file: [Writer](../../zoho-office-integrator-postmessage/writer-commands.md), [Sheet](../../zoho-office-integrator-postmessage/sheet-commands.md), [Show](../../zoho-office-integrator-postmessage/show-commands.md). Shared shapes: [common-patterns.md](../../zoho-office-integrator-postmessage/common-patterns.md).
4. Build the `XDC.postMessage` object or `XDC.receiveMessage` handler. Register the receive event first when the command completes through one.
5. Remind the user to register their host domain in the dashboard and keep the API key on the backend.

Command and event names differ per editor. Do not reuse one editor's command in another.

Next: [6-verify-and-limits.md](6-verify-and-limits.md).
