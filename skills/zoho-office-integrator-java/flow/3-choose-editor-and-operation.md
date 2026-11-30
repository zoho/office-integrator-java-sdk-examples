# Step 3: Choose the editor and operation

Ask which editor, then show that editor's menu and ask which operation. Verify each editor on its own; never carry a capability from one editor to another.

## Writer

| Operation | Skill | Official page |
|-----------|-------|---------------|
| Merge (webhook merge, get fields, create template) | [1-document-merge](../writer-editor-skill/1-document-merge/SKILL.md) | [merge-api](https://www.zoho.com/officeintegrator/api/v1/merge-api.html) |
| Fillable documents (create, edit, co-edit, link) | [2-fillable-documents](../writer-editor-skill/2-fillable-documents/SKILL.md) | [fillable-api](https://www.zoho.com/officeintegrator/api/v1/fillable-api.html) |
| Compare documents | [3-document-comparison](../writer-editor-skill/3-document-comparison/SKILL.md) | [writer-comparison-api](https://www.zoho.com/officeintegrator/api/v1/writer-comparison-api.html) |
| Watermark | [4-watermarking](../writer-editor-skill/4-watermarking/SKILL.md) | [watermark-api](https://www.zoho.com/officeintegrator/api/v1/watermark-api.html) |
| Preview | [5-document-preview](../writer-editor-skill/5-document-preview/SKILL.md) | [preview](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-preview-document.html) |
| Conversion, combine PDFs | [6-document-conversion](../writer-editor-skill/6-document-conversion/SKILL.md) | [writer-conversion-api](https://www.zoho.com/officeintegrator/api/v1/writer-conversion-api.html) |
| Create, edit, co-edit, details, delete | [7-document-lifecycle](../writer-editor-skill/7-document-lifecycle/SKILL.md) | [create-document](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-create-document.html) |
| Sessions | [8-session-management](../writer-editor-skill/8-session-management/SKILL.md) | [session-information](https://www.zoho.com/officeintegrator/api/v1/zoho-writer-session-information.html) |

## Sheet

| Operation | Skill | Official page |
|-----------|-------|---------------|
| Merge (no SDK method; see [SDK-GAPS.md](../SDK-GAPS.md)) | [1-merge](../sheet-editor-skill/1-merge/SKILL.md) | [merge-template](https://www.zoho.com/officeintegrator/api/v1/zoho-sheet-merge-template.html) |
| Create, edit, co-edit, delete | [2-spreadsheet-lifecycle](../sheet-editor-skill/2-spreadsheet-lifecycle/SKILL.md) | [create-spreadsheet](https://www.zoho.com/officeintegrator/api/v1/zoho-sheet-create-spreadsheet.html) |
| Preview, download, conversion | [3-preview-download-conversion](../sheet-editor-skill/3-preview-download-conversion/SKILL.md) | [sheet-conversion-api](https://www.zoho.com/officeintegrator/api/v1/sheet-conversion-api.html) |
| Sessions | [4-session-management](../sheet-editor-skill/4-session-management/SKILL.md) | [session-information](https://www.zoho.com/officeintegrator/api/v1/zoho-sheet-session-information.html) |

## Show

| Operation | Skill | Official page |
|-----------|-------|---------------|
| Create, edit, co-edit, delete | [1-presentation-lifecycle](../show-editor-skill/1-presentation-lifecycle/SKILL.md) | [create-presentation](https://www.zoho.com/officeintegrator/api/v1/zoho-show-create-presentation.html) |
| Preview, conversion | [2-preview-and-conversion](../show-editor-skill/2-preview-and-conversion/SKILL.md) | [show-conversion-api](https://www.zoho.com/officeintegrator/api/v1/show-conversion-api.html) |
| Sessions | [3-session-management](../show-editor-skill/3-session-management/SKILL.md) | [session-information](https://www.zoho.com/officeintegrator/api/v1/zoho-show-session-information.html) |

## PDF Editor

| Operation | Skill | Official page |
|-----------|-------|---------------|
| Edit, document info, delete | [1-pdf-lifecycle](../pdf-editor-skill/1-pdf-lifecycle/SKILL.md) | [edit-document](https://www.zoho.com/officeintegrator/api/v1/zoho-pdfeditor-edit-document.html) |
| Sessions (list has no SDK method) | [2-session-management](../pdf-editor-skill/2-session-management/SKILL.md) | [session-details](https://www.zoho.com/officeintegrator/api/v1/zoho-pdfeditor-session-details.html) |

PDF Editor has no browser postMessage API.

## Clarify before moving on

Ask only what the chosen skill still needs, one question at a time:

- Source: uploaded file or URL, and its format.
- Output format, name and password.
- Callback or webhook URL, and save format.
- Permissions and UI options, if the operation takes them.
- Whether the user also wants to embed the editor (Writer, Sheet, Show) and control it from the browser. See [5-postmessage.md](5-postmessage.md).

If a request names an operation that is not in the menu, say so. Do not borrow one from another editor.

Restate the plan in two or three lines and wait for confirmation.

Next: [4-generate-code.md](4-generate-code.md).
