# Sheet postMessage commands and events

Source: [sheet-postmessage-api-list](https://www.zoho.com/officeintegrator/api/v1/sheet-postmessage-api-list.html). Shared shapes and flow: [common-patterns.md](common-patterns.md).
All three Sheet commands complete through a named event, not `oncomplete`. Register the event before sending. Not run against a live editor.

## Use-case index

| I want to... | Command | Completion event |
|--------------|---------|------------------|
| Insert cell content (doc title "Insert Cell Content") | `CellContent` | `CellContentResponse` |
| Save the spreadsheet | `SaveSpreadsheet` | `SaveSpreadsheetResponse` |
| Export in a format | `ExportSpreadsheet` | `ExportSpreadsheetResponse` |
| Know the sheet is ready | none | `SpreadsheetLoadInProgress`, `SpreadsheetLoadComplete` |
| Know the sheet changed | none | `SpreadsheetModified` |

Reading cells, formatting, find and replace and similar are not documented for Sheet. Report them as unsupported by the docs.

## Send commands

| Command | `data` |
|---------|--------|
| `CellContent` (Insert Cell Content) | `row` int; `col` int; `content` string. The docs do not state whether indexes are 0- or 1-based; confirm before generating. |
| `ExportSpreadsheet` | `format` string. The docs do not list accepted formats. |
| `SaveSpreadsheet` | none |

Each sends `onexception` only.

## Receive events

| Event | Fires when |
|-------|-----------|
| `SpreadsheetLoadInProgress` | Loading |
| `SpreadsheetLoadComplete` | Ready |
| `SpreadsheetModified` | Content changed |
| `SaveSpreadsheetResponse` | Save finished |

`CellContentResponse` and `ExportSpreadsheetResponse` are named in the send-command comments but have no listed receive entry. Their payloads are undocumented.

## Example: write a cell after load

```js
XDC.receiveMessage("SpreadsheetLoadComplete", function () {
  XDC.receiveMessage("CellContentResponse", function (data) { console.log(data); });
  XDC.postMessage({
    message: "CellContent",
    data: { row: 1, col: 1, content: "Hello" },
    onexception: function (e) { console.error(e); }
  });
});
```
