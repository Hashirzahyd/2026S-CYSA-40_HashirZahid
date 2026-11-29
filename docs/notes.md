# Lab Notes (Week by Week)

Summary of what each weekly lab folder covers. Each task is a separate Java
file that can be compiled and run on its own.

## Week 01 — Java Basics
| File | What it shows |
|------|---------------|
| `HelloWorld.java`, `Task1.java` | First program, `System.out.println` |
| `Task2.java` | Escape sequences: `\n`, `\"`, `\\` |
| `Task3.java` | `double` and `String` variables |
| `Task4.java` | Declaring and reassigning `int` variables |
| `Task5.java`, `Task6.java` | `long` and `char` types, incrementing a value |
| `Task7.java` | Type casting `(int)` and `Integer.parseInt` |
| `Task8.java` | `Math.pow`, integer division vs decimal division |
| `Task9.java` | `Math.sqrt`, `floor`, `ceil`, `abs`, `round` |
| `Task10.java` | Increment and decrement (`++`, `--`) |
| `Task11.java` | Reading a name and age with `Scanner` |

## Week 02 — Input, Arithmetic and Arrays
| File | What it shows |
|------|---------------|
| `Task1.java` | Printing a name |
| `Task2.java` | `Scanner` input of name and roll number |
| `Task3.java`, `Task4.java` | Minutes to hours/minutes using `/` and `%` |
| `Array_task.java`, `Task5.java` | Looping over an array with start, stop and increment |

## Week 03 — Classes and Encapsulation
| File | What it shows |
|------|---------------|
| `Task1.java` | Basic class and `main` |
| `Task2.java` | Nested class and a method returning a value |
| `lab3.java` | Classes with constructors (`hello`, `friends`) |
| `encapsulation.java` | Private fields with getter and setter |
| `test1.java` | Private data accessed through a setter instead of directly |

## Week 04 — Getters, Setters and Constructors
| File | What it shows |
|------|---------------|
| `task1.java` | Class with private fields and getters/setters |
| `task2.java` | Constructor that initialises the fields |
| `task3.java` | Menu-driven `Marksheet` program using an array of objects |

## Week 05 — Object Relationships
| File | What it shows |
|------|---------------|
| `task1.java` | Passing an object (`Students`) to a method of another class |
| `task2.java` | **Aggregation** — `car` receives an existing `engine` |
| `task3.java` | **Composition** — `car` creates its own `engine` |

## Week 06 — toString and Association
| File | What it shows |
|------|---------------|
| `task1.java` | Overriding `toString()` |
| `student.java`, `teacher.java`, `test.java` | A teacher associated with a student |
| `Task4.java` | Association using nested classes |
| `Association/` | The same idea in a package: `Student`, `Teacher`, `Car`, `Brand`, `Test` |

## Week 07 — Relationships, Files and the Banking Assignment
| File | What it shows |
|------|---------------|
| `Task_01.java` | Association: a `library` holds a `book` passed to its constructor |
| `Task_02.java` | Association: a `department` holds a `teacher` |
| `Task_03.java` | Composition: a `house` creates its own `room` |
| `Task_04.java` | Creating a file (`abc.txt`) with `java.io.File` |
| `Assignment_Lab_7_Tasks/Task1.java` – `Task4.java` | Building the banking classes step by step: `Bank`, `Account`, `Client`, `Person` |
| `Assignment_Lab_7_Tasks/Task5.java` – `Task8.java` | Adding constructors, getters/setters, deposit/withdraw, searching, and the full bank demo |

Each assignment task defines its own copies of `Person`, `Account`, `Client`
and `Bank`, so compile them **one file at a time** (not all together).

## Week 08 — Operators and File Handling
| File | What it shows |
|------|---------------|
| `Task_01.java` | Operator precedence in an arithmetic expression |
| `Task_02.java` | Reads student data with `Scanner`, calculates percentage, grade (A–F) and PASS/FAIL, and writes it to `Result.csv` with `FileWriter` |
| `Task_03.java` | Reads `Result.csv` back and prints every line |

Run `Task_02` before `Task_03`, because `Task_03` reads the file that
`Task_02` creates.

## Core OOP Concepts Practised
- **Encapsulation** — private fields with public getters/setters (Weeks 3–4, 7)
- **Constructors** — initialising objects (Weeks 3–4)
- **Association** — one object holds a reference to another (Weeks 5–7)
- **Aggregation vs Composition** — whether the part can live without the whole (Weeks 5, 7)
- **Method overriding** — `toString()` (Week 6)
- **Packages** — `Association` package (Week 6)
- **Collections** — `ArrayList` of clients and accounts (Week 7)
- **File handling** — `File`, `FileWriter`, `Scanner` on files (Weeks 7–8)

## Reusable Version of These Concepts
The classes in `src/com/hashir/oop/` rewrite these ideas with input
validation, documentation and unit tests. See [`class_design.md`](class_design.md).
