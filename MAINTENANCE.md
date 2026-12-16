# LMS Project - Maintenance Guide

**SEC321L Software Construction Lab (Java)**  
**Student:** Aziz Ahmed (24BSSW044)  
**Instructor:** Madina Ali  
**Repository:** https://github.com/Azizahmed999/lms_project

## Build

```bash
mvn clean install
```

Needs JDK 17 and Maven 3.9+. The first build downloads dependencies
(Jansi, JUnit 5, plugins) from Maven Central, so it needs internet.

## Test

```bash
mvn test
```

Expected: `Tests run: 11, Failures: 0, Errors: 0` and `BUILD SUCCESS`.
The same command runs automatically on every push through the GitHub
Actions workflow in `.github/workflows/ci.yml` (Lab 10). If a run goes
red, open the failed job's log: the first `[ERROR]` line names the test
and the expected value.

## Run

```bash
mvn compile
java -cp target/classes com.hitms.lms.PolymorphismDemo
java -cp target/classes com.hitms.lms.DesignPatternsDemo
```

## API documentation

```bash
mvn javadoc:javadoc
```

Then open `target/site/apidocs/index.html`. Regenerate after any Javadoc
change; the generated HTML is build output and is not committed.

## Project layout

| Package | Contents |
|---|---|
| `com.hitms.lms` | Demo entry points (HelloWorld, PolymorphismDemo, DesignPatternsDemo) |
| `com.hitms.lms.model` | LibraryItem, Book, DVD, Magazine, Member |
| `com.hitms.lms.service` | LibraryService (catalogue), LibraryDatabase (Singleton), FineCalculator |
| `com.hitms.lms.factory` | LibraryItemFactory |
| `com.hitms.lms.observer` | Loan, LoanObserver |
| `com.hitms.lms.exception` | BookUnavailableException |
| `com.hitms.lms.util` | Small utilities from the early labs |

## Notes for contributors

- All checked exceptions must extend `Exception` and carry a clear message.
- New `LibraryItem` subtypes must be registered in `LibraryItemFactory`
  and must implement `getLoanPeriodDays()`.
- `LibraryService.issueBook(int, String)` is a legacy overload from
  Labs 03/04; new code must use `issueBook(String)` so the catalogue
  stays consistent.
- Member lookup is sample data only (id 1, Aziz Ahmed) until a real
  member store exists.
- Fine rules live in `FineCalculator` as named constants
  (`GRACE_PERIOD_DAYS`, `FINE_PER_DAY`, `MAX_FINE`); change them there,
  never as literals elsewhere.
- Run `mvn checkstyle:check` before pushing; the config is in
  `config/checkstyle.xml` (line length, no tabs, no unused imports).
- Add a JUnit test for every behaviour change, and keep comments in
  step with the code: an outdated comment is worse than none.