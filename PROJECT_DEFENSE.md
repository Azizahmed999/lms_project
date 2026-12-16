# Lab 14 - Project Defense Notes

**SEC321L Software Construction Lab (Java)**
**Student:** Aziz Ahmed (24BSSW044)
**Instructor:** Madina Ali
**Repository:** https://github.com/Azizahmed999/lms_project

## What the final system does

`FinalDemo` runs the whole system end to end: a book is created by the
factory (Lab 08), stored in the shared singleton database (Lab 08),
added to the catalogue, issued and returned through `LibraryService`
(Labs 03/09), an unknown title is rejected with the checked
`BookUnavailableException` (Lab 04), an overdue loan notifies email and
SMS observers (Lab 08), and `FineCalculator` applies the refactored
fine rules (Lab 11). The JUnit suite (Labs 09/11) and the GitHub
Actions pipeline (Lab 10) verify every push, and the Javadoc, user
manual and maintenance guide (Labs 12/13) document it.

## Post-lab answers

**Q1. Which design pattern proved most useful, and why?**
The Observer pattern. The `Loan` class does not know how members are
alerted; email, SMS, or any future channel is added as a new observer
without changing `Loan`. That keeps one class responsible for one job.

**Q2. Most significant defect, and how was it resolved?**
In Lab 01-06 work a script wrote `LibraryService.java` with a UTF-8
byte-order mark, so compilation failed on a file that looked correct.
Reading the compiler error and checking the file encoding found the
cause; the file was rewritten without the BOM and committed as a fix.
Later, the Lab 10 red CI run showed the same skill at pipeline level:
the log line `expected: <2> but was: <1>` pointed straight at the
broken test assertion.

**Q3. What would you refactor or add next?**
Replace the sample member lookup and the in-memory catalogue with a
real database, so members and copies survive restarts. After that,
remove the legacy `issueBook(int, String)` overload once no demo uses
it, and add tests for the factory and observer classes.