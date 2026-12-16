# Library Management System - User Manual

**SEC321L Software Construction Lab (Java)**  
**Student:** Aziz Ahmed (24BSSW044)  
**Instructor:** Madina Ali

## 1. What this program is

The Library Management System (LMS) is a Java console project built step
by step across the SEC321L labs. It manages library items (books, DVDs
and magazines), members, book issuing and returning, overdue fines, and
overdue notifications. It runs on JDK 17 with Maven.

## 2. What you need

- JDK 17 or later
- Maven 3.9 or later
- Git (to download the project)

## 3. Getting the project

```bash
git clone https://github.com/Azizahmed999/lms_project.git
cd lms_project
```

## 4. Building and testing

```bash
mvn test
```

Expected result: `Tests run: 11, Failures: 0, Errors: 0` and
`BUILD SUCCESS`. Every push to GitHub also runs the same tests
automatically through the GitHub Actions workflow (Lab 10).

## 5. Running the demos

```bash
mvn compile
java -cp target/classes com.hitms.lms.PolymorphismDemo
java -cp target/classes com.hitms.lms.DesignPatternsDemo
```

- `PolymorphismDemo` prints the loan period of a book, a DVD and a
  magazine through one shared type.
- `DesignPatternsDemo` shows the Singleton database, the Factory
  creating items, and Observer e-mail/SMS overdue notifications.

## 6. Common problems

| Problem | Fix |
|---|---|
| `mvn` is not recognised | Install Maven and add its `bin` folder to PATH |
| Tests fail after editing code | Read the first `[ERROR]` line; it names the test and the expected value |
| Fine looks wrong | Fines start after a 5-day grace period, cost 0.5 per day, and stop at a maximum of 20 |

## 7. Where the developer documentation is

This manual is for the person *using* the program. Developers who want
to call or extend the code should read the generated API documentation:
run `mvn javadoc:javadoc` and open `target/site/apidocs/index.html`.