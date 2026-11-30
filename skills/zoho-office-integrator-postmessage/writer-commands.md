# Writer postMessage commands and events

Source: [postmessage-api-list](https://www.zoho.com/officeintegrator/api/v1/postmessage-api-list.html). Shared shapes and flow: [common-patterns.md](common-patterns.md).
Unless noted, a command uses `oncomplete(data)` with `data.result === 1` for success, plus `onexception`. Not run against a live editor.

## Use-case index

| I want to... | Command |
|--------------|---------|
| Insert text or HTML | `InsertContent` |
| Insert content I can find again | `InsertNamedContent` |
| Find and replace text | `FindAndReplace` |
| Read word, character, page counts | `DocumentStats` |
| Mark a selection and read it later | `CreateNamedRange`, `GetNamedRangeById`, `GetNamedRangesByName`, `GetAllNamedRanges` |
| Read or change named content | `GetNamedContentById`, `GetNamedContentsByName`, `GetAllNamedContents`, `ReplaceNamedContent` |
| Jump to or remove a named range | `MoveCursorToNamedRange`, `RemoveNamedRangeById`, `RemoveNamedRangesByName` |
| Add a merge field | `InsertMergeField` |
| Add an e-sign field | `InsertSignerField` |
| Build or fill a fillable form | `InsertFillableField`, `UpdateFillableFieldById`, `UpdateFillableFieldsByName`, `UpdateFillableFields`, `UpdateFillableFieldProperties`, `SubmitFillableDocument` |
| Lock or unlock content | `LockContent`, `UnlockContent` |
| Review tracked changes | `ReviewChanges`, `GetAllChanges` |
| Save or export | `SaveDocument`, `ExportDocument` |
| Send structured data | `SetFormat` |
| React to editor activity | Events at the end |

## Content

| Command (`message`) | `data` | Result fields |
|---------------------|--------|---------------|
| `InsertContent` | `content` string; `contentType` `"text"` or `"HTML"`; `htmlFormat` `"SourceFormat"` or `"DestinationFormat"` (only for HTML, default `SourceFormat`); `scrollIntoView` boolean | `result` |
| `InsertNamedContent` | `name` string; plus the `InsertContent` fields | `result`, `rangeId` |
| `ReplaceNamedContent` | `rangeId` or `rangeName`; `replaceWith` string; `contentType`; `htmlFormat` | `result` |
| `FindAndReplace` | `findText` string; `replaceWith` string; `isReplaceAll` boolean | `result` |
| `GetNamedContentById` | `rangeId` string; `contentType` `"text"` or `"HTML"` | `result` |
| `GetNamedContentsByName` | `rangeName` string; `contentType` | `result` |
| `GetAllNamedContents` | `contentType` | `result` |
| `DocumentStats` | none | `words`, `characters`, `pages` (strings); no `result` documented |
| `CreateNamedRange` | `name` string (names the current selection) | `result`, `rangeId` |
| `LockContent` | `userInfo` array of `{name, id}`; `redact` boolean; `onselection` boolean (default `true` locks the selection, `false` locks the rest) | `result` |
| `UnlockContent` | `{}` | `result` |
| `SetFormat` | `format` JSON | `result` |

Sanitize any HTML from untrusted input before `InsertContent`, `InsertNamedContent` or `ReplaceNamedContent`.

## Named ranges

| Command | `data` |
|---------|--------|
| `GetNamedRangeById` | `rangeId` |
| `GetNamedRangesByName` | `rangeName` |
| `GetAllNamedRanges` | none |
| `MoveCursorToNamedRange` | `rangeId` |
| `RemoveNamedRangeById` | `rangeId`; `deleteContent` boolean |
| `RemoveNamedRangesByName` | `rangeName`; `deleteContent` boolean |

The doc samples for these six close the object with `)` or `}` instead of `} );`. Generate the standard shape from common-patterns.md.

## Merge and signer fields

`InsertMergeField` `data`: `mergeFieldName`, `mergeFieldDisplayName`, `mergeFieldPlaceholderImage` (URL), `mergeFieldType`, `mergeFieldFormat`.

| `mergeFieldType` | `mergeFieldFormat` |
|------------------|--------------------|
| `barcode` | `code128`, `code39`, `ean13`, `upc`, `itf14`, `msi`, `pharmacode`, `codabar` |
| `image` | `fill_image_to_frame`, `fit_image_to_frame`, `resize_frame_to_image`, `stretch_image_to_frame` |
| `list` | `vertical`, `horizontal` |
| `phone` | `(###) ### ####`, `###-###-####` |
| `qrcode` | `plain_text`, `url`, `contact`, `phone`, `sms`, `wifi` |
| `checkbox`, `link`, `multiline`, `number`, `richtext`, `text` | not applicable |

`InsertSignerField` `data`: `signerFieldType`, `recipient`, `signerFieldName`, `signerFieldFormat`, `dropdownOptions` (array, for `dropdown`), `isMandatory` boolean.

| `signerFieldType` | `signerFieldFormat` |
|-------------------|---------------------|
| `custom_date` | `dd MMM yyyy`, `MMM dd yyyy` |
| `checkbox`, `company`, `dropdown`, `email`, `fullname`, `initial`, `job_title`, `sign_date`, `signature`, `textfield` | not applicable |

## Fillable fields

| Command | `data` | Result fields |
|---------|--------|---------------|
| `InsertFillableField` | `fillableFieldType`, `fillableFieldName`, `fillableFieldValue` | `result`, `fillableFieldId` |
| `UpdateFillableFieldById` | `fillableFieldId`, `fillableFieldValue` | `result` |
| `UpdateFillableFieldsByName` | `fillableFieldName`, `fillableFieldValue` | `result` |
| `UpdateFillableFields` | `fillableFieldValues` object mapping label to value | `result` |
| `UpdateFillableFieldProperties` | `propertyName` (example `maxLength`), `propertyValue`, `fillableFieldNames` array (one label may also be passed) | `result` |
| `SubmitFillableDocument` | `{}` | `result` |

`UpdateFillableFields` is printed as `field_label_1= field_value_1`. Use a normal JS object: `{ "Label 1": "value" }`.

| `fillableFieldType` | Value type | `fillableFieldValue` |
|---------------------|-----------|----------------------|
| `checkbox` | Boolean | `true` or `false` |
| `currency`, `number`, `percent`, `phone` | Number | integer |
| `date` | Number | milliseconds |
| `email` | String | for example `xyz@zylker.com` |
| `selectbox` | Array | `["option1","option2"]` |
| `singleline` | String | text |

## Review

| Command | `data` |
|---------|--------|
| `ReviewChanges` | `action` `"AcceptAll"` or `"RejectAll"` (changes the document) |
| `GetAllChanges` | none |

## Document

| Command | `data` | Completion |
|---------|--------|-----------|
| `ExportDocument` | `format`: `pdf`, `doc`, `docx`, `rtf`, `odt`, `txt`, `html`, `zip`, `epub`, `zdoc` | `oncomplete` |
| `SaveDocument` | `hideSaveButton` (default `true`), `forceSave` (default `true`), `saveUrlParams` JSON, `format` (same list) | Event `SaveDocumentResponse`; no `oncomplete` in the sample |

## Receive events

Pattern: `XDC.receiveMessage("<Event>", function (data) { ... })`. Payloads are not documented.

| Event | Fires when |
|-------|-----------|
| `DocumentLoadInProgress` | Document is loading |
| `DocumentLoadComplete` | Document is ready |
| `DocumentModified` | Content changed |
| `FillableFieldInserted` | Fillable field added |
| `FillableFieldUpdated` | Fillable field updated |
| `FillableFieldsDeleted` | Fillable fields removed |
| `NamedRangesDeleted` | Named ranges removed |
| `NamedRangesInSelection` | Selection contains named ranges |
| `SaveDocumentResponse` | Save finished (completion for `SaveDocument`) |
| `SelectionChanged` | Selected text changed |

## Example: insert text, then save

```js
XDC.receiveMessage("SaveDocumentResponse", function (data) { console.log(data); });

XDC.postMessage({
  message: "InsertContent",
  data: { content: "Hello", contentType: "text", scrollIntoView: true },
  oncomplete: function (data) {
    if (data.result === 1) {
      XDC.postMessage({ message: "SaveDocument", data: { forceSave: true }, onexception: function (e) { console.error(e); } });
    }
  },
  onexception: function (e) { console.error(e); }
});
```
