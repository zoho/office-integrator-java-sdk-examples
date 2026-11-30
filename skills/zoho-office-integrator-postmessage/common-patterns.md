# postMessage common patterns (Writer, Sheet, Show)

PDF Editor has no documented postMessage API; do not generate code for it.
Source pages are listed in [SKILL.md](SKILL.md#official-references). Setup, domain registration and security stay in SKILL.md.

## Generator flow

1. Ask which editor: Writer, Sheet or Show.
2. Ask the use case in plain words (insert text, read stats, save, export, react to edits, fill a form).
3. Match it in the editor's command file: [Writer](writer-commands.md), [Sheet](sheet-commands.md), [Show](show-commands.md).
4. If the command is not listed for that editor, say so. Do not reuse another editor's command.
5. Build the message object from the `data` table. Mark any value the user must supply.
6. Register the receive event first if the command completes through an event.

## Shapes shared by all editors

Send (command):

```js
XDC.postMessage({
  message: "<CommandName>",
  data: { /* fields from the command table; omit when none */ },
  oncomplete: function (data) { /* see completion kinds below */ },
  onexception: function (data) { /* handle exception */ }
});
```

Receive (notification):

```js
XDC.receiveMessage("<EventName>", function (data) { /* use data */ });
```

## Completion kinds

| Kind | Used when | Handling |
|------|-----------|----------|
| `oncomplete` + `data.result` | Most Writer commands | `data.result === 1` is success, otherwise failure. Other result fields are named per command. |
| `oncomplete` without a documented result | Writer `DocumentStats`, Show commands | Use the documented response fields, if any. Do not assume `result`. |
| Named event | Writer `SaveDocument`; Sheet `CellContent`, `ExportSpreadsheet`, `SaveSpreadsheet` | Register `XDC.receiveMessage("<Event>")` before sending. These samples have no `oncomplete`. |

`onexception` exists on every command. A callback alone does not prove the change was persisted.

## Common vs editor-specific

| Capability | Writer | Sheet | Show |
|------------|--------|-------|------|
| Find and replace | `FindAndReplace` | not documented | `FindAndReplace` (adds `matchCase`) |
| Save | `SaveDocument` (event) | `SaveSpreadsheet` (event) | `SaveShowPresentation` (`oncomplete`) |
| Export | `ExportDocument` | `ExportSpreadsheet` (event) | `ExportShowPresentation` |
| Insert content | `InsertContent`, `InsertNamedContent` | `CellContent` (row, col) | not documented |
| Load notifications | `DocumentLoadInProgress`, `DocumentLoadComplete` | `SpreadsheetLoadInProgress`, `SpreadsheetLoadComplete` | `ShowPresentationLoading`, `ShowPresentationLoaded` |
| Modified notification | `DocumentModified` | `SpreadsheetModified` | not documented |
| Save notification | `SaveDocumentResponse` | `SaveSpreadsheetResponse` | not documented |
| Named ranges, fillable fields, merge/signer fields, locking, review, stats, selection | Writer only | no | no |

Command and event names differ per editor even when the purpose is the same.

## Documentation gaps to carry into generated code

- Success and failure payload fields are mostly undocumented beyond `result`, `rangeId` and `fillableFieldId`. Do not invent others.
- Several Writer samples (named range get/move/remove, Update Fillable Fields) are syntactically broken in the docs. The command files give corrected shapes and say so.
- Event `data` payloads are shown only as `console.log(data)`. Log them in a non-production check before relying on fields.
- Nothing here was run against a live editor.
