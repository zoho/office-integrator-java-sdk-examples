# Show postMessage commands and events

Source: [show-postmessage-api-list](https://www.zoho.com/officeintegrator/api/v1/show-postmessage-api-list.html). Shared shapes and flow: [common-patterns.md](common-patterns.md).
Show commands use `oncomplete` and `onexception`. Success fields are not documented, so do not rely on `data.result`. Not run against a live editor.

## Use-case index

| I want to... | Command |
|--------------|---------|
| Find and replace text | `FindAndReplace` |
| Export in a format | `ExportShowPresentation` |
| Save the presentation | `SaveShowPresentation` |
| Know the deck is ready | Events `ShowPresentationLoading`, `ShowPresentationLoaded` |

Insert content, modified and save notifications are not documented for Show. Do not use the Writer or Sheet names.

## Send commands

| Command (`message`) | `data` |
|---------------------|--------|
| `FindAndReplace` | `findText` string; `replaceWith` string; `matchCase` boolean; `isReplaceAll` boolean |
| `ExportShowPresentation` | `format`: `zslides`, `pptx`, `pps`, `ppsx`, `odp`, `sxi` |
| `SaveShowPresentation` | none |

## Receive events

| Event | Fires when |
|-------|-----------|
| `ShowPresentationLoading` | Loading |
| `ShowPresentationLoaded` | Ready |

## Example: save after load

```js
XDC.receiveMessage("ShowPresentationLoaded", function () {
  XDC.postMessage({
    message: "SaveShowPresentation",
    oncomplete: function (data) { console.log(data); },
    onexception: function (e) { console.error(e); }
  });
});
```
