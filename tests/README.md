# Tests (`tests/`)

JUnit 5 unit tests for the classes in [`../src`](../src).

| Test class | What it checks |
|------------|----------------|
| `TimeConverterTest` | Hours/minutes split, decimal hours, negative input rejected |
| `ArrayStepperTest` | Start/stop/step slicing, sum, invalid arguments rejected |
| `StudentTest` | Getters, setters, validation, `toString()` |
| `MarksheetTest` | Total, percentage, display text, invalid marks rejected |
| `CarAndTeacherTest` | Composition, aggregation, null rejection, association |

Total: **23 tests**.

## Run
```bash
mvn test
```
Maven compiles `src/` and `tests/` (configured in `pom.xml`) and runs every
test. All tests should pass.
