# Source Code (`src/`)

Reusable, documented Java classes in the package `com.hashir.oop`. They turn
the ideas practised in the weekly labs into small classes with input
validation and unit tests.

| File | Purpose |
|------|---------|
| `Student.java` | Encapsulated student with validated fields |
| `Teacher.java` | Association with a `Student` |
| `Engine.java`, `Car.java` | Composition and aggregation |
| `Marksheet.java` | Marks per subject, total and percentage |
| `TimeConverter.java` | Minutes to hours/minutes |
| `ArrayStepper.java` | Array traversal with start, stop and step |
| `Main.java` | Demo using all classes |

## Build and run
```bash
mvn compile
java -cp target/classes com.hashir.oop.Main
```

Design details: [`../docs/class_design.md`](../docs/class_design.md).
Tests: [`../tests`](../tests).
