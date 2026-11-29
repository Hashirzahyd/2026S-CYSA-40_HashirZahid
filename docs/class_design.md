# Class Design (`src/com/hashir/oop`)

All classes are in the package `com.hashir.oop`. Behaviour is verified by the
JUnit 5 tests in `tests/com/hashir/oop`.

## Relationships

```
Teacher ───────► Student          (association: Teacher holds a Student reference)
Car ───────────► Engine           (composition via Car(), aggregation via Car(Engine))
Marksheet                         (standalone: subjects + marks arrays)
TimeConverter, ArrayStepper       (static utility classes)
Main                              (demo that uses all of the above)
```

## Classes

### `Student`
- **Fields:** `name`, `age`, `roll` (all private)
- **Rules:** name and roll cannot be blank; age must be positive
  (`IllegalArgumentException` otherwise)
- **Concepts:** encapsulation, constructor, `toString()`
- **Lab source:** Week 3 `encapsulation.java`, Week 4 `task1.java` / `task2.java`

### `Teacher`
- **Field:** `student` (association)
- **Methods:** `getStudent()`, `setStudent()`, `describeStudent()`
- **Lab source:** Week 5 `task1.java`, Week 6 `Association/Teacher.java`

### `Engine`
- Tracks whether it is running: `start()`, `stop()`, `isRunning()`.

### `Car`
- `Car()` creates its own `Engine` → **composition**
- `Car(Engine engine)` uses a supplied engine → **aggregation** (null rejected)
- `drive()` starts the engine and returns `"Car's Driving"`
- **Lab source:** Week 5 `task2.java` and `task3.java`

### `Marksheet`
- **Fields:** roll number, subject names, marks (0–100 per subject)
- **Methods:** `setMarks`, `getMarks`, `getTotal`, `getPercentage`, `display`
- Returns text from `display()` instead of printing, so it can be tested.
- **Lab source:** Week 4 `task3.java`

### `TimeConverter`
- Static methods: `totalHours`, `remainingMinutes`, `decimalHours`, `hourOfDay`
- Rejects negative minutes. **Lab source:** Week 2 `Task3.java`, `Task4.java`

### `ArrayStepper`
- `sliceInclusive(data, start, stop, step)` returns the selected elements;
  `sum(...)` adds them.
- Rejects a step of 0 or less, `start > stop`, and out-of-range indexes.
- **Lab source:** Week 2 `Array_task.java`, `Task5.java`

### `Main`
Runs a short demo that prints output for every class above.

## Design Decisions
- **Validation in setters/constructors** so objects are never in an invalid state.
- **Methods return values** instead of printing, which keeps the logic testable.
- **Utility classes are `final`** with private constructors since they hold only
  static methods.
