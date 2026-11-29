# OOP Lab Repository (2026S-CYSA-40)

A structured collection of Java programming lab tasks, exercises and small
reusable classes focused on mastering Object-Oriented Programming (OOP). The
repository logs the weekly lab assignments and a tested, documented set of
core OOP implementations.

## Student Information

| | |
|---|---|
| **Name** | Hashir Zahid |
| **Roll Number** | 2026(S)-CYS-40 |
| **Section** | CYS-A |
| **University** | University of Engineering & Technology (UET), Lahore |
| **Language** | Java |

---

## Repository Structure

```
.
├── Week01/ ... Week08/      Weekly lab tasks (one runnable .java file per task)
├── src/                     Reusable, documented OOP classes (package com.hashir.oop)
├── tests/                   JUnit 5 unit tests for the classes in src/
├── docs/                    Notes, class design and setup guide
├── pom.xml                  Maven build (compiles src/, runs tests/)
├── requirements.txt         Tools and versions needed to build and run
├── .gitignore               Excludes compiled files and IDE settings
└── README.md                This file
```

## Weekly Labs

| Week | Topics |
|------|--------|
| [Week01](Week01) | Hello World, print/escape sequences, variables and data types, type casting, `Math` methods, operators, `Scanner` input |
| [Week02](Week02) | `Scanner` input, minutes-to-hours conversion, arrays with start/stop/step indexing |
| [Week03](Week03) | Classes and objects, constructors, encapsulation (private fields, getters/setters) |
| [Week04](Week04) | Getters/setters, constructors, `Marksheet` menu program with arrays of objects |
| [Week05](Week05) | Objects as parameters, aggregation, composition |
| [Week06](Week06) | `toString()`, association between classes, packages (`Association/`) |
| [Week07](Week07) | Association, aggregation and composition examples, creating a file with `File`, banking system assignment (`Bank`, `Client`, `Account`, `Person`) |
| [Week08](Week08) | Operator precedence, writing a results `Result.csv` with `FileWriter`, reading it back with `Scanner` |

Detailed notes for every week are in [`docs/notes.md`](docs/notes.md).

## Reusable Classes (`src/`)

| Class | Concept shown |
|-------|---------------|
| `Student` | Encapsulation with validated getters/setters |
| `Teacher` | Association with a `Student` |
| `Engine` / `Car` | Composition (`new Car()`) and aggregation (`new Car(engine)`) |
| `Marksheet` | Arrays of data, totals and percentage |
| `TimeConverter` | Static utility methods (minutes to hours) |
| `ArrayStepper` | Array traversal with start, stop and step |
| `Main` | Demo that uses every class |

See [`docs/class_design.md`](docs/class_design.md) for the design of each class.

---

## Requirements

- JDK 17 or newer (the weekly files also run on JDK 21 / 25)
- Apache Maven 3.8+ (only needed for the build and tests)

Full details: [`requirements.txt`](requirements.txt).

## How to Run

### A weekly lab file
```bash
cd Week02
javac Task3.java
java Task3
```
Files that use `package Association;` are run from the folder above the package:
```bash
cd Week06
javac Association/*.java
java Association.Test
```
Week06's `student.java`, `teacher.java` and `test.java` are compiled together:
```bash
javac student.java teacher.java test.java
java test
```

### The demo program
```bash
mvn compile
java -cp target/classes com.hashir.oop.Main
```

## How to Run the Tests

```bash
mvn test
```
The suite contains 23 JUnit 5 tests across 5 test classes
(`TimeConverterTest`, `ArrayStepperTest`, `StudentTest`, `MarksheetTest`,
`CarAndTeacherTest`).

## Using an IDE (IntelliJ IDEA)
Open the repository folder as a Maven project, or open any `WeekNN` folder
and run the `main` method of a task file.

## Notes
- Compiled files (`*.class`, `out/`, `target/`) and IDE files are not stored in
  the repository; see `.gitignore`.
- Each lab file is self-contained so it can be compiled and run on its own.

## Author
Hashir Zahid — [github.com/Hashirzahyd](https://github.com/Hashirzahyd)
