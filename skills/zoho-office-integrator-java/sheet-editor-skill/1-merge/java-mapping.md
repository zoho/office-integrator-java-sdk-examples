# Java SDK Mapping: Sheet Merge

**Inspected:** `com.zoho.officeintegrator:office-integrator-sdk:1.0.1` (the version in `pom.xml`), using `javap` on the resolved jar `V1Operations` and the class list.

| Operation | Status in SDK 1.0.1 |
|-----------|--------------------|
| Get Fields (Sheet) | **Not exposed by this SDK version** |
| Create Template (Sheet) | **Not exposed by this SDK version** |
| Merge Spreadsheet | **Not exposed by this SDK version** |

## Evidence

- The Sheet-related `V1Operations` methods are `createSheet`, `createSheetPreview`, `downloadSheet`, `convertSheet`, `getSheetSession`, `deleteSheetSession` and `deleteSheet`. None covers `mergefields`, `createmergetemplate` or `merge`.
- No class with both a Sheet and a Merge or Template name exists in the jar. The merge-related classes found are Writer ones (`MailMergeTemplateParameters`, `MergeAndDownloadDocumentParameters`, `GetMergeFieldsParameters`, and so on); they target `/writer/...` endpoints and must not be reused for Sheet.
- The repository has no Sheet merge example.

## What to do

- Say "not exposed by SDK 1.0.1" (cite the version and the classes searched), then generate REST code from [SKILL.md](SKILL.md) following [SDK-GAPS.md](../../SDK-GAPS.md). The skill matches the official API docs, so there is no need to wait for an SDK release. Label the generated code as not SDK-backed and unvalidated.
- Re-check after any SDK upgrade, following the repository's dependency-management guidance, and update this table.
- Closest supported operation: `createSheet` for editing a spreadsheet, which is not a merge workflow.
