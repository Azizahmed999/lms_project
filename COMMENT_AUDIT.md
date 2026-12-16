# Lab 13 - Comment and Javadoc Audit Log

**SEC321L Software Construction Lab (Java)**  
**Student:** Aziz Ahmed (24BSSW044)  
**Instructor:** Madina Ali

Files audited: `LibraryService.java`, `LibraryItem.java`, `Book.java`,
`DVD.java`, `Magazine.java`. Each comment was compared against the code
it describes. Findings and corrections:

| # | File | Problem found | Correction |
|---|---|---|---|
| 1 | Book.java | `getAvailableCopies()` and `setAvailableCopies()` had no Javadoc at all, so they appeared undocumented in the API docs | Added full Javadoc with `@return` / `@param` |
| 2 | LibraryService.java | Two `issueBook` methods exist; the legacy `issueBook(int, String)` only said "(Lab 03/04 version)", which does not warn callers that it ignores the catalogue | Rewritten to say it is a legacy overload using a caller-supplied count, and to point new code to `issueBook(String)` |
| 3 | LibraryService.java | `findMemberById` / `findMemberByName` said "sample data only" without saying what the sample is, so a reader could expect a real member database | Now states plainly: only id 1 / "Aziz Ahmed" exists, everything else returns null |
| 4 | LibraryItem.java, DVD.java, Magazine.java, Book.java | Class Javadoc led with lab history ("Lab 07 - ...") instead of the class purpose, and loan periods were vague ("shorter", "shortest") | Purpose-first summaries; exact loan periods stated (Book 14, DVD 7, Magazine 3 days), lab history kept as a closing note |
| 5 | Book.java, DVD.java, Magazine.java | `getLoanPeriodDays()` `@return` did not give the actual value | `@return` now states the exact days |

No behaviour was changed: only comments and documentation files were
edited, and the full test suite (11 tests) still passes after the audit.
The API documentation was regenerated with `mvn javadoc:javadoc` so the
corrected Javadoc is what readers see.