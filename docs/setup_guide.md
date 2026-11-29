# Setup Guide

## Requirements
- JDK 17 or newer (check with `java -version` and `javac -version`)
- Apache Maven 3.8+ (check with `mvn -version`) — only for build and tests
- Git (optional, for cloning)

## 1. Get the code
```bash
git clone https://github.com/Hashirzahyd/2026S-CYSA-40_HashirZahid.git
cd 2026S-CYSA-40_HashirZahid
```

## 2. Run a weekly task
```bash
cd Week01
javac Task11.java
java Task11
```
Tasks that ask for input use `Scanner`; type the values in the terminal.

### Special cases
**Packages (`Week06/Association`)**
```bash
cd Week06
javac Association/*.java
java Association.Test
```

**Several files used together (`Week06`)**
```bash
cd Week06
javac student.java teacher.java test.java
java test
```

**Banking assignment (`Week07/Assignment_Lab_7_Tasks`)**

Each task has its own copy of `Person`, `Account`, `Client` and `Bank`, so
compile and run one task at a time:
```bash
cd Week07/Assignment_Lab_7_Tasks
javac Task8.java
java Task8
```

**File handling (`Week08`)**

Run `Task_02` first (it asks for student data and creates `Result.csv`), then
`Task_03` to read the file back:
```bash
cd Week08
javac Task_02.java
java Task_02
javac Task_03.java
java Task_03
```

## 3. Build and test the reusable classes
```bash
mvn test        # compiles src/ and runs all 23 tests
mvn compile     # compile only
java -cp target/classes com.hashir.oop.Main    # run the demo
```

## 4. Open in IntelliJ IDEA
1. **File → Open** and select the repository folder (the `pom.xml` is detected).
2. Wait for Maven to import the project.
3. Right-click `tests` → **Run All Tests**, or right-click a lab file → **Run**.

## Troubleshooting
| Problem | Fix |
|---------|-----|
| `javac` is not recognised | Install a JDK and add its `bin` folder to `PATH` |
| `class X is public, should be declared in a file named X.java` | Make sure the file name matches the public class name |
| `Could not find or load main class` | Run `java` from the folder that contains the compiled `.class` file (or use `-cp`) |
| `package Association does not exist` | Compile and run from the `Week06` folder as shown above |
| Maven cannot download JUnit | Check your internet connection or proxy settings |
