# Java Mastery Lab

![Java Mastery Lab](./assets/java-mastery-banner.svg)

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk) ![License](https://img.shields.io/badge/license-MIT-blue.svg) ![Lessons](https://img.shields.io/badge/lessons-166-success) ![Examples](https://img.shields.io/badge/examples-runnable-brightgreen)

> **A source-first, textbook-style Java curriculum.** Learn Java by understanding the idea, reading a carefully scoped example, running it, inspecting its output, and completing a practical exercise.

Java Mastery Lab is an independent educational repository. It is inspired by the structured, challenge-oriented learning experience of coding-practice platforms, but it is not affiliated with HackerRank or any other platform.

## What this repository teaches

The curriculum contains **166 numbered lessons**, **13 learning tracks**, and one standalone Java source file for every lesson. It starts with the first `main` method and advances through object-oriented design, the Collections Framework, streams, file and network I/O, concurrency, the JVM, design patterns, and professional engineering practices.

| Learning track | Lessons | Main outcomes |
|---|---:|---|
| [Getting Started and Core Foundations](#getting-started-and-core-foundations) | 10 | Learn how Java source code is structured, compiled, and executed. Build confidence with variables, types, console I/O, and the compiler’s static checks. |
| [Operators, Expressions, and Type Conversions](#operators-expressions-and-type-conversions) | 10 | Understand how values are combined, compared, converted, and represented at the bit level. Learn to reason about precedence, overflow, and correctness. |
| [Control Flow and Program Decisions](#control-flow-and-program-decisions) | 10 | Control execution with conditions, loops, switch expressions, early returns, and pattern matching. Prefer explicit, readable branching over clever expressions. |
| [Methods, Parameters, Scope, and Recursion](#methods-parameters-scope-and-recursion) | 9 | Design reusable operations with clear contracts. Explore overloading, varargs, pass-by-value, recursion, and functional-style parameters. |
| [Arrays, Strings, and Text Processing](#arrays-strings-and-text-processing) | 13 | Work with indexed data, immutable text, builders, regular expressions, wrappers, Unicode, and enums. |
| [Object-Oriented Programming](#object-oriented-programming) | 19 | Model domain concepts with classes, encapsulation, composition, inheritance, polymorphism, interfaces, records, and sealed hierarchies. |
| [Exceptions and Error Handling](#exceptions-and-error-handling) | 8 | Represent failure explicitly, preserve diagnostic information, and manage resources deterministically. |
| [Generics and the Java Collections Framework](#generics-and-the-java-collections-framework) | 17 | Choose collection types based on ordering, uniqueness, lookup behavior, mutability, and performance. Understand type safety and generic variance. |
| [Functional Programming and the Stream API](#functional-programming-and-the-stream-api) | 12 | Use lambdas, functional interfaces, streams, collectors, Optional, and method references to express transformations clearly. |
| [File I/O, Configuration, and HTTP](#file-i-o-configuration-and-http) | 8 | Work with paths, text, bytes, encodings, directory traversal, configuration, and the standard HTTP client. |
| [Concurrency and Multithreading](#concurrency-and-multithreading) | 14 | Reason about visibility, atomicity, task execution, cancellation, concurrent data structures, blocking queues, and Java 21 virtual threads. |
| [Advanced Java, the JVM, and Platform APIs](#advanced-java-the-jvm-and-platform-apis) | 20 | Explore precise arithmetic, date/time, locales, annotations, reflection, class loading, memory, garbage collection, logging, processes, and modules. |
| [Design, Testing, and Professional Engineering](#design-testing-and-professional-engineering) | 16 | Apply principles and patterns to manage change, define boundaries, test behavior, profile performance, and review code professionally. |

## The learning method

A lesson is not just a code snippet. Each chapter contains a concept explanation, a complete source listing, representative output, a common misconception, and a practice task. The source file is kept separately so that it can be compiled and modified without copying code from the README.

```mermaid
flowchart TD
    A[Read the concept] --> B[Inspect the complete Java example]
    B --> C[Run the source file]
    C --> D[Compare actual and expected output]
    D --> E[Explain the behavior in your own words]
    E --> F[Complete the practice task]
    F --> G{Can you solve it without copying?}
    G -- No --> A
    G -- Yes --> H[Continue to the next lesson]
```

The intended outcome is not memorizing syntax. It is learning to explain what the compiler checks, what happens at runtime, where state lives, which guarantees the language provides, and what trade-offs a design choice introduces.

## Table of contents

- [Start here](#start-here)
- [Compile and run](#compile-and-run)
- [How the Java program executes](#how-a-java-program-executes)
- [Curriculum map](#curriculum-map)
- [Complete lessons](#complete-lessons)
- [Suggested study plan](#suggested-study-plan)
- [Repository structure](#repository-structure)
- [Learning outcomes](#learning-outcomes)
- [Version and compatibility policy](#version-and-compatibility-policy)
- [Contributing](#contributing)

## Start here

### Prerequisites

- JDK 21 (a full JDK, not only a JRE).
- A terminal and a text editor or Java-capable IDE.
- Python 3 is needed only by the convenience script that derives a class name from a lesson slug.
- Maven 3.9+ is optional for the complete project lifecycle; direct `javac` compilation is also supported.

Verify the installed toolchain:

```bash
java --version
javac --version
mvn --version
```

### Recommended first steps

1. Read Lessons 001–010 and type the examples yourself rather than only reading them.
2. Run each example from its source file using the script below.
3. Change one thing at a time and predict the result before running it.
4. Complete the practice prompt. Keep your solution in a separate scratch file or branch.
5. Revisit earlier examples when a later concept depends on them.

## Compile and run

### Run one lesson

The helper script compiles the requested Java file into a local `.build` directory and launches its fully qualified class name:

```bash
./scripts/run-example.sh foundation/hello-world
./scripts/run-example.sh oop/interfaces
./scripts/run-example.sh functional/stream-pipeline
./scripts/run-example.sh concurrency/virtual-threads
```

The argument is always `<group>/<lesson-slug>`. The lesson source and package are shown in each chapter.

### Compile every example

```bash
./scripts/verify.sh
```

This compiles all lesson classes with `javac --release 21`. The examples use only JDK APIs; the local HTTP-server lesson additionally resolves the JDK `jdk.httpserver` module.

### Maven lifecycle

```bash
mvn clean compile
mvn test
mvn verify
mvn package
```

The Maven build pins the compiler plugin and Java release. No third-party runtime dependencies are required by the lesson examples.

### Run an example from an IDE

Import the root directory as a Maven project or open it as a Java project. Every lesson has its own public class and `main` method. Open the corresponding file under `src/main/java/com/javamasters/`, then run that class. Since examples are deliberately small, a learner can put breakpoints on each statement and inspect local variables.

## How a Java program executes

Java source is not executed directly by the JVM. The compiler checks the source and emits class-file bytecode. The JVM loads and verifies classes, links dependencies, initializes types, and executes bytecode. Hot code may be compiled by the JIT compiler to optimized machine code.

```mermaid
flowchart LR
    A[.java source] --> B[javac compiler]
    B --> C[.class bytecode]
    C --> D[Class loader]
    D --> E[Bytecode verification and linking]
    E --> F[JVM execution]
    F --> G[Interpreter and JIT compilation]
    G --> H[Operating system and hardware]
```

A simplified project build looks like this:

```mermaid
flowchart TD
    A[Developer changes source] --> B[Compile]
    B --> C{Compilation succeeds?}
    C -- No --> D[Read compiler diagnostic and fix source]
    D --> B
    C -- Yes --> E[Run focused lesson]
    E --> F[Check behavior and edge cases]
    F --> G[Run full verification]
    G --> H[Commit the change]
```

## Curriculum map

The roadmap below shows the progression from syntax to professional engineering. Chapters are numbered in a stable sequence so they can be referenced in study notes and code reviews.

```mermaid
flowchart TD
    A[01 Foundations] --> B[02 Expressions and Operators]
    B --> C[03 Control Flow]
    C --> D[04 Methods]
    D --> E[05 Arrays and Text]
    E --> F[06 Object-Oriented Programming]
    F --> G[07 Exceptions]
    G --> H[08 Generics and Collections]
    H --> I[09 Functional Java and Streams]
    I --> J[10 I/O and HTTP]
    J --> K[11 Concurrency]
    K --> L[12 JVM and Advanced APIs]
    L --> M[13 Design and Engineering]
```

### Curriculum at a glance

| Track | Lesson range | Core subjects |
|---|---|---|
| Getting Started and Core Foundations | 001–010 | Learn how Java source code is structured, compiled, and executed. Build confidence with variables, types, console I/O, and the compiler’s static checks. |
| Operators, Expressions, and Type Conversions | 011–020 | Understand how values are combined, compared, converted, and represented at the bit level. Learn to reason about precedence, overflow, and correctness. |
| Control Flow and Program Decisions | 021–030 | Control execution with conditions, loops, switch expressions, early returns, and pattern matching. Prefer explicit, readable branching over clever expressions. |
| Methods, Parameters, Scope, and Recursion | 031–039 | Design reusable operations with clear contracts. Explore overloading, varargs, pass-by-value, recursion, and functional-style parameters. |
| Arrays, Strings, and Text Processing | 040–052 | Work with indexed data, immutable text, builders, regular expressions, wrappers, Unicode, and enums. |
| Object-Oriented Programming | 053–071 | Model domain concepts with classes, encapsulation, composition, inheritance, polymorphism, interfaces, records, and sealed hierarchies. |
| Exceptions and Error Handling | 072–079 | Represent failure explicitly, preserve diagnostic information, and manage resources deterministically. |
| Generics and the Java Collections Framework | 080–096 | Choose collection types based on ordering, uniqueness, lookup behavior, mutability, and performance. Understand type safety and generic variance. |
| Functional Programming and the Stream API | 097–108 | Use lambdas, functional interfaces, streams, collectors, Optional, and method references to express transformations clearly. |
| File I/O, Configuration, and HTTP | 109–116 | Work with paths, text, bytes, encodings, directory traversal, configuration, and the standard HTTP client. |
| Concurrency and Multithreading | 117–130 | Reason about visibility, atomicity, task execution, cancellation, concurrent data structures, blocking queues, and Java 21 virtual threads. |
| Advanced Java, the JVM, and Platform APIs | 131–150 | Explore precise arithmetic, date/time, locales, annotations, reflection, class loading, memory, garbage collection, logging, processes, and modules. |
| Design, Testing, and Professional Engineering | 151–166 | Apply principles and patterns to manage change, define boundaries, test behavior, profile performance, and review code professionally. |

## Complete lessons

> **Reading convention:** The “What you learn” paragraph explains the mental model. “Source” links to the standalone `.java` file and the listing is repeated here so this document remains self-contained. Output is deterministic unless explicitly marked otherwise. Interactive and environment-dependent examples are identified.

## Getting Started and Core Foundations

Learn how Java source code is structured, compiled, and executed. Build confidence with variables, types, console I/O, and the compiler’s static checks.

**Track size:** 10 lessons · **Lessons:** 001–010

### Lesson 001: Hello, World!

**What you learn**

A Java application is compiled into bytecode and executed by the JVM. The conventional entry point is `public static void main(String[] args)`. Start by identifying the class, method, statement, and output operation before introducing more syntax.

**Source file:** [`src/main/java/com/javamasters/foundation/HelloWorld.java`](src/main/java/com/javamasters/foundation/HelloWorld.java)  
**Class:** `HelloWorld` · **Package:** `com.javamasters.foundation`

**Complete example**

```java
package com.javamasters.foundation;

/**
 * Lesson 001: Hello, World!.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/hello-world
 */
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
        System.out.println("Welcome to Java Mastery Lab.");
    }
}
```

**Representative output**

```text
Hello, Java!
Welcome to Java Mastery Lab.
```

**Common mistake / instructor note**

Java is case-sensitive. `System`, `out`, and `println` must be capitalized exactly.

**Practice task**

Change the greeting and print the Java runtime version.

**Mastery check**

Without looking at the source, explain the key rule behind **Hello, World!**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 002: Source Files, Packages, and Classes

**What you learn**

A compilation unit contains a package declaration, imports, and type declarations. A public top-level class is stored in a matching `.java` file. Package names organize types and normally correspond to directory paths. Static `main` can be called before an application object exists.

**Source file:** [`src/main/java/com/javamasters/foundation/SourceStructure.java`](src/main/java/com/javamasters/foundation/SourceStructure.java)  
**Class:** `SourceStructure` · **Package:** `com.javamasters.foundation`

**Complete example**

```java
package com.javamasters.foundation;

/**
 * Lesson 002: Source Files, Packages, and Classes.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/source-structure
 */
public class SourceStructure {
    public static void main(String[] args) {
        System.out.println("Class: " + SourceStructure.class.getSimpleName());
        System.out.println("Package: " + SourceStructure.class.getPackageName());
    }
}
```

**Representative output**

```text
Class: SourceStructure
Package: com.javamasters.foundation
```

**Common mistake / instructor note**

The file name, public class name, and package path must agree. A package declaration does not create directories for you.

**Practice task**

Create a second class in the same package and call a public static method from it.

**Mastery check**

Without looking at the source, explain the key rule behind **Source Files, Packages, and Classes**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 003: Comments and Javadoc

**What you learn**

Comments explain intent, constraints, and decisions that are not obvious from the code. Java supports line comments, block comments, and documentation comments. Javadoc comments can be turned into browsable API documentation. Strong comments explain *why*; code and names should explain *what*.

**Source file:** [`src/main/java/com/javamasters/foundation/CommentsJavadoc.java`](src/main/java/com/javamasters/foundation/CommentsJavadoc.java)  
**Class:** `CommentsJavadoc` · **Package:** `com.javamasters.foundation`

**Complete example**

```java
package com.javamasters.foundation;

/**
 * Lesson 003: Comments and Javadoc.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/comments-javadoc
 */
public class CommentsJavadoc {
    public static void main(String[] args) {
        // A line comment explains a nearby decision.
        int retryLimit = 3;
        /* A block comment can span multiple lines. */
        System.out.println("Retry limit: " + retryLimit);
    }
}
```

**Representative output**

```text
Retry limit: 3
```

**Common mistake / instructor note**

Commented-out code becomes stale. Prefer version control for history and comments for rationale or non-obvious invariants.

**Practice task**

Add Javadoc to a method that calculates a discounted price, documenting parameters and return value.

**Mastery check**

Without looking at the source, explain the key rule behind **Comments and Javadoc**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 004: Variables and Assignment

**What you learn**

A variable has a name, type, and scope. Java is statically typed: the compiler checks type compatibility before the program runs. Local variables must be definitely assigned before use. Assignment stores a new value, unless the variable is declared `final`.

**Source file:** [`src/main/java/com/javamasters/foundation/VariablesAssignment.java`](src/main/java/com/javamasters/foundation/VariablesAssignment.java)  
**Class:** `VariablesAssignment` · **Package:** `com.javamasters.foundation`

**Complete example**

```java
package com.javamasters.foundation;

/**
 * Lesson 004: Variables and Assignment.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/variables-assignment
 */
public class VariablesAssignment {
    public static void main(String[] args) {
        int itemCount = 4;
        itemCount = itemCount + 3;
        String category = "Books";
        System.out.println(category + ": " + itemCount);
    }
}
```

**Representative output**

```text
Books: 7
```

**Common mistake / instructor note**

A local variable declared without an initializer has no usable default value. Fields have defaults, but explicit initialization communicates intent.

**Practice task**

Declare quantity and unit-price variables, calculate a total, then change the quantity and recalculate.

**Mastery check**

Without looking at the source, explain the key rule behind **Variables and Assignment**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 005: Primitive Data Types

**What you learn**

Java has eight primitive types: `byte`, `short`, `int`, `long`, `float`, `double`, `char`, and `boolean`. They differ in range, precision, and representation. `char` is a UTF-16 code unit, not necessarily a complete visible character. Select a type based on the domain range and precision.

**Source file:** [`src/main/java/com/javamasters/foundation/PrimitiveTypes.java`](src/main/java/com/javamasters/foundation/PrimitiveTypes.java)  
**Class:** `PrimitiveTypes` · **Package:** `com.javamasters.foundation`

**Complete example**

```java
package com.javamasters.foundation;

/**
 * Lesson 005: Primitive Data Types.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/primitive-types
 */
public class PrimitiveTypes {
    public static void main(String[] args) {
        byte level = 5;
        short room = 120;
        int population = 850_000;
        long distance = 12_500_000_000L;
        float ratio = 0.75F;
        double temperature = 21.625;
        char grade = 'A';
        boolean active = true;
        System.out.printf("%d %d %d %d %.2f %.3f %c %b%n", level, room, population, distance, ratio, temperature, grade, active);
    }
}
```

**Representative output**

```text
5 120 850000 12500000000 0.75 21.625 A true
```

**Common mistake / instructor note**

Integer literals are `int` by default (`L` marks a long); floating-point literals are `double` by default (`F` marks a float).

**Practice task**

Choose types for a counter, nanometre distance, percentage, grade, and enabled flag. Explain the trade-offs.

**Mastery check**

Without looking at the source, explain the key rule behind **Primitive Data Types**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 006: Reference Types and Object References

**What you learn**

Primitive variables hold primitive values. Reference variables hold references to objects or `null`. Assigning one reference to another copies the reference, not the object, so both variables can observe the same object’s mutations. This is essential for understanding aliasing, method parameters, collections, and object lifetime.

**Source file:** [`src/main/java/com/javamasters/foundation/ReferenceTypes.java`](src/main/java/com/javamasters/foundation/ReferenceTypes.java)  
**Class:** `ReferenceTypes` · **Package:** `com.javamasters.foundation`

**Complete example**

```java
package com.javamasters.foundation;

/**
 * Lesson 006: Reference Types and Object References.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/reference-types
 */
public class ReferenceTypes {
    public static void main(String[] args) {
        StringBuilder first = new StringBuilder("Java");
        StringBuilder second = first;
        second.append(" mastery");
        System.out.println(first);
        System.out.println(first == second);
    }
}
```

**Representative output**

```text
Java mastery
true
```

**Common mistake / instructor note**

`==` compares object identity. Use `equals` (or `Objects.equals` for null-safe comparison) when comparing logical values.

**Practice task**

Create two references to one mutable list, mutate through one reference, and observe through the other.

**Mastery check**

Without looking at the source, explain the key rule behind **Reference Types and Object References**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 007: Local Variable Type Inference with var

**What you learn**

Since Java 10, `var` lets the compiler infer the type of a local variable from its initializer. Java remains statically typed: the inferred type is fixed at compile time. Use `var` when the right-hand side makes the type obvious; avoid it when it hides important information.

**Source file:** [`src/main/java/com/javamasters/foundation/VarTypeInference.java`](src/main/java/com/javamasters/foundation/VarTypeInference.java)  
**Class:** `VarTypeInference` · **Package:** `com.javamasters.foundation`

**Complete example**

```java
package com.javamasters.foundation;

/**
 * Lesson 007: Local Variable Type Inference with var.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/var-type-inference
 */
public class VarTypeInference {
    public static void main(String[] args) {
        var language = "Java";
        var versions = java.util.List.of(17, 21, 25);
        System.out.println(language.toUpperCase());
        System.out.println(versions.get(1));
    }
}
```

**Representative output**

```text
JAVA
21
```

**Common mistake / instructor note**

`var` requires an initializer and is limited to local variables. It cannot be used as a field, parameter, or method return type.

**Practice task**

Rewrite a method with explicit types and with `var`; decide which version is easier to understand.

**Mastery check**

Without looking at the source, explain the key rule behind **Local Variable Type Inference with var**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 008: final and Constants

**What you learn**

`final` prevents reassignment after initialization. For an object reference, it prevents the reference from pointing elsewhere; it does not make the object immutable. Constants are commonly declared `static final` and named in uppercase with underscores. Environment-specific settings belong in configuration, not source constants.

**Source file:** [`src/main/java/com/javamasters/foundation/FinalConstants.java`](src/main/java/com/javamasters/foundation/FinalConstants.java)  
**Class:** `FinalConstants` · **Package:** `com.javamasters.foundation`

**Complete example**

```java
package com.javamasters.foundation;

/**
 * Lesson 008: final and Constants.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/final-constants
 */
public class FinalConstants {
    public static void main(String[] args) {
        final int MAX_ATTEMPTS = 4;
        final StringBuilder label = new StringBuilder("Order");
        label.append(" #42");
        System.out.println(MAX_ATTEMPTS);
        System.out.println(label);
    }
}
```

**Representative output**

```text
4
Order #42
```

**Common mistake / instructor note**

`final` is not deep immutability. A referenced object can still be mutable.

**Practice task**

Create a `static final` tax-rate constant and use it in a calculation method.

**Mastery check**

Without looking at the source, explain the key rule behind **final and Constants**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 009: Console Input with Scanner

**What you learn**

`Scanner` tokenizes input and converts tokens into primitive values or strings. It is convenient for small command-line programs. Validate user input rather than assuming it is correct. Mixing `nextInt()` and `nextLine()` requires care because token methods leave the line separator pending.

**Source file:** [`src/main/java/com/javamasters/foundation/ScannerInput.java`](src/main/java/com/javamasters/foundation/ScannerInput.java)  
**Class:** `ScannerInput` · **Package:** `com.javamasters.foundation`

**Complete example**

```java
package com.javamasters.foundation;

/**
 * Lesson 009: Console Input with Scanner.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/scanner-input
 */
public class ScannerInput {
    public static void main(String[] args) {
        try (var scanner = new java.util.Scanner(System.in)) {
            System.out.print("Enter your age: ");
            int age = scanner.nextInt();
            System.out.println("Next year: " + (age + 1));
        }
    }
}
```

**Representative output**

```text
Interactive: enter 29
Next year: 30
```

**Common mistake / instructor note**

Malformed input can throw `InputMismatchException`. Real programs validate ranges and recover gracefully.

**Practice task**

Read a product name and quantity; reject a quantity below one.

**Mastery check**

Without looking at the source, explain the key rule behind **Console Input with Scanner**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 010: Console Output and Formatting

**What you learn**

`print`, `println`, and `printf` provide different console-output behaviors. Format specifiers control alignment and numeric precision: `%s` for strings, `%d` for integers, `%f` for floating-point values, and `%n` for a line separator. Formatting changes presentation, not the underlying value.

**Source file:** [`src/main/java/com/javamasters/foundation/ConsoleFormatting.java`](src/main/java/com/javamasters/foundation/ConsoleFormatting.java)  
**Class:** `ConsoleFormatting` · **Package:** `com.javamasters.foundation`

**Complete example**

```java
package com.javamasters.foundation;

/**
 * Lesson 010: Console Output and Formatting.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/console-formatting
 */
public class ConsoleFormatting {
    public static void main(String[] args) {
        String product = "Keyboard";
        int quantity = 3;
        double unitPrice = 49.9;
        System.out.printf("%-12s | %2d | %8.2f%n", product, quantity, unitPrice);
        System.out.printf("Total: %.2f%n", quantity * unitPrice);
    }
}
```

**Representative output**

```text
Keyboard     |  3 |    49.90
Total: 149.70
```

**Common mistake / instructor note**

A format specifier must match the supplied argument type.

**Practice task**

Print an aligned receipt with product, quantity, unit price, and line total.

**Mastery check**

Without looking at the source, explain the key rule behind **Console Output and Formatting**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

## Operators, Expressions, and Type Conversions

Understand how values are combined, compared, converted, and represented at the bit level. Learn to reason about precedence, overflow, and correctness.

**Track size:** 10 lessons · **Lessons:** 011–020

### Lesson 011: Arithmetic Operators

**What you learn**

Arithmetic operators perform addition, subtraction, multiplication, division, and remainder. Operand types matter: integer division discards the fractional part. Remainder is useful for divisibility and cyclic calculations. Use parentheses to communicate the intended grouping.

**Source file:** [`src/main/java/com/javamasters/operators/Arithmetic.java`](src/main/java/com/javamasters/operators/Arithmetic.java)  
**Class:** `Arithmetic` · **Package:** `com.javamasters.operators`

**Complete example**

```java
package com.javamasters.operators;

/**
 * Lesson 011: Arithmetic Operators.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh operators/arithmetic
 */
public class Arithmetic {
    public static void main(String[] args) {
        int a = 17, b = 5;
        System.out.println(a + b);
        System.out.println(a / b);
        System.out.println(a % b);
        System.out.println(17.0 / 5);
    }
}
```

**Representative output**

```text
22
3
2
3.4
```

**Common mistake / instructor note**

`17 / 5` is integer division because both operands are integers. Casting the result afterward cannot restore a discarded fraction.

**Practice task**

Convert seconds into hours, minutes, and seconds using division and remainder.

**Mastery check**

Without looking at the source, explain the key rule behind **Arithmetic Operators**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 012: Assignment and Compound Assignment

**What you learn**

Operators such as `+=`, `-=`, and `*=` combine an operation with assignment. Prefix and postfix increment both change a variable by one, but the value produced by the expression differs. Prefer clear, separate statements over dense expressions with multiple side effects.

**Source file:** [`src/main/java/com/javamasters/operators/CompoundAssignment.java`](src/main/java/com/javamasters/operators/CompoundAssignment.java)  
**Class:** `CompoundAssignment` · **Package:** `com.javamasters.operators`

**Complete example**

```java
package com.javamasters.operators;

/**
 * Lesson 012: Assignment and Compound Assignment.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh operators/compound-assignment
 */
public class CompoundAssignment {
    public static void main(String[] args) {
        int score = 10;
        score += 5;
        score *= 2;
        int before = score++;
        int after = ++score;
        System.out.println("score=" + score);
        System.out.println("before=" + before + ", after=" + after);
    }
}
```

**Representative output**

```text
score=33
before=30, after=33
```

**Common mistake / instructor note**

Avoid combining several increments in one expression; it is difficult to trace and review.

**Practice task**

Trace `x++`, `++x`, and `x += 1` by hand, then confirm with a program.

**Mastery check**

Without looking at the source, explain the key rule behind **Assignment and Compound Assignment**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 013: Comparison Operators

**What you learn**

Comparison operators return a boolean. Numeric primitives use `==`, `!=`, `<`, `>`, `<=`, and `>=`. For objects, `==` compares identity while `equals` usually compares logical value. Comparison results commonly drive branching, filtering, and validation.

**Source file:** [`src/main/java/com/javamasters/operators/Comparison.java`](src/main/java/com/javamasters/operators/Comparison.java)  
**Class:** `Comparison` · **Package:** `com.javamasters.operators`

**Complete example**

```java
package com.javamasters.operators;

/**
 * Lesson 013: Comparison Operators.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh operators/comparison
 */
public class Comparison {
    public static void main(String[] args) {
        int requested = 12, available = 15;
        System.out.println(requested <= available);
        System.out.println(requested == available);
        System.out.println("java".equals("java"));
    }
}
```

**Representative output**

```text
true
false
true
```

**Common mistake / instructor note**

Do not compare strings with `==` when comparing text. Use `Objects.equals(a, b)` when either reference may be null.

**Practice task**

Compare dates, prices, and usernames using the right value-comparison mechanism.

**Mastery check**

Without looking at the source, explain the key rule behind **Comparison Operators**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 014: Boolean Logic and Short-Circuit Evaluation

**What you learn**

`&&` and `||` combine boolean expressions and short-circuit: the right operand is evaluated only when needed. Boolean `&` and `|` evaluate both operands. Short-circuiting is important when the second expression dereferences a reference or performs an operation that is only safe after a prior check.

**Source file:** [`src/main/java/com/javamasters/operators/LogicalShortCircuit.java`](src/main/java/com/javamasters/operators/LogicalShortCircuit.java)  
**Class:** `LogicalShortCircuit` · **Package:** `com.javamasters.operators`

**Complete example**

```java
package com.javamasters.operators;

/**
 * Lesson 014: Boolean Logic and Short-Circuit Evaluation.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh operators/logical-short-circuit
 */
public class LogicalShortCircuit {
    public static void main(String[] args) {
        String value = null;
        boolean hasText = value != null && !value.isBlank();
        boolean isWeekend = false;
        System.out.println(hasText);
        System.out.println(isWeekend || hasText);
    }
}
```

**Representative output**

```text
false
false
```

**Common mistake / instructor note**

A null check on the left side of `&&` can protect a dereference on the right. Reversing the order may cause a NullPointerException.

**Practice task**

Validate that a username is non-null, non-blank, and at least five characters long.

**Mastery check**

Without looking at the source, explain the key rule behind **Boolean Logic and Short-Circuit Evaluation**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 015: Operator Precedence and Parentheses

**What you learn**

Java defines precedence rules for grouping expressions. Multiplication binds more tightly than addition, and comparisons are evaluated before logical conjunction. Precedence is deterministic, but relying on readers to remember every rule hurts readability. Parentheses communicate intent and prevent mistakes.

**Source file:** [`src/main/java/com/javamasters/operators/Precedence.java`](src/main/java/com/javamasters/operators/Precedence.java)  
**Class:** `Precedence` · **Package:** `com.javamasters.operators`

**Complete example**

```java
package com.javamasters.operators;

/**
 * Lesson 015: Operator Precedence and Parentheses.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh operators/precedence
 */
public class Precedence {
    public static void main(String[] args) {
        int first = 2 + 3 * 4;
        int second = (2 + 3) * 4;
        boolean allowed = first > 10 && second == 20;
        System.out.println(first);
        System.out.println(second);
        System.out.println(allowed);
    }
}
```

**Representative output**

```text
14
20
true
```

**Common mistake / instructor note**

Parentheses are not a performance issue. Use them when arithmetic, comparisons, and boolean logic are combined.

**Practice task**

Add explicit grouping to a complex eligibility expression and explain each group.

**Mastery check**

Without looking at the source, explain the key rule behind **Operator Precedence and Parentheses**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 016: Type Conversion and Casting

**What you learn**

Widening conversions move a value into a type with a broader range. Narrowing conversions require an explicit cast and may lose information. Numeric promotion also occurs inside expressions. Conversions should be intentional when values cross API, persistence, or financial boundaries.

**Source file:** [`src/main/java/com/javamasters/operators/Casting.java`](src/main/java/com/javamasters/operators/Casting.java)  
**Class:** `Casting` · **Package:** `com.javamasters.operators`

**Complete example**

```java
package com.javamasters.operators;

/**
 * Lesson 016: Type Conversion and Casting.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh operators/casting
 */
public class Casting {
    public static void main(String[] args) {
        int count = 42;
        long totalCount = count;
        double ratio = totalCount / 10.0;
        double measurement = 19.87;
        int wholePart = (int) measurement;
        System.out.println(totalCount + ", " + ratio + ", " + wholePart);
    }
}
```

**Representative output**

```text
42, 4.2, 19
```

**Common mistake / instructor note**

Casting a floating-point value to an integer truncates toward zero; it does not round to the nearest integer.

**Practice task**

Compare truncation, floor, ceiling, and rounding for positive and negative measurements.

**Mastery check**

Without looking at the source, explain the key rule behind **Type Conversion and Casting**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 017: Integer Overflow

**What you learn**

Primitive integer arithmetic has a fixed-width representation. An `int` overflow wraps around instead of automatically throwing an exception. Use `Math.addExact`, `multiplyExact`, or a wider type when overflow would violate a business invariant.

**Source file:** [`src/main/java/com/javamasters/operators/IntegerOverflow.java`](src/main/java/com/javamasters/operators/IntegerOverflow.java)  
**Class:** `IntegerOverflow` · **Package:** `com.javamasters.operators`

**Complete example**

```java
package com.javamasters.operators;

/**
 * Lesson 017: Integer Overflow.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh operators/integer-overflow
 */
public class IntegerOverflow {
    public static void main(String[] args) {
        int maximum = Integer.MAX_VALUE;
        System.out.println(maximum + 1);
        try {
            System.out.println(Math.addExact(maximum, 1));
        } catch (ArithmeticException error) {
            System.out.println("Overflow detected");
        }
    }
}
```

**Representative output**

```text
-2147483648
Overflow detected
```

**Common mistake / instructor note**

Never assume primitive integer arithmetic checks overflow. Inventory, money, and identifier calculations need an explicit range policy.

**Practice task**

Multiply two integers safely and return a meaningful error if the result overflows.

**Mastery check**

Without looking at the source, explain the key rule behind **Integer Overflow**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 018: Bitwise Operators and Masks

**What you learn**

Bitwise operators work on binary representations: `&`, `|`, `^`, `~`, `<<`, `>>`, and `>>>`. They are useful for flags, masks, protocol fields, and low-level algorithms. For ordinary business rules, boolean operators are clearer.

**Source file:** [`src/main/java/com/javamasters/operators/Bitwise.java`](src/main/java/com/javamasters/operators/Bitwise.java)  
**Class:** `Bitwise` · **Package:** `com.javamasters.operators`

**Complete example**

```java
package com.javamasters.operators;

/**
 * Lesson 018: Bitwise Operators and Masks.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh operators/bitwise
 */
public class Bitwise {
    public static void main(String[] args) {
        int read = 1 << 0;
        int write = 1 << 1;
        int execute = 1 << 2;
        int permissions = read | write;
        System.out.println((permissions & read) != 0);
        System.out.println((permissions & execute) != 0);
    }
}
```

**Representative output**

```text
true
false
```

**Common mistake / instructor note**

Bitwise and boolean operations are easy to confuse. Name masks and use parentheses around bit tests.

**Practice task**

Represent READ, WRITE, and DELETE permissions as bit flags with grant, revoke, and check operations.

**Mastery check**

Without looking at the source, explain the key rule behind **Bitwise Operators and Masks**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 019: Ternary Conditional Operator

**What you learn**

The conditional operator `condition ? a : b` selects one of two expressions and returns a value. It is useful for small choices. Nested ternaries quickly become difficult to read; use `if/else` for multiple branches or side effects.

**Source file:** [`src/main/java/com/javamasters/operators/Ternary.java`](src/main/java/com/javamasters/operators/Ternary.java)  
**Class:** `Ternary` · **Package:** `com.javamasters.operators`

**Complete example**

```java
package com.javamasters.operators;

/**
 * Lesson 019: Ternary Conditional Operator.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh operators/ternary
 */
public class Ternary {
    public static void main(String[] args) {
        int temperature = 8;
        String message = temperature < 0 ? "freezing"
                : temperature < 15 ? "cold" : "mild";
        System.out.println(message);
    }
}
```

**Representative output**

```text
cold
```

**Common mistake / instructor note**

Do not hide method calls with side effects or deep decision trees inside ternary expressions.

**Practice task**

Rewrite a simple `if/else` as a ternary, then refactor it back when the rule becomes complex.

**Mastery check**

Without looking at the source, explain the key rule behind **Ternary Conditional Operator**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 020: String Concatenation

**What you learn**

The `+` operator concatenates when either operand is a String. Java converts the other operand to text. Parentheses matter when arithmetic and concatenation appear together. For repeated modifications in loops, use `StringBuilder` to avoid intermediate strings.

**Source file:** [`src/main/java/com/javamasters/operators/StringConcatenation.java`](src/main/java/com/javamasters/operators/StringConcatenation.java)  
**Class:** `StringConcatenation` · **Package:** `com.javamasters.operators`

**Complete example**

```java
package com.javamasters.operators;

/**
 * Lesson 020: String Concatenation.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh operators/string-concatenation
 */
public class StringConcatenation {
    public static void main(String[] args) {
        int version = 21;
        System.out.println("Java " + version);
        System.out.println("Result: " + (4 + 5));
        System.out.println("4" + 5 + 6);
    }
}
```

**Representative output**

```text
Java 21
Result: 9
456
```

**Common mistake / instructor note**

`"4" + 5 + 6` is evaluated left-to-right as string concatenation. Add parentheses for numeric addition.

**Practice task**

Generate a sentence containing a name, lesson count, and completion percentage.

**Mastery check**

Without looking at the source, explain the key rule behind **String Concatenation**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

## Control Flow and Program Decisions

Control execution with conditions, loops, switch expressions, early returns, and pattern matching. Prefer explicit, readable branching over clever expressions.

**Track size:** 10 lessons · **Lessons:** 021–030

### Lesson 021: if / else Decision Making

**What you learn**

An `if` block executes when its boolean condition is true. `else if` creates an ordered decision chain and `else` is the fallback. The first matching branch wins. Extract a named boolean or method when a condition becomes difficult to understand.

**Source file:** [`src/main/java/com/javamasters/controlflow/IfElse.java`](src/main/java/com/javamasters/controlflow/IfElse.java)  
**Class:** `IfElse` · **Package:** `com.javamasters.controlflow`

**Complete example**

```java
package com.javamasters.controlflow;

/**
 * Lesson 021: if / else Decision Making.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/if-else
 */
public class IfElse {
    public static void main(String[] args) {
        int score = 86;
        if (score >= 90) System.out.println("A");
        else if (score >= 80) System.out.println("B");
        else if (score >= 70) System.out.println("C");
        else System.out.println("Needs improvement");
    }
}
```

**Representative output**

```text
B
```

**Common mistake / instructor note**

Order matters: the first matching branch wins. Validate ranges before applying a rule if out-of-range values are invalid.

**Practice task**

Write a shipping-cost decision based on order total and delivery region.

**Mastery check**

Without looking at the source, explain the key rule behind **if / else Decision Making**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 022: switch Statement

**What you learn**

A traditional `switch` selects a branch using one expression. It supports `case`, `break`, and `default`. Without a terminating statement, execution may fall through into another case. This behavior can be intentional, but accidental fall-through is a common bug.

**Source file:** [`src/main/java/com/javamasters/controlflow/SwitchStatement.java`](src/main/java/com/javamasters/controlflow/SwitchStatement.java)  
**Class:** `SwitchStatement` · **Package:** `com.javamasters.controlflow`

**Complete example**

```java
package com.javamasters.controlflow;

/**
 * Lesson 022: switch Statement.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/switch-statement
 */
public class SwitchStatement {
    public static void main(String[] args) {
        int day = 3;
        switch (day) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            default: System.out.println("Other day");
        }
    }
}
```

**Representative output**

```text
Wednesday
```

**Common mistake / instructor note**

Missing `break` can cause fall-through. Arrow labels and switch expressions reduce this risk.

**Practice task**

Implement a menu with list, create, delete, and invalid-choice options.

**Mastery check**

Without looking at the source, explain the key rule behind **switch Statement**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 023: switch Expressions

**What you learn**

A switch expression produces a value and can be assigned directly. Arrow labels prevent fall-through. A multi-statement branch can use `yield` to return a value. Switch expressions encourage exhaustive handling and make simple mappings concise.

**Source file:** [`src/main/java/com/javamasters/controlflow/SwitchExpression.java`](src/main/java/com/javamasters/controlflow/SwitchExpression.java)  
**Class:** `SwitchExpression` · **Package:** `com.javamasters.controlflow`

**Complete example**

```java
package com.javamasters.controlflow;

/**
 * Lesson 023: switch Expressions.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/switch-expression
 */
public class SwitchExpression {
    public static void main(String[] args) {
        int month = 2;
        int days = switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> 28;
            default -> throw new IllegalArgumentException("Invalid month");
        };
        System.out.println(days);
    }
}
```

**Representative output**

```text
28
```

**Common mistake / instructor note**

Every possible path in a switch expression must produce a value or throw. Decide how invalid and future values should be handled.

**Practice task**

Convert an order status into a customer-facing description using a switch expression.

**Mastery check**

Without looking at the source, explain the key rule behind **switch Expressions**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 024: for Loop

**What you learn**

A traditional `for` loop groups initialization, continuation condition, and update expression. It is useful when the number of iterations is known or an index is needed. Make the termination condition and update easy to inspect.

**Source file:** [`src/main/java/com/javamasters/controlflow/ForLoop.java`](src/main/java/com/javamasters/controlflow/ForLoop.java)  
**Class:** `ForLoop` · **Package:** `com.javamasters.controlflow`

**Complete example**

```java
package com.javamasters.controlflow;

/**
 * Lesson 024: for Loop.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/for-loop
 */
public class ForLoop {
    public static void main(String[] args) {
        int sum = 0;
        for (int number = 1; number <= 5; number++) sum += number;
        System.out.println("Sum: " + sum);
    }
}
```

**Representative output**

```text
Sum: 15
```

**Common mistake / instructor note**

Off-by-one errors often come from confusing `<` with `<=`. Check the first and last iteration explicitly.

**Practice task**

Calculate the sum of all even integers between 1 and 100, inclusive.

**Mastery check**

Without looking at the source, explain the key rule behind **for Loop**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 025: while Loop

**What you learn**

A `while` loop repeats while its condition remains true. It is appropriate when the number of iterations is not known in advance, such as reading until a condition is met. The condition is evaluated before each iteration, so the body may run zero times.

**Source file:** [`src/main/java/com/javamasters/controlflow/WhileLoop.java`](src/main/java/com/javamasters/controlflow/WhileLoop.java)  
**Class:** `WhileLoop` · **Package:** `com.javamasters.controlflow`

**Complete example**

```java
package com.javamasters.controlflow;

/**
 * Lesson 025: while Loop.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/while-loop
 */
public class WhileLoop {
    public static void main(String[] args) {
        int remaining = 3;
        while (remaining > 0) {
            System.out.println("Remaining: " + remaining);
            remaining--;
        }
    }
}
```

**Representative output**

```text
Remaining: 3
Remaining: 2
Remaining: 1
```

**Common mistake / instructor note**

An infinite loop occurs when the condition never becomes false. Make state changes and termination conditions visible.

**Practice task**

Simulate retrying a connection up to three times, stopping early when a simulated connection succeeds.

**Mastery check**

Without looking at the source, explain the key rule behind **while Loop**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 026: do / while Loop

**What you learn**

A `do/while` loop evaluates its condition after executing the body, guaranteeing at least one iteration. It is useful for menu prompts or flows that must display once before asking whether to continue.

**Source file:** [`src/main/java/com/javamasters/controlflow/DoWhile.java`](src/main/java/com/javamasters/controlflow/DoWhile.java)  
**Class:** `DoWhile` · **Package:** `com.javamasters.controlflow`

**Complete example**

```java
package com.javamasters.controlflow;

/**
 * Lesson 026: do / while Loop.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/do-while
 */
public class DoWhile {
    public static void main(String[] args) {
        int attempt = 0;
        do {
            attempt++;
            System.out.println("Attempt " + attempt);
        } while (attempt < 3);
    }
}
```

**Representative output**

```text
Attempt 1
Attempt 2
Attempt 3
```

**Common mistake / instructor note**

The semicolon after the `while` condition is required. Use this form only when at-least-once behavior is intentional.

**Practice task**

Build a menu loop that displays options at least once and exits when the user chooses zero.

**Mastery check**

Without looking at the source, explain the key rule behind **do / while Loop**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 027: Enhanced for Loop

**What you learn**

The enhanced `for` loop iterates over arrays and `Iterable` values without exposing an index. It is ideal when each element should be processed once in sequence. Use an index-based loop when position matters, or an iterator when removal is needed.

**Source file:** [`src/main/java/com/javamasters/controlflow/EnhancedFor.java`](src/main/java/com/javamasters/controlflow/EnhancedFor.java)  
**Class:** `EnhancedFor` · **Package:** `com.javamasters.controlflow`

**Complete example**

```java
package com.javamasters.controlflow;

/**
 * Lesson 027: Enhanced for Loop.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/enhanced-for
 */
public class EnhancedFor {
    public static void main(String[] args) {
        String[] frameworks = {"Spring", "Jakarta EE", "Micronaut"};
        for (String framework : frameworks) {
            System.out.println(framework.toUpperCase());
        }
    }
}
```

**Representative output**

```text
SPRING
JAKARTA EE
MICRONAUT
```

**Common mistake / instructor note**

Reassigning the loop variable does not replace an element in the original array.

**Practice task**

Iterate over a list of prices and calculate the average without using an index.

**Mastery check**

Without looking at the source, explain the key rule behind **Enhanced for Loop**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 028: break and continue

**What you learn**

`break` exits the nearest loop or switch. `continue` skips the rest of the current iteration. These statements simplify search and filtering loops, but frequent use can obscure control flow.

**Source file:** [`src/main/java/com/javamasters/controlflow/BreakContinue.java`](src/main/java/com/javamasters/controlflow/BreakContinue.java)  
**Class:** `BreakContinue` · **Package:** `com.javamasters.controlflow`

**Complete example**

```java
package com.javamasters.controlflow;

/**
 * Lesson 028: break and continue.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/break-continue
 */
public class BreakContinue {
    public static void main(String[] args) {
        for (int number = 1; number <= 8; number++) {
            if (number == 3) continue;
            if (number == 7) break;
            System.out.print(number + " ");
        }
        System.out.println();
    }
}
```

**Representative output**

```text
1 2 4 5 6
```

**Common mistake / instructor note**

They affect the innermost loop by default. In nested loops, document unusual control flow or extract the logic into a method.

**Practice task**

Find the first number divisible by both 7 and 11 in a range, then stop scanning.

**Mastery check**

Without looking at the source, explain the key rule behind **break and continue**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 029: Nested Loops

**What you learn**

A nested loop places one loop inside another. It naturally models matrices, grids, and pairwise comparisons. The total work grows multiplicatively: two loops over n elements often produce O(n²) work. Estimate the cost before applying nested loops to large inputs.

**Source file:** [`src/main/java/com/javamasters/controlflow/NestedLoops.java`](src/main/java/com/javamasters/controlflow/NestedLoops.java)  
**Class:** `NestedLoops` · **Package:** `com.javamasters.controlflow`

**Complete example**

```java
package com.javamasters.controlflow;

/**
 * Lesson 029: Nested Loops.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/nested-loops
 */
public class NestedLoops {
    public static void main(String[] args) {
        for (int row = 1; row <= 3; row++) {
            for (int column = 1; column <= 3; column++) System.out.print(row * column + " ");
            System.out.println();
        }
    }
}
```

**Representative output**

```text
1 2 3 
2 4 6 
3 6 9
```

**Common mistake / instructor note**

Nested loops can become expensive on large input. Analyze time complexity rather than assuming each loop is cheap.

**Practice task**

Print a 5-by-5 coordinate grid and label each cell with its row and column.

**Mastery check**

Without looking at the source, explain the key rule behind **Nested Loops**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 030: Pattern Matching for instanceof

**What you learn**

Pattern matching for `instanceof` combines a type check with a conditional variable declaration. The pattern variable is in scope only where the compiler can prove that the type test succeeded. This avoids a separate cast and makes type-dependent logic safer.

**Source file:** [`src/main/java/com/javamasters/controlflow/InstanceofPatterns.java`](src/main/java/com/javamasters/controlflow/InstanceofPatterns.java)  
**Class:** `InstanceofPatterns` · **Package:** `com.javamasters.controlflow`

**Complete example**

```java
package com.javamasters.controlflow;

/**
 * Lesson 030: Pattern Matching for instanceof.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/instanceof-patterns
 */
public class InstanceofPatterns {
    public static void main(String[] args) {
        Object candidate = "Java 21";
        if (candidate instanceof String text && text.length() > 3) {
            System.out.println(text.toUpperCase());
        } else {
            System.out.println("Not a sufficiently long string");
        }
    }
}
```

**Representative output**

```text
JAVA 21
```

**Common mistake / instructor note**

The pattern variable is not in scope after a branch where the type test may have failed.

**Practice task**

Write a method accepting Object that doubles numbers, uppercases strings, or reports unsupported types.

**Mastery check**

Without looking at the source, explain the key rule behind **Pattern Matching for instanceof**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

## Methods, Parameters, Scope, and Recursion

Design reusable operations with clear contracts. Explore overloading, varargs, pass-by-value, recursion, and functional-style parameters.

**Track size:** 9 lessons · **Lessons:** 031–039

### Lesson 031: Method Declaration and Return Values

**What you learn**

A method names a unit of behavior. Its declaration includes modifiers, a return type, a name, parameters, and a body. `void` means no value is returned. Good methods have one clear responsibility and explicit input/output contracts.

**Source file:** [`src/main/java/com/javamasters/methods/MethodDeclaration.java`](src/main/java/com/javamasters/methods/MethodDeclaration.java)  
**Class:** `MethodDeclaration` · **Package:** `com.javamasters.methods`

**Complete example**

```java
package com.javamasters.methods;

/**
 * Lesson 031: Method Declaration and Return Values.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/method-declaration
 */
public class MethodDeclaration {
    public static void main(String[] args) {
        int subtotal = calculateSubtotal(3, 19.99);
        System.out.printf("Subtotal: %.2f%n", subtotal / 100.0);
    }

static int calculateSubtotal(int quantity, double unitPrice) {
    return (int) Math.round(quantity * unitPrice * 100);
}
}
```

**Representative output**

```text
Subtotal: 59.97
```

**Common mistake / instructor note**

The example uses integer cents to avoid common floating-point issues in a money calculation. A production money type should also model currency and rounding.

**Practice task**

Create `calculateArea(width, height)` and `isValidEmail(value)` with clear contracts.

**Mastery check**

Without looking at the source, explain the key rule behind **Method Declaration and Return Values**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 032: Method Overloading

**What you learn**

Overloading allows methods to share a name while accepting different parameter lists. The compiler selects an overload from argument types and arity. Return type alone cannot distinguish methods. Overloads should represent the same conceptual operation.

**Source file:** [`src/main/java/com/javamasters/methods/Overloading.java`](src/main/java/com/javamasters/methods/Overloading.java)  
**Class:** `Overloading` · **Package:** `com.javamasters.methods`

**Complete example**

```java
package com.javamasters.methods;

/**
 * Lesson 032: Method Overloading.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/overloading
 */
public class Overloading {
    public static void main(String[] args) {
        System.out.println(formatLabel("Java"));
        System.out.println(formatLabel("Java", 21));
    }

static String formatLabel(String name) { return name; }
static String formatLabel(String name, int version) { return name + " (" + version + ")"; }
}
```

**Representative output**

```text
Java
Java (21)
```

**Common mistake / instructor note**

Overloads can become ambiguous around `null`, autoboxing, or widening conversions. Keep the overload set intuitive.

**Practice task**

Overload `calculateArea` for circles and rectangles.

**Mastery check**

Without looking at the source, explain the key rule behind **Method Overloading**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 033: Java Is Always Pass-by-Value

**What you learn**

Java passes arguments by value. For primitives, the copied value is the primitive. For objects, the copied value is the reference. A method can mutate an object through that copied reference, but reassigning its local reference does not change the caller’s variable.

**Source file:** [`src/main/java/com/javamasters/methods/PassByValue.java`](src/main/java/com/javamasters/methods/PassByValue.java)  
**Class:** `PassByValue` · **Package:** `com.javamasters.methods`

**Complete example**

```java
package com.javamasters.methods;

/**
 * Lesson 033: Java Is Always Pass-by-Value.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/pass-by-value
 */
public class PassByValue {
    public static void main(String[] args) {
        StringBuilder message = new StringBuilder("Hello");
        appendSuffix(message);
        replaceLocalReference(message);
        System.out.println(message);
    }

static void appendSuffix(StringBuilder value) { value.append(", Java"); }
static void replaceLocalReference(StringBuilder value) { value = new StringBuilder("Other"); }
}
```

**Representative output**

```text
Hello, Java
```

**Common mistake / instructor note**

Java does not pass object variables by reference. The reference value is copied; both references can still point to one mutable object.

**Practice task**

Write one method that mutates an object and another that reassigns its parameter. Explain the difference.

**Mastery check**

Without looking at the source, explain the key rule behind **Java Is Always Pass-by-Value**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 034: Recursion and Base Cases

**What you learn**

A recursive method calls itself with a smaller or simpler input. Every correct recursive design needs a base case and progress toward it. Recursion can express tree traversal and divide-and-conquer elegantly, but deep recursion can exhaust the call stack.

**Source file:** [`src/main/java/com/javamasters/methods/Recursion.java`](src/main/java/com/javamasters/methods/Recursion.java)  
**Class:** `Recursion` · **Package:** `com.javamasters.methods`

**Complete example**

```java
package com.javamasters.methods;

/**
 * Lesson 034: Recursion and Base Cases.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/recursion
 */
public class Recursion {
    public static void main(String[] args) {
        System.out.println(factorial(5));
        System.out.println(sumTo(4));
    }

static long factorial(int n) {
    if (n < 0) throw new IllegalArgumentException("Negative input");
    if (n <= 1) return 1;
    return n * factorial(n - 1);
}
static int sumTo(int n) { return n <= 0 ? 0 : n + sumTo(n - 1); }
}
```

**Representative output**

```text
120
10
```

**Common mistake / instructor note**

Without a reachable base case, recursion does not terminate. For large input, consider stack depth and iterative alternatives.

**Practice task**

Implement recursive binary search over a sorted array and state its time complexity.

**Mastery check**

Without looking at the source, explain the key rule behind **Recursion and Base Cases**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 035: Variable-Arity Parameters

**What you learn**

A varargs parameter accepts zero or more arguments and is represented as an array inside the method. It must be the final parameter. Varargs are convenient for APIs, but should not replace collections when callers need richer operations.

**Source file:** [`src/main/java/com/javamasters/methods/Varargs.java`](src/main/java/com/javamasters/methods/Varargs.java)  
**Class:** `Varargs` · **Package:** `com.javamasters.methods`

**Complete example**

```java
package com.javamasters.methods;

/**
 * Lesson 035: Variable-Arity Parameters.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/varargs
 */
public class Varargs {
    public static void main(String[] args) {
        System.out.println(sum(2, 4, 6));
        System.out.println(sum());
    }

static int sum(int... values) {
    int total = 0;
    for (int value : values) total += value;
    return total;
}
}
```

**Representative output**

```text
12
0
```

**Common mistake / instructor note**

Only one varargs parameter is allowed and it must be last. Passing a null array is different from passing one null element.

**Practice task**

Create `maximum(int... values)` that rejects an empty argument list.

**Mastery check**

Without looking at the source, explain the key rule behind **Variable-Arity Parameters**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 036: Scope and Variable Lifetime

**What you learn**

Scope determines where a variable name can be used. Local variables belong to a method or block; fields belong to an object or class. Narrow scope makes dependencies visible and reduces accidental state sharing. Declare variables close to their first use.

**Source file:** [`src/main/java/com/javamasters/methods/ScopeLifetime.java`](src/main/java/com/javamasters/methods/ScopeLifetime.java)  
**Class:** `ScopeLifetime` · **Package:** `com.javamasters.methods`

**Complete example**

```java
package com.javamasters.methods;

/**
 * Lesson 036: Scope and Variable Lifetime.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/scope-lifetime
 */
public class ScopeLifetime {
    public static void main(String[] args) {
        int total = 10;
        if (total > 0) {
            int bonus = 5;
            total += bonus;
            System.out.println("Inside: " + total);
        }
        System.out.println("Outside: " + total);
    }
}
```

**Representative output**

```text
Inside: 15
Outside: 15
```

**Common mistake / instructor note**

`bonus` is not accessible after the if block. Do not widen scope without a reason.

**Practice task**

Refactor a long method so temporary variables live in the smallest useful blocks.

**Mastery check**

Without looking at the source, explain the key rule behind **Scope and Variable Lifetime**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 037: static Fields and Methods

**What you learn**

A static member belongs to the class rather than an instance. Static fields are shared across all instances. Use static members for stateless utilities or truly class-wide data. Shared mutable static state creates hidden coupling and concurrency risks.

**Source file:** [`src/main/java/com/javamasters/methods/StaticMembers.java`](src/main/java/com/javamasters/methods/StaticMembers.java)  
**Class:** `StaticMembers` · **Package:** `com.javamasters.methods`

**Complete example**

```java
package com.javamasters.methods;

/**
 * Lesson 037: static Fields and Methods.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/static-members
 */
public class StaticMembers {
    public static void main(String[] args) {
        new Counter();
        new Counter();
        System.out.println(Counter.getCreatedCount());
    }

static class Counter {
    private static int createdCount;
    Counter() { createdCount++; }
    static int getCreatedCount() { return createdCount; }
}
}
```

**Representative output**

```text
2
```

**Common mistake / instructor note**

A static field is shared, not copied into each object. Avoid global mutable state as a substitute for a proper service or persistence layer.

**Practice task**

Add a static factory method that creates a validated value object.

**Mastery check**

Without looking at the source, explain the key rule behind **static Fields and Methods**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 038: Generic Methods

**What you learn**

A generic method declares its own type parameter, allowing one implementation to work with multiple types while preserving compile-time safety. The compiler often infers type arguments from the call. Generics avoid unsafe casts and reduce duplicated algorithms.

**Source file:** [`src/main/java/com/javamasters/methods/GenericMethod.java`](src/main/java/com/javamasters/methods/GenericMethod.java)  
**Class:** `GenericMethod` · **Package:** `com.javamasters.methods`

**Complete example**

```java
package com.javamasters.methods;

/**
 * Lesson 038: Generic Methods.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/generic-method
 */
public class GenericMethod {
    public static void main(String[] args) {
        String name = first(new String[]{"Ada", "Grace"});
        Integer number = first(new Integer[]{7, 21});
        System.out.println(name);
        System.out.println(number);
    }

static <T> T first(T[] values) {
    if (values.length == 0) throw new IllegalArgumentException("Empty array");
    return values[0];
}
}
```

**Representative output**

```text
Ada
7
```

**Common mistake / instructor note**

Avoid raw types. They discard generic checks and can move failures from compile time to runtime.

**Practice task**

Write a generic method that swaps two elements in an array.

**Mastery check**

Without looking at the source, explain the key rule behind **Generic Methods**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 039: Pure Functions and Side Effects

**What you learn**

A pure function returns the same result for the same input and does not change observable state. Pure functions are easier to test and reason about. Applications must perform effects, but separating calculation from I/O creates clear boundaries.

**Source file:** [`src/main/java/com/javamasters/methods/PureFunctions.java`](src/main/java/com/javamasters/methods/PureFunctions.java)  
**Class:** `PureFunctions` · **Package:** `com.javamasters.methods`

**Complete example**

```java
package com.javamasters.methods;

/**
 * Lesson 039: Pure Functions and Side Effects.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/pure-functions
 */
public class PureFunctions {
    public static void main(String[] args) {
        int finalPrice = discountedPrice(12_500, 20);
        System.out.println(finalPrice);
    }

static int discountedPrice(int priceCents, int percent) {
    if (priceCents < 0 || percent < 0 || percent > 100) throw new IllegalArgumentException("Invalid input");
    return priceCents * (100 - percent) / 100;
}
}
```

**Representative output**

```text
10000
```

**Common mistake / instructor note**

A method that reads time, changes a field, writes a file, or calls a remote service is not pure. Make dependencies explicit where possible.

**Practice task**

Separate cart-total calculation from the code that loads a cart or prints a receipt.

**Mastery check**

Without looking at the source, explain the key rule behind **Pure Functions and Side Effects**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

## Arrays, Strings, and Text Processing

Work with indexed data, immutable text, builders, regular expressions, wrappers, Unicode, and enums.

**Track size:** 13 lessons · **Lessons:** 040–052

### Lesson 040: Array Basics

**What you learn**

An array stores a fixed number of elements of one component type. Indexing starts at zero and its size is available through `length`. Arrays are objects; the variable holds a reference. Use arrays for fixed-size sequences and collections when size changes are expected.

**Source file:** [`src/main/java/com/javamasters/arraysstrings/ArrayBasics.java`](src/main/java/com/javamasters/arraysstrings/ArrayBasics.java)  
**Class:** `ArrayBasics` · **Package:** `com.javamasters.arraysstrings`

**Complete example**

```java
package com.javamasters.arraysstrings;

/**
 * Lesson 040: Array Basics.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/array-basics
 */
public class ArrayBasics {
    public static void main(String[] args) {
        int[] scores = {92, 85, 97};
        System.out.println("Length: " + scores.length);
        System.out.println("Second score: " + scores[1]);
    }
}
```

**Representative output**

```text
Length: 3
Second score: 85
```

**Common mistake / instructor note**

Valid indexes range from zero through `length - 1`. An invalid index throws `ArrayIndexOutOfBoundsException`.

**Practice task**

Create an array of five temperatures and calculate minimum, maximum, and average.

**Mastery check**

Without looking at the source, explain the key rule behind **Array Basics**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 041: Array Traversal and Search

**What you learn**

Use an indexed loop when the position matters and an enhanced for loop for simple read-only traversal. Linear search checks elements until a match is found; its worst-case time complexity is O(n).

**Source file:** [`src/main/java/com/javamasters/arraysstrings/ArrayTraversalSearch.java`](src/main/java/com/javamasters/arraysstrings/ArrayTraversalSearch.java)  
**Class:** `ArrayTraversalSearch` · **Package:** `com.javamasters.arraysstrings`

**Complete example**

```java
package com.javamasters.arraysstrings;

/**
 * Lesson 041: Array Traversal and Search.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/array-traversal-search
 */
public class ArrayTraversalSearch {
    public static void main(String[] args) {
        int[] values = {8, 3, 11, 6, 11};
        int target = 6, foundAt = -1;
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) { foundAt = i; break; }
        }
        System.out.println("Found at: " + foundAt);
    }
}
```

**Representative output**

```text
Found at: 3
```

**Common mistake / instructor note**

Reassigning an enhanced-for loop variable does not replace an array element. Use indexes when mutation is intended.

**Practice task**

Return all indexes containing a target value, not only the first.

**Mastery check**

Without looking at the source, explain the key rule behind **Array Traversal and Search**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 042: Multidimensional and Jagged Arrays

**What you learn**

A two-dimensional Java array is an array of arrays. Rows may have different lengths, producing a jagged structure. This flexibility is useful for irregular data, but code must not assume every row has the same length.

**Source file:** [`src/main/java/com/javamasters/arraysstrings/MultidimensionalArrays.java`](src/main/java/com/javamasters/arraysstrings/MultidimensionalArrays.java)  
**Class:** `MultidimensionalArrays` · **Package:** `com.javamasters.arraysstrings`

**Complete example**

```java
package com.javamasters.arraysstrings;

/**
 * Lesson 042: Multidimensional and Jagged Arrays.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/multidimensional-arrays
 */
public class MultidimensionalArrays {
    public static void main(String[] args) {
        int[][] grid = {{1, 2, 3}, {4, 5}, {6, 7, 8, 9}};
        for (int[] row : grid) System.out.println(java.util.Arrays.toString(row));
    }
}
```

**Representative output**

```text
[1, 2, 3]
[4, 5]
[6, 7, 8, 9]
```

**Common mistake / instructor note**

`grid.length` is the number of rows; `grid[row].length` is the number of elements in a particular row.

**Practice task**

Represent a classroom seating chart with different row lengths and count the occupied seats.

**Mastery check**

Without looking at the source, explain the key rule behind **Multidimensional and Jagged Arrays**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 043: Arrays Utility Class

**What you learn**

`java.util.Arrays` provides sorting, searching, comparison, filling, copying, and string conversion. These tested utilities reduce boilerplate. Binary search requires the array to be sorted according to the same ordering.

**Source file:** [`src/main/java/com/javamasters/arraysstrings/ArraysUtility.java`](src/main/java/com/javamasters/arraysstrings/ArraysUtility.java)  
**Class:** `ArraysUtility` · **Package:** `com.javamasters.arraysstrings`

**Complete example**

```java
package com.javamasters.arraysstrings;

/**
 * Lesson 043: Arrays Utility Class.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/arrays-utility
 */
public class ArraysUtility {
    public static void main(String[] args) {
        int[] numbers = {9, 2, 7, 4};
        java.util.Arrays.sort(numbers);
        System.out.println(java.util.Arrays.toString(numbers));
        System.out.println(java.util.Arrays.binarySearch(numbers, 7));
    }
}
```

**Representative output**

```text
[2, 4, 7, 9]
2
```

**Common mistake / instructor note**

`binarySearch` is not meaningful on an unsorted array.

**Practice task**

Sort scores, find a target, and make an independent copy with extra capacity.

**Mastery check**

Without looking at the source, explain the key rule behind **Arrays Utility Class**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 044: String Immutability

**What you learn**

String objects are immutable: operations such as `toUpperCase` and `replace` return new strings. Immutability makes strings safe to share and useful as map keys, but repeated concatenation in loops can create intermediate objects.

**Source file:** [`src/main/java/com/javamasters/arraysstrings/StringImmutability.java`](src/main/java/com/javamasters/arraysstrings/StringImmutability.java)  
**Class:** `StringImmutability` · **Package:** `com.javamasters.arraysstrings`

**Complete example**

```java
package com.javamasters.arraysstrings;

/**
 * Lesson 044: String Immutability.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/string-immutability
 */
public class StringImmutability {
    public static void main(String[] args) {
        String original = "java";
        String upper = original.toUpperCase();
        String replaced = original.replace("a", "o");
        System.out.println(original + " / " + upper + " / " + replaced);
    }
}
```

**Representative output**

```text
java / JAVA / jovo
```

**Common mistake / instructor note**

Calling a String method does not mutate the original. Capture its returned value when the transformation is needed.

**Practice task**

Normalize user input while preserving the original text for audit display.

**Mastery check**

Without looking at the source, explain the key rule behind **String Immutability**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 045: String Equality: == vs equals

**What you learn**

Use `equals` to compare string content and `equalsIgnoreCase` for case-insensitive comparison. `==` checks whether references point to the same object. String literals can be interned, which may make identity comparisons appear to work accidentally.

**Source file:** [`src/main/java/com/javamasters/arraysstrings/StringEquality.java`](src/main/java/com/javamasters/arraysstrings/StringEquality.java)  
**Class:** `StringEquality` · **Package:** `com.javamasters.arraysstrings`

**Complete example**

```java
package com.javamasters.arraysstrings;

/**
 * Lesson 045: String Equality: == vs equals.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/string-equality
 */
public class StringEquality {
    public static void main(String[] args) {
        String first = new String("Java");
        String second = new String("Java");
        System.out.println(first == second);
        System.out.println(first.equals(second));
        System.out.println(first.equalsIgnoreCase("JAVA"));
    }
}
```

**Representative output**

```text
false
true
true
```

**Common mistake / instructor note**

A null receiver cannot call `equals`. Use `Objects.equals(a, b)` when null-safe comparison is needed.

**Practice task**

Compare two independently constructed product codes and explain identity versus value equality.

**Mastery check**

Without looking at the source, explain the key rule behind **String Equality: == vs equals**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 046: StringBuilder for Mutable Text

**What you learn**

`StringBuilder` is a mutable character sequence. Appending to one builder avoids creating a new String for each concatenation step. It is usually preferred for local, single-threaded string assembly.

**Source file:** [`src/main/java/com/javamasters/arraysstrings/StringBuilderLesson.java`](src/main/java/com/javamasters/arraysstrings/StringBuilderLesson.java)  
**Class:** `StringBuilderLesson` · **Package:** `com.javamasters.arraysstrings`

**Complete example**

```java
package com.javamasters.arraysstrings;

/**
 * Lesson 046: StringBuilder for Mutable Text.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/string-builder
 */
public class StringBuilderLesson {
    public static void main(String[] args) {
        StringBuilder report = new StringBuilder();
        for (int n = 1; n <= 3; n++) report.append("Lesson ").append(n).append('\n');
        System.out.print(report);
    }
}
```

**Representative output**

```text
Lesson 1
Lesson 2
Lesson 3
```

**Common mistake / instructor note**

Do not share one StringBuilder between threads without synchronization. Convert it to String at an API boundary when immutable text is expected.

**Practice task**

Build a CSV row and safely escape fields containing commas and quotes.

**Mastery check**

Without looking at the source, explain the key rule behind **StringBuilder for Mutable Text**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 047: Text Blocks

**What you learn**

Text blocks use triple quotes for multi-line string literals. They are useful for SQL examples, JSON examples, templates, and documentation where indentation matters. The resulting value is still an ordinary String; the compiler processes incidental indentation.

**Source file:** [`src/main/java/com/javamasters/arraysstrings/TextBlocks.java`](src/main/java/com/javamasters/arraysstrings/TextBlocks.java)  
**Class:** `TextBlocks` · **Package:** `com.javamasters.arraysstrings`

**Complete example**

```java
package com.javamasters.arraysstrings;

/**
 * Lesson 047: Text Blocks.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/text-blocks
 */
public class TextBlocks {
    public static void main(String[] args) {
        String json = """
                {
                  "language": "Java",
                  "version": 21
                }
                """;
        System.out.println(json.strip());
    }
}
```

**Representative output**

```text
{
  "language": "Java",
  "version": 21
}
```

**Common mistake / instructor note**

Text blocks do not validate JSON or make SQL concatenation safe. Use parameters and suitable parsers in real applications.

**Practice task**

Create a multi-line SQL text block and identify values that should be bound parameters.

**Mastery check**

Without looking at the source, explain the key rule behind **Text Blocks**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 048: String Formatting and Locale

**What you learn**

`String.format` and `Formatter` support aligned and localized text. Locale affects decimal separators and grouping. Keep stored values locale-neutral and apply locale-specific formatting at the presentation boundary.

**Source file:** [`src/main/java/com/javamasters/arraysstrings/FormattingLocale.java`](src/main/java/com/javamasters/arraysstrings/FormattingLocale.java)  
**Class:** `FormattingLocale` · **Package:** `com.javamasters.arraysstrings`

**Complete example**

```java
package com.javamasters.arraysstrings;

/**
 * Lesson 048: String Formatting and Locale.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/formatting-locale
 */
public class FormattingLocale {
    public static void main(String[] args) {
        String us = String.format(java.util.Locale.US, "%,.2f", 12345.6);
        String de = String.format(java.util.Locale.GERMANY, "%,.2f", 12345.6);
        System.out.println(us);
        System.out.println(de);
    }
}
```

**Representative output**

```text
12,345.60
12.345,60
```

**Common mistake / instructor note**

Do not parse user-facing formatted numbers using assumptions about a single locale.

**Practice task**

Format one amount for US, German, and Turkish locales and compare separators.

**Mastery check**

Without looking at the source, explain the key rule behind **String Formatting and Locale**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 049: Regular Expressions

**What you learn**

Regular expressions describe text patterns. Java provides `Pattern` and `Matcher`, while String provides convenience methods. Regex is useful for structural validation and extraction, but complex patterns can become hard to maintain and are not a replacement for a parser.

**Source file:** [`src/main/java/com/javamasters/arraysstrings/Regex.java`](src/main/java/com/javamasters/arraysstrings/Regex.java)  
**Class:** `Regex` · **Package:** `com.javamasters.arraysstrings`

**Complete example**

```java
package com.javamasters.arraysstrings;

/**
 * Lesson 049: Regular Expressions.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/regex
 */
public class Regex {
    public static void main(String[] args) {
        var pattern = java.util.regex.Pattern.compile("[A-Z]{2}-\\d{4}");
        var matcher = pattern.matcher("Order AB-2048 is ready");
        while (matcher.find()) System.out.println(matcher.group());
    }
}
```

**Representative output**

```text
AB-2048
```

**Common mistake / instructor note**

A backslash must be escaped inside Java string literals. Use `matches` for a full-string match and `find` to search within text.

**Practice task**

Write a product-SKU pattern and test valid, invalid, and boundary examples.

**Mastery check**

Without looking at the source, explain the key rule behind **Regular Expressions**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 050: Wrapper Classes and Autoboxing

**What you learn**

Each primitive has a wrapper class, such as `Integer` for `int`. Collections store objects, so wrappers allow primitive values in generic APIs. Autoboxing and unboxing are compiler conveniences. Unboxing a null wrapper throws `NullPointerException`.

**Source file:** [`src/main/java/com/javamasters/arraysstrings/WrapperClasses.java`](src/main/java/com/javamasters/arraysstrings/WrapperClasses.java)  
**Class:** `WrapperClasses` · **Package:** `com.javamasters.arraysstrings`

**Complete example**

```java
package com.javamasters.arraysstrings;

/**
 * Lesson 050: Wrapper Classes and Autoboxing.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/wrapper-classes
 */
public class WrapperClasses {
    public static void main(String[] args) {
        Integer boxed = 42;
        int primitive = boxed;
        Integer missing = null;
        System.out.println(primitive);
        try { int unsafe = missing; }
        catch (NullPointerException error) { System.out.println("Cannot unbox null"); }
    }
}
```

**Representative output**

```text
42
Cannot unbox null
```

**Common mistake / instructor note**

Wrapper objects can be null. Prefer primitives when absence is not meaningful, and use `equals` for wrapper value comparison.

**Practice task**

Write a method accepting a nullable Integer that returns a documented default safely.

**Mastery check**

Without looking at the source, explain the key rule behind **Wrapper Classes and Autoboxing**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 051: Unicode, UTF-16, and Code Points

**What you learn**

Java String stores text as UTF-16 code units. A supplementary Unicode character uses a surrogate pair, so `length()` counts code units rather than code points. `codePoints()` iterates code points. A visible grapheme can still consist of multiple code points.

**Source file:** [`src/main/java/com/javamasters/arraysstrings/UnicodeCodepoints.java`](src/main/java/com/javamasters/arraysstrings/UnicodeCodepoints.java)  
**Class:** `UnicodeCodepoints` · **Package:** `com.javamasters.arraysstrings`

**Complete example**

```java
package com.javamasters.arraysstrings;

/**
 * Lesson 051: Unicode, UTF-16, and Code Points.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/unicode-codepoints
 */
public class UnicodeCodepoints {
    public static void main(String[] args) {
        String text = "A😀B";
        System.out.println("UTF-16 units: " + text.length());
        System.out.println("Code points: " + text.codePointCount(0, text.length()));
        text.codePoints().forEach(cp -> System.out.printf("U+%X ", cp));
    }
}
```

**Representative output**

```text
UTF-16 units: 4
Code points: 3
U+41 U+1F600 U+42
```

**Common mistake / instructor note**

Do not use `length()` as a count of visible characters for arbitrary Unicode text.

**Practice task**

Count code points in a string containing Latin text, emoji, and a supplementary-plane symbol.

**Mastery check**

Without looking at the source, explain the key rule behind **Unicode, UTF-16, and Code Points**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 052: Enums as a Closed Set of Values

**What you learn**

An enum represents a fixed set of named constants. It is safer than arbitrary strings or integer codes for a known domain vocabulary. Enums can have fields, constructors, and methods, and are useful for status values and small fixed strategies.

**Source file:** [`src/main/java/com/javamasters/arraysstrings/Enums.java`](src/main/java/com/javamasters/arraysstrings/Enums.java)  
**Class:** `Enums` · **Package:** `com.javamasters.arraysstrings`

**Complete example**

```java
package com.javamasters.arraysstrings;

/**
 * Lesson 052: Enums as a Closed Set of Values.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/enums
 */
public class Enums {
    public static void main(String[] args) {
        for (OrderStatus status : OrderStatus.values()) {
            System.out.println(status + " -> " + status.label());
        }
    }

enum OrderStatus {
    NEW("New"), PAID("Paid"), SHIPPED("Shipped"), CANCELLED("Cancelled");
    private final String label;
    OrderStatus(String label) { this.label = label; }
    String label() { return label; }
}
}
```

**Representative output**

```text
NEW -> New
PAID -> Paid
SHIPPED -> Shipped
CANCELLED -> Cancelled
```

**Common mistake / instructor note**

Do not persist `ordinal()` as a durable database contract. Enum order can change; persist a stable name or code.

**Practice task**

Add DELIVERED and define which transitions are permitted.

**Mastery check**

Without looking at the source, explain the key rule behind **Enums as a Closed Set of Values**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

## Object-Oriented Programming

Model domain concepts with classes, encapsulation, composition, inheritance, polymorphism, interfaces, records, and sealed hierarchies.

**Track size:** 19 lessons · **Lessons:** 053–071

### Lesson 053: Classes and Objects

**What you learn**

A class defines a type: fields represent state and methods represent behavior. An object is an instance. Encapsulation protects internal representation, while constructors establish valid state. Identify an object’s responsibility and invariants before adding fields or methods.

**Source file:** [`src/main/java/com/javamasters/oop/ClassesObjects.java`](src/main/java/com/javamasters/oop/ClassesObjects.java)  
**Class:** `ClassesObjects` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 053: Classes and Objects.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/classes-objects
 */
public class ClassesObjects {
    public static void main(String[] args) {
        Book book = new Book("Effective Java", "Joshua Bloch");
        System.out.println(book.title());
        System.out.println(book.author());
    }

static class Book {
    private final String title, author;
    Book(String title, String author) { this.title = title; this.author = author; }
    String title() { return title; }
    String author() { return author; }
}
}
```

**Representative output**

```text
Effective Java
Joshua Bloch
```

**Common mistake / instructor note**

Avoid classes that are only bags of unrelated fields. A class should model a coherent concept.

**Practice task**

Model a Course with title, instructor, and capacity; decide which operations belong to it.

**Mastery check**

Without looking at the source, explain the key rule behind **Classes and Objects**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 054: Constructors

**What you learn**

A constructor initializes a new object, shares its name with the class, and has no return type. Java supplies a default no-argument constructor only when no constructor is declared. Constructors should establish a valid initial state and reject invalid input early.

**Source file:** [`src/main/java/com/javamasters/oop/Constructors.java`](src/main/java/com/javamasters/oop/Constructors.java)  
**Class:** `Constructors` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 054: Constructors.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/constructors
 */
public class Constructors {
    public static void main(String[] args) {
        Product product = new Product("KB-100", 129.90);
        System.out.println(product.code());
        System.out.println(product.price());
    }

static class Product {
    private final String code;
    private final double price;
    Product(String code, double price) {
        if (code == null || code.isBlank() || price < 0) throw new IllegalArgumentException("Invalid product");
        this.code = code; this.price = price;
    }
    String code() { return code; }
    double price() { return price; }
}
}
```

**Representative output**

```text
KB-100
129.9
```

**Common mistake / instructor note**

Do not confuse a constructor with a method returning the class type. Validation near construction prevents invalid instances escaping.

**Practice task**

Reject a blank product code and negative price.

**Mastery check**

Without looking at the source, explain the key rule behind **Constructors**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 055: Constructor Chaining with this()

**What you learn**

A constructor delegates to another constructor in the same class with `this(...)` as its first statement. This avoids duplicated initialization logic and centralizes validation. A constructor can explicitly call either `this(...)` or `super(...)`, not both.

**Source file:** [`src/main/java/com/javamasters/oop/ConstructorChaining.java`](src/main/java/com/javamasters/oop/ConstructorChaining.java)  
**Class:** `ConstructorChaining` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 055: Constructor Chaining with this().
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/constructor-chaining
 */
public class ConstructorChaining {
    public static void main(String[] args) {
        User basic = new User("ada@example.com");
        User detailed = new User("grace@example.com", "Grace Hopper");
        System.out.println(basic.displayName());
        System.out.println(detailed.displayName());
    }

static class User {
    private final String displayName;
    User(String email) { this(email, email); }
    User(String email, String displayName) { this.displayName = displayName; }
    String displayName() { return displayName; }
}
}
```

**Representative output**

```text
ada@example.com
Grace Hopper
```

**Common mistake / instructor note**

A constructor invocation using `this(...)` must be the first statement. Avoid cyclic or unnecessarily long constructor chains.

**Practice task**

Create overloaded Address constructors where country defaults to Türkiye.

**Mastery check**

Without looking at the source, explain the key rule behind **Constructor Chaining with this()**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 056: The this Reference

**What you learn**

`this` refers to the current object. It distinguishes fields from parameters, supports constructor chaining, and can be passed to another method. Static methods have no current instance and cannot use `this`.

**Source file:** [`src/main/java/com/javamasters/oop/ThisKeyword.java`](src/main/java/com/javamasters/oop/ThisKeyword.java)  
**Class:** `ThisKeyword` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 056: The this Reference.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/this-keyword
 */
public class ThisKeyword {
    public static void main(String[] args) {
        Profile profile = new Profile("Ada", "Lovelace");
        profile.print();
    }

static class Profile {
    private final String first, last;
    Profile(String first, String last) { this.first = first; this.last = last; }
    void print() { System.out.println(first + " " + last); }
}
}
```

**Representative output**

```text
Ada Lovelace
```

**Common mistake / instructor note**

A static context has no `this`. `super` instead refers to superclass behavior.

**Practice task**

Add a field-update method that uses `this.field` to distinguish the field from its parameter.

**Mastery check**

Without looking at the source, explain the key rule behind **The this Reference**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 057: Encapsulation and Invariants

**What you learn**

Encapsulation hides internal state and exposes operations that preserve valid state. Private fields and intention-revealing methods prevent callers from bypassing validation. A setter is not automatically needed for every field; immutability is often safer.

**Source file:** [`src/main/java/com/javamasters/oop/EncapsulationInvariants.java`](src/main/java/com/javamasters/oop/EncapsulationInvariants.java)  
**Class:** `EncapsulationInvariants` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 057: Encapsulation and Invariants.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/encapsulation-invariants
 */
public class EncapsulationInvariants {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000);
        account.deposit(250);
        account.withdraw(75);
        System.out.println(account.balance());
    }

static class BankAccount {
    private double balance;
    BankAccount(double opening) { if (opening < 0) throw new IllegalArgumentException(); balance = opening; }
    void deposit(double amount) { if (amount <= 0) throw new IllegalArgumentException(); balance += amount; }
    void withdraw(double amount) { if (amount <= 0 || amount > balance) throw new IllegalArgumentException(); balance -= amount; }
    double balance() { return balance; }
}
}
```

**Representative output**

```text
1175.0
```

**Common mistake / instructor note**

Public mutable fields let callers bypass validation. `withdraw` describes a domain operation better than exposing `setBalance`.

**Practice task**

Reject withdrawals above the available balance and test boundary cases.

**Mastery check**

Without looking at the source, explain the key rule behind **Encapsulation and Invariants**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 058: Inheritance and is-a Relationships

**What you learn**

Inheritance models an is-a relationship and lets a subclass specialize superclass behavior. Java supports single class inheritance. Inheritance should represent a substitutable relationship, not merely code reuse. Prefer composition when a type only needs to use another object’s service.

**Source file:** [`src/main/java/com/javamasters/oop/Inheritance.java`](src/main/java/com/javamasters/oop/Inheritance.java)  
**Class:** `Inheritance` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 058: Inheritance and is-a Relationships.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/inheritance
 */
public class Inheritance {
    public static void main(String[] args) {
        Dog dog = new Dog("Milo");
        dog.eat();
        dog.bark();
    }

static class Animal {
    protected final String name;
    Animal(String name) { this.name = name; }
    void eat() { System.out.println(name + " is eating"); }
}
static class Dog extends Animal {
    Dog(String name) { super(name); }
    void bark() { System.out.println(name + " says woof"); }
}
}
```

**Representative output**

```text
Milo is eating
Milo says woof
```

**Common mistake / instructor note**

Deep inheritance hierarchies are hard to change and test. Do not extend a class only to gain a helper method.

**Practice task**

Model email and SMS notifications; decide whether inheritance is justified.

**Mastery check**

Without looking at the source, explain the key rule behind **Inheritance and is-a Relationships**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 059: The super Keyword

**What you learn**

`super` invokes a superclass constructor or implementation of an overridden method. An explicit `super(...)` call must be the first constructor statement. It allows a subclass to extend existing behavior without copying the parent implementation.

**Source file:** [`src/main/java/com/javamasters/oop/SuperKeyword.java`](src/main/java/com/javamasters/oop/SuperKeyword.java)  
**Class:** `SuperKeyword` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 059: The super Keyword.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/super-keyword
 */
public class SuperKeyword {
    public static void main(String[] args) {
        ElectricCar car = new ElectricCar("E-1", 75);
        car.describe();
    }

static class Vehicle {
    protected final String id;
    Vehicle(String id) { this.id = id; }
    void describe() { System.out.println("Vehicle " + id); }
}
static class ElectricCar extends Vehicle {
    private final int battery;
    ElectricCar(String id, int battery) { super(id); this.battery = battery; }
    @Override void describe() { super.describe(); System.out.println("Battery: " + battery + " kWh"); }
}
}
```

**Representative output**

```text
Vehicle E-1
Battery: 75 kWh
```

**Common mistake / instructor note**

A superclass constructor runs before the subclass constructor body. Design constructors so the parent is initialized consistently.

**Practice task**

Override a method, call `super.method()`, then add specialized behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **The super Keyword**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 060: Polymorphism and Dynamic Dispatch

**What you learn**

Polymorphism lets code use a superclass or interface reference while the runtime selects the concrete overridden implementation. Callers can depend on abstractions instead of specific classes. A collection of interface values can contain multiple implementations and invoke the same method consistently.

**Source file:** [`src/main/java/com/javamasters/oop/Polymorphism.java`](src/main/java/com/javamasters/oop/Polymorphism.java)  
**Class:** `Polymorphism` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 060: Polymorphism and Dynamic Dispatch.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/polymorphism
 */
public class Polymorphism {
    public static void main(String[] args) {
        java.util.List<Shape> shapes = java.util.List.of(new Circle(2), new Rectangle(3, 4));
        for (Shape shape : shapes) System.out.println(shape.area());
    }

interface Shape { double area(); }
static class Circle implements Shape {
    private final double radius;
    Circle(double radius) { this.radius = radius; }
    public double area() { return Math.PI * radius * radius; }
}
static class Rectangle implements Shape {
    private final double w, h;
    Rectangle(double w, double h) { this.w = w; this.h = h; }
    public double area() { return w * h; }
}
}
```

**Representative output**

```text
12.566370614359172
12.0
```

**Common mistake / instructor note**

The reference type controls which members are visible at compile time; the runtime object controls which overridden implementation executes.

**Practice task**

Add a Triangle without changing the loop that sums areas.

**Mastery check**

Without looking at the source, explain the key rule behind **Polymorphism and Dynamic Dispatch**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 061: Method Overriding and @Override

**What you learn**

A subclass overrides an inherited instance method with a compatible signature. `@Override` asks the compiler to verify the intent. Access cannot become more restrictive; return types may be covariant. Static methods are hidden, not overridden.

**Source file:** [`src/main/java/com/javamasters/oop/OverridingOverride.java`](src/main/java/com/javamasters/oop/OverridingOverride.java)  
**Class:** `OverridingOverride` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 061: Method Overriding and @Override.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/overriding-override
 */
public class OverridingOverride {
    public static void main(String[] args) {
        Notification notification = new EmailNotification();
        notification.send("Build completed");
    }

static class Notification { void send(String text) { System.out.println("Generic: " + text); } }
static class EmailNotification extends Notification {
    @Override void send(String text) { System.out.println("Email: " + text); }
}
}
```

**Representative output**

```text
Email: Build completed
```

**Common mistake / instructor note**

Without `@Override`, a misspelling can accidentally create a new overload. Annotate intended overrides.

**Practice task**

Create SMS and push implementations and call them through a Notification reference.

**Mastery check**

Without looking at the source, explain the key rule behind **Method Overriding and @Override**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 062: Abstract Classes

**What you learn**

An abstract class cannot be instantiated directly. It can hold state, constructors, implemented methods, and abstract methods that subclasses implement. Use an abstract class when related types share state or substantial behavior. An interface is often better for a capability shared by unrelated types.

**Source file:** [`src/main/java/com/javamasters/oop/AbstractClasses.java`](src/main/java/com/javamasters/oop/AbstractClasses.java)  
**Class:** `AbstractClasses` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 062: Abstract Classes.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/abstract-classes
 */
public class AbstractClasses {
    public static void main(String[] args) {
        Report report = new SalesReport(120, 15);
        report.print();
    }

static abstract class Report {
    abstract int total();
    abstract int tax();
    void print() { System.out.println("Report total: " + total()); System.out.println("Report tax: " + tax()); }
}
static class SalesReport extends Report {
    private final int total, tax;
    SalesReport(int total, int tax) { this.total = total; this.tax = tax; }
    int total() { return total; }
    int tax() { return tax; }
}
}
```

**Representative output**

```text
Report total: 120
Report tax: 15
```

**Common mistake / instructor note**

Do not use abstract classes automatically. A private constructor or simpler composition may express the design better.

**Practice task**

Create an abstract Document with PDF and HTML renderers.

**Mastery check**

Without looking at the source, explain the key rule behind **Abstract Classes**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 063: Interfaces and Contracts

**What you learn**

An interface defines a contract that implementing classes provide. A class may implement multiple interfaces, composing capabilities without multiple class inheritance. Interfaces are useful for testing and dependency inversion. Keep each interface focused on one role.

**Source file:** [`src/main/java/com/javamasters/oop/Interfaces.java`](src/main/java/com/javamasters/oop/Interfaces.java)  
**Class:** `Interfaces` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 063: Interfaces and Contracts.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/interfaces
 */
public class Interfaces {
    public static void main(String[] args) {
        PaymentProcessor processor = new CardPaymentProcessor();
        processor.pay(2500);
    }

interface PaymentProcessor { void pay(int amountInCents); }
static class CardPaymentProcessor implements PaymentProcessor {
    public void pay(int cents) { System.out.println("Charged " + cents + " cents by card"); }
}
}
```

**Representative output**

```text
Charged 2500 cents by card
```

**Common mistake / instructor note**

Do not introduce an interface for every class. Add one when multiple implementations, a stable boundary, or substitution provides value.

**Practice task**

Define a Storage interface and implement in-memory and file-backed storage.

**Mastery check**

Without looking at the source, explain the key rule behind **Interfaces and Contracts**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 064: Interface Default Methods

**What you learn**

A default method provides an inherited implementation in an interface. It can evolve an interface without requiring every implementation to add identical code. If multiple interfaces provide the same default signature, the class must resolve the conflict.

**Source file:** [`src/main/java/com/javamasters/oop/DefaultMethods.java`](src/main/java/com/javamasters/oop/DefaultMethods.java)  
**Class:** `DefaultMethods` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 064: Interface Default Methods.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/default-methods
 */
public class DefaultMethods {
    public static void main(String[] args) {
        Service service = new AuditService();
        service.execute("CREATE_ORDER");
    }

interface Auditable { default void audit(String action) { System.out.println("Audit event: " + action); } }
interface Service extends Auditable { void execute(String action); }
static class AuditService implements Service {
    public void execute(String action) { System.out.println("Executing " + action); audit(action); }
}
}
```

**Representative output**

```text
Executing CREATE_ORDER
Audit event: CREATE_ORDER
```

**Common mistake / instructor note**

Default methods should support the abstraction, not smuggle unrelated utilities into an interface.

**Practice task**

Add a default health-check method and override it in one implementation.

**Mastery check**

Without looking at the source, explain the key rule behind **Interface Default Methods**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 065: Composition over Inheritance

**What you learn**

Composition builds a larger object by delegating work to contained objects. It models has-a relationships, keeps implementations replaceable, and avoids fragile inheritance hierarchies. Constructor injection makes dependencies visible and supports testing with alternatives.

**Source file:** [`src/main/java/com/javamasters/oop/Composition.java`](src/main/java/com/javamasters/oop/Composition.java)  
**Class:** `Composition` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 065: Composition over Inheritance.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/composition
 */
public class Composition {
    public static void main(String[] args) {
        Car car = new Car(new Engine("Electric"));
        car.start();
    }

static class Engine {
    private final String type;
    Engine(String type) { this.type = type; }
    void start() { System.out.println(type + " engine started"); }
}
static class Car {
    private final Engine engine;
    Car(Engine engine) { this.engine = engine; }
    void start() { engine.start(); }
}
}
```

**Representative output**

```text
Electric engine started
```

**Common mistake / instructor note**

Define ownership and lifecycle rules: is the contained object created, owned, shared, or supplied externally?

**Practice task**

Refactor a service that extends a helper class into one that receives the helper as a dependency.

**Mastery check**

Without looking at the source, explain the key rule behind **Composition over Inheritance**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 066: Nested, Static Nested, and Inner Classes

**What you learn**

A nested class is declared inside another class. A static nested class needs no enclosing instance; a non-static inner class is associated with one and can access its private members. Use nested types when they are tightly coupled to the containing abstraction, not simply to create deep namespaces.

**Source file:** [`src/main/java/com/javamasters/oop/NestedClasses.java`](src/main/java/com/javamasters/oop/NestedClasses.java)  
**Class:** `NestedClasses` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 066: Nested, Static Nested, and Inner Classes.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/nested-classes
 */
public class NestedClasses {
    public static void main(String[] args) {
        Order.LineItem item = new Order.LineItem("BOOK", 2);
        System.out.println(item.sku() + " x " + item.quantity());
    }

static class Order {
    static class LineItem {
        private final String sku; private final int quantity;
        LineItem(String sku, int quantity) { this.sku = sku; this.quantity = quantity; }
        String sku() { return sku; }
        int quantity() { return quantity; }
    }
}
}
```

**Representative output**

```text
BOOK x 2
```

**Common mistake / instructor note**

A non-static inner class holds an implicit reference to its enclosing object. Avoid this association when it is not part of the design.

**Practice task**

Create a static nested Builder for a complex immutable object.

**Mastery check**

Without looking at the source, explain the key rule behind **Nested, Static Nested, and Inner Classes**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 067: Records for Data-Carrying Types

**What you learn**

A record is a concise transparent data carrier. The compiler generates a canonical constructor, accessors, `equals`, `hashCode`, and `toString`. Records are final and component fields are final. A record is only shallowly immutable: mutable components still need defensive copies.

**Source file:** [`src/main/java/com/javamasters/oop/Records.java`](src/main/java/com/javamasters/oop/Records.java)  
**Class:** `Records` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 067: Records for Data-Carrying Types.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/records
 */
public class Records {
    public static void main(String[] args) {
        Point origin = new Point(0, 0);
        Point destination = new Point(3, 4);
        System.out.println(destination.distanceFrom(origin));
        System.out.println(destination);
    }

record Point(int x, int y) {
    double distanceFrom(Point other) { return Math.hypot(x - other.x, y - other.y); }
}
}
```

**Representative output**

```text
5.0
Point[x=3, y=4]
```

**Common mistake / instructor note**

Do not use records for every class. Types with complex mutable lifecycle or identity-oriented behavior may need a regular class.

**Practice task**

Create a Money record that validates non-negative amount and normalizes currency.

**Mastery check**

Without looking at the source, explain the key rule behind **Records for Data-Carrying Types**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 068: Sealed Classes and Restricted Hierarchies

**What you learn**

A sealed class or interface lists which types may directly extend or implement it. Permitted subtypes must be final, sealed, or non-sealed. Sealing is useful when a domain has a closed set of variants and exhaustive handling matters.

**Source file:** [`src/main/java/com/javamasters/oop/SealedTypes.java`](src/main/java/com/javamasters/oop/SealedTypes.java)  
**Class:** `SealedTypes` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 068: Sealed Classes and Restricted Hierarchies.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/sealed-types
 */
public class SealedTypes {
    public static void main(String[] args) {
        Result result = new Success("Order created");
        String text = switch (result) {
            case Success success -> "OK: " + success.message();
            case Failure failure -> "ERROR: " + failure.reason();
        };
        System.out.println(text);
    }

sealed interface Result permits Success, Failure { }
record Success(String message) implements Result { }
record Failure(String reason) implements Result { }
}
```

**Representative output**

```text
OK: Order created
```

**Common mistake / instructor note**

Pattern matching for switch is standard in Java 21. Older Java releases may require different syntax or preview flags.

**Practice task**

Add a Pending variant and make every switch over Result handle it.

**Mastery check**

Without looking at the source, explain the key rule behind **Sealed Classes and Restricted Hierarchies**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 069: Designing Immutable Objects

**What you learn**

An immutable object cannot change observable state after construction. Immutability simplifies reasoning, sharing, caching, and concurrency. Use final fields, no mutating methods, constructor validation, and defensive copies for mutable inputs and outputs.

**Source file:** [`src/main/java/com/javamasters/oop/ImmutableObjects.java`](src/main/java/com/javamasters/oop/ImmutableObjects.java)  
**Class:** `ImmutableObjects` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 069: Designing Immutable Objects.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/immutable-objects
 */
public class ImmutableObjects {
    public static void main(String[] args) {
        Student student = new Student("Ada", java.util.List.of("Java", "Algorithms"));
        System.out.println(student.subjects());
        try { student.subjects().add("Networks"); }
        catch (UnsupportedOperationException error) { System.out.println("Collection is immutable"); }
    }

static class Student {
    private final String name;
    private final java.util.List<String> subjects;
    Student(String name, java.util.List<String> subjects) {
        this.name = java.util.Objects.requireNonNull(name);
        this.subjects = java.util.List.copyOf(subjects);
    }
    String name() { return name; }
    java.util.List<String> subjects() { return subjects; }
}
}
```

**Representative output**

```text
[Java, Algorithms]
Collection is immutable
```

**Common mistake / instructor note**

`final List<T>` prevents reference reassignment, not mutation of the list. Use `List.copyOf` or a defensive copy.

**Practice task**

Design an immutable Address class and explain how it protects nested mutable collections.

**Mastery check**

Without looking at the source, explain the key rule behind **Designing Immutable Objects**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 070: equals, hashCode, and toString

**What you learn**

Every class inherits methods from Object. Value objects should implement equals and hashCode consistently: equal objects must have the same hash code. `toString` should help diagnostics without exposing secrets. Records generate these methods from their components.

**Source file:** [`src/main/java/com/javamasters/oop/ObjectMethods.java`](src/main/java/com/javamasters/oop/ObjectMethods.java)  
**Class:** `ObjectMethods` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 070: equals, hashCode, and toString.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/object-methods
 */
public class ObjectMethods {
    public static void main(String[] args) {
        Customer first = new Customer("C-10", "Ada");
        Customer second = new Customer("C-10", "Ada");
        System.out.println(first.equals(second));
        System.out.println(first.hashCode() == second.hashCode());
        System.out.println(first);
    }

static class Customer {
    private final String id, name;
    Customer(String id, String name) { this.id = id; this.name = name; }
    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Customer c)) return false;
        return java.util.Objects.equals(id, c.id) && java.util.Objects.equals(name, c.name);
    }
    @Override public int hashCode() { return java.util.Objects.hash(id, name); }
    @Override public String toString() { return "Customer[id=" + id + ", name=" + name + "]"; }
}
}
```

**Representative output**

```text
true
true
Customer[id=C-10, name=Ada]
```

**Common mistake / instructor note**

Never override equals without considering hashCode. Mutable fields used in equality are dangerous in hash-based collections.

**Practice task**

Implement value equality for Coordinate and test equal objects in a HashSet.

**Mastery check**

Without looking at the source, explain the key rule behind **equals, hashCode, and toString**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 071: Covariant Return Types

**What you learn**

An overriding method may return a subtype of the superclass method’s return type. This lets subclasses provide a more specific result without requiring callers to cast. The override must still respect visibility and the method’s behavioral contract.

**Source file:** [`src/main/java/com/javamasters/oop/CovariantReturns.java`](src/main/java/com/javamasters/oop/CovariantReturns.java)  
**Class:** `CovariantReturns` · **Package:** `com.javamasters.oop`

**Complete example**

```java
package com.javamasters.oop;

/**
 * Lesson 071: Covariant Return Types.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/covariant-returns
 */
public class CovariantReturns {
    public static void main(String[] args) {
        Dog dog = new Dog();
        System.out.println(dog.create().getClass().getSimpleName());
    }

static class Animal { Animal create() { return new Animal(); } }
static class Dog extends Animal { @Override Dog create() { return new Dog(); } }
}
```

**Representative output**

```text
Dog
```

**Common mistake / instructor note**

Covariant return types apply to references, not arbitrary primitive conversions. Preserve the semantic contract.

**Practice task**

Create Document.copy() and override it in PdfDocument with a covariant return type.

**Mastery check**

Without looking at the source, explain the key rule behind **Covariant Return Types**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

## Exceptions and Error Handling

Represent failure explicitly, preserve diagnostic information, and manage resources deterministically.

**Track size:** 8 lessons · **Lessons:** 072–079

```mermaid
flowchart TD
    A[Operation begins] --> B{Normal completion?}
    B -- Yes --> C[Return result]
    B -- No --> D[Throw exception]
    D --> E{Matching catch?}
    E -- Yes --> F[Handle or translate]
    E -- No --> G[Propagate to caller]
    F --> H[finally / resource cleanup]
    G --> H
```

### Lesson 072: try / catch Exception Handling

**What you learn**

Exceptions represent abnormal conditions that interrupt normal execution. A `try` block encloses risky code; a `catch` block handles a compatible exception. Handle an exception where the program can make a meaningful recovery decision. Avoid catching broad exceptions merely to keep running.

**Source file:** [`src/main/java/com/javamasters/exceptions/TryCatch.java`](src/main/java/com/javamasters/exceptions/TryCatch.java)  
**Class:** `TryCatch` · **Package:** `com.javamasters.exceptions`

**Complete example**

```java
package com.javamasters.exceptions;

/**
 * Lesson 072: try / catch Exception Handling.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh exceptions/try-catch
 */
public class TryCatch {
    public static void main(String[] args) {
        String raw = "42x";
        try {
            int value = Integer.parseInt(raw);
            System.out.println(value);
        } catch (NumberFormatException error) {
            System.out.println("Invalid integer: " + raw);
        }
    }
}
```

**Representative output**

```text
Invalid integer: 42x
```

**Common mistake / instructor note**

An empty catch block hides failure. Log, translate, recover, or rethrow with context; do not silently discard it.

**Practice task**

Parse a user-supplied quantity and return a validation message instead of terminating.

**Mastery check**

Without looking at the source, explain the key rule behind **try / catch Exception Handling**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 073: Multi-Catch

**What you learn**

A multi-catch block handles several unrelated exception types with one shared response. Use it only when recovery behavior is genuinely identical. Keep exception types specific and separate those requiring different actions.

**Source file:** [`src/main/java/com/javamasters/exceptions/MultiCatch.java`](src/main/java/com/javamasters/exceptions/MultiCatch.java)  
**Class:** `MultiCatch` · **Package:** `com.javamasters.exceptions`

**Complete example**

```java
package com.javamasters.exceptions;

/**
 * Lesson 073: Multi-Catch.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh exceptions/multi-catch
 */
public class MultiCatch {
    public static void main(String[] args) {
        String value = "not-a-number";
        try {
            int parsed = Integer.parseInt(value);
            System.out.println(100 / parsed);
        } catch (NumberFormatException | ArithmeticException error) {
            System.out.println("Cannot calculate: " + error.getClass().getSimpleName());
        }
    }
}
```

**Representative output**

```text
Cannot calculate: NumberFormatException
```

**Common mistake / instructor note**

Alternatives in a multi-catch cannot be related by subclassing.

**Practice task**

Handle invalid numeric input and division by zero, comparing separate catches with multi-catch.

**Mastery check**

Without looking at the source, explain the key rule behind **Multi-Catch**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 074: finally Block

**What you learn**

A `finally` block normally runs after `try` and `catch`, whether an exception occurs or not. Historically it was used for cleanup, but try-with-resources is safer for closeable resources. Avoid returning from finally because it can suppress exceptions or override earlier return values.

**Source file:** [`src/main/java/com/javamasters/exceptions/Finally.java`](src/main/java/com/javamasters/exceptions/Finally.java)  
**Class:** `Finally` · **Package:** `com.javamasters.exceptions`

**Complete example**

```java
package com.javamasters.exceptions;

/**
 * Lesson 074: finally Block.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh exceptions/finally
 */
public class Finally {
    public static void main(String[] args) {
        try {
            System.out.println("Work started");
            throw new IllegalStateException("simulated failure");
        } catch (IllegalStateException error) {
            System.out.println("Handled");
        } finally {
            System.out.println("Cleanup path");
        }
    }
}
```

**Representative output**

```text
Work started
Handled
Cleanup path
```

**Common mistake / instructor note**

Do not put control flow in finally that hides exceptions. Prefer try-with-resources for AutoCloseable values.

**Practice task**

Write a method that proves finally runs on success and failure.

**Mastery check**

Without looking at the source, explain the key rule behind **finally Block**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 075: throw and Exception Objects

**What you learn**

The `throw` statement explicitly signals an exception. Choose an exception that describes the violated contract and include a useful message. Exceptions should not be normal control flow for expected alternatives; use return values or domain types when failure is part of normal business logic.

**Source file:** [`src/main/java/com/javamasters/exceptions/Throw.java`](src/main/java/com/javamasters/exceptions/Throw.java)  
**Class:** `Throw` · **Package:** `com.javamasters.exceptions`

**Complete example**

```java
package com.javamasters.exceptions;

/**
 * Lesson 075: throw and Exception Objects.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh exceptions/throw
 */
public class Throw {
    public static void main(String[] args) {
        try { validateAge(15); }
        catch (IllegalArgumentException error) { System.out.println(error.getMessage()); }
    }

static void validateAge(int age) {
    if (age < 18) throw new IllegalArgumentException("Age must be at least 18");
}
}
```

**Representative output**

```text
Age must be at least 18
```

**Common mistake / instructor note**

Throwing generic Exception loses meaning. Use a suitable standard or domain-specific exception.

**Practice task**

Make withdraw reject negative amounts and distinguish insufficient funds.

**Mastery check**

Without looking at the source, explain the key rule behind **throw and Exception Objects**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 076: throws and Exception Propagation

**What you learn**

A method declares checked exceptions with `throws`. A caller must catch or declare them, making part of the failure contract visible. Unchecked exceptions need not be declared, although important runtime failures should still be documented.

**Source file:** [`src/main/java/com/javamasters/exceptions/ThrowsPropagation.java`](src/main/java/com/javamasters/exceptions/ThrowsPropagation.java)  
**Class:** `ThrowsPropagation` · **Package:** `com.javamasters.exceptions`

**Complete example**

```java
package com.javamasters.exceptions;

/**
 * Lesson 076: throws and Exception Propagation.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh exceptions/throws-propagation
 */
public class ThrowsPropagation {
    public static void main(String[] args) {
        try {
            System.out.println(readFirstLine(java.nio.file.Path.of("/path/missing")));
        } catch (java.io.IOException error) {
            System.out.println("I/O failed: " + error.getClass().getSimpleName());
        }
    }

static String readFirstLine(java.nio.file.Path path) throws java.io.IOException {
    try (var reader = java.nio.file.Files.newBufferedReader(path)) { return reader.readLine(); }
}
}
```

**Representative output**

```text
I/O failed: NoSuchFileException
```

**Common mistake / instructor note**

Do not add `throws Exception` everywhere to silence the compiler. Propagate at appropriate boundaries and translate only when adding useful context.

**Practice task**

Create a file-reading method that declares IOException and decide which layer handles it.

**Mastery check**

Without looking at the source, explain the key rule behind **throws and Exception Propagation**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 077: Custom Exceptions

**What you learn**

A custom exception gives a domain failure a meaningful type and can carry structured context. Extend RuntimeException for an unchecked condition; extend Exception when callers should explicitly handle a checked condition. Keep the hierarchy small and intentional.

**Source file:** [`src/main/java/com/javamasters/exceptions/CustomExceptions.java`](src/main/java/com/javamasters/exceptions/CustomExceptions.java)  
**Class:** `CustomExceptions` · **Package:** `com.javamasters.exceptions`

**Complete example**

```java
package com.javamasters.exceptions;

/**
 * Lesson 077: Custom Exceptions.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh exceptions/custom-exceptions
 */
public class CustomExceptions {
    public static void main(String[] args) {
        try { reserveSeats(0); }
        catch (InvalidReservationException error) { System.out.println(error.getMessage()); }
    }

static class InvalidReservationException extends RuntimeException {
    InvalidReservationException(String message) { super(message); }
}
static void reserveSeats(int count) {
    if (count <= 0) throw new InvalidReservationException("Seat count must be positive");
}
}
```

**Representative output**

```text
Seat count must be positive
```

**Common mistake / instructor note**

Create a custom type when callers need to distinguish the failure programmatically, not merely for different wording.

**Practice task**

Create InsufficientStockException with requested and available quantities.

**Mastery check**

Without looking at the source, explain the key rule behind **Custom Exceptions**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 078: try-with-resources

**What you learn**

Try-with-resources closes resources implementing AutoCloseable automatically. Resources close in reverse initialization order even if the body fails. Use it for files, streams, sockets, and other closeable objects. Exceptions from cleanup are preserved as suppressed exceptions.

**Source file:** [`src/main/java/com/javamasters/exceptions/TryWithResources.java`](src/main/java/com/javamasters/exceptions/TryWithResources.java)  
**Class:** `TryWithResources` · **Package:** `com.javamasters.exceptions`

**Complete example**

```java
package com.javamasters.exceptions;

/**
 * Lesson 078: try-with-resources.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh exceptions/try-with-resources
 */
public class TryWithResources {
    public static void main(String[] args) throws Exception {
        var file = java.nio.file.Files.createTempFile("lesson-", ".txt");
        try (var writer = java.nio.file.Files.newBufferedWriter(file)) { writer.write("Resource safely closed"); }
        try (var reader = java.nio.file.Files.newBufferedReader(file)) { System.out.println(reader.readLine()); }
        java.nio.file.Files.deleteIfExists(file);
    }
}
```

**Representative output**

```text
Resource safely closed
```

**Common mistake / instructor note**

Do not manually call close in finally when try-with-resources expresses the lifecycle. Ensure temporary files are removed on failure too.

**Practice task**

Open two resources in one statement and explain the reverse close order.

**Mastery check**

Without looking at the source, explain the key rule behind **try-with-resources**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 079: Checked and Unchecked Exceptions

**What you learn**

Checked exceptions are verified by the compiler and must be caught or declared. Unchecked exceptions extend RuntimeException and often indicate invalid arguments or violated invariants. The distinction is about API ergonomics and caller responsibility, not severity.

**Source file:** [`src/main/java/com/javamasters/exceptions/CheckedUnchecked.java`](src/main/java/com/javamasters/exceptions/CheckedUnchecked.java)  
**Class:** `CheckedUnchecked` · **Package:** `com.javamasters.exceptions`

**Complete example**

```java
package com.javamasters.exceptions;

/**
 * Lesson 079: Checked and Unchecked Exceptions.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh exceptions/checked-unchecked
 */
public class CheckedUnchecked {
    public static void main(String[] args) {
        System.out.println("Checked: IOException extends Exception");
        System.out.println("Unchecked: IllegalArgumentException extends RuntimeException");
        System.out.println("RuntimeException is unchecked");
    }
}
```

**Representative output**

```text
Checked: IOException extends Exception
Unchecked: IllegalArgumentException extends RuntimeException
RuntimeException is unchecked
```

**Common mistake / instructor note**

Checked does not mean more serious; unchecked does not mean ignorable. Choose based on the caller’s ability and responsibility to recover.

**Practice task**

Classify failures in a file-import workflow as checked or unchecked and justify each choice.

**Mastery check**

Without looking at the source, explain the key rule behind **Checked and Unchecked Exceptions**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

## Generics and the Java Collections Framework

Choose collection types based on ordering, uniqueness, lookup behavior, mutability, and performance. Understand type safety and generic variance.

**Track size:** 17 lessons · **Lessons:** 080–096

```mermaid
flowchart TD
    A[What is the data requirement?] --> B{Need key/value lookup?}
    B -- Yes --> C[Map]
    B -- No --> D{Unique elements?}
    D -- Yes --> E[Set]
    D -- No --> F{Index and positional access?}
    F -- Yes --> G[List]
    F -- No --> H{FIFO or priority processing?}
    H -- FIFO --> I[Queue / Deque]
    H -- Priority --> J[PriorityQueue]
```

### Lesson 080: Java Collections Framework

**What you learn**

The Collections Framework supplies interfaces and implementations for groups of objects. List preserves sequence and allows duplicates; Set models uniqueness; Queue models pending work; Map stores key-value associations. Depend on interfaces and choose implementations based on ordering, lookup, mutation, and concurrency needs.

**Source file:** [`src/main/java/com/javamasters/collections/CollectionsFramework.java`](src/main/java/com/javamasters/collections/CollectionsFramework.java)  
**Class:** `CollectionsFramework` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 080: Java Collections Framework.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/collections-framework
 */
public class CollectionsFramework {
    public static void main(String[] args) {
        java.util.List<String> tasks = new java.util.ArrayList<>();
        tasks.add("design"); tasks.add("implement");
        java.util.Set<String> unique = new java.util.LinkedHashSet<>(tasks);
        java.util.Map<String, Integer> estimates = java.util.Map.of("design", 2, "implement", 5);
        System.out.println(tasks); System.out.println(unique); System.out.println(estimates.get("implement"));
    }
}
```

**Representative output**

```text
[design, implement]
[design, implement]
5
```

**Common mistake / instructor note**

A Map is not a Collection, even though it is part of the framework. Choose the abstraction before choosing its implementation.

**Practice task**

Model a catalogue using a List, Set, and Map; explain the role of each structure.

**Mastery check**

Without looking at the source, explain the key rule behind **Java Collections Framework**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 081: ArrayList

**What you learn**

ArrayList is a resizable array implementing List. Indexed access is fast; append is amortized constant time; insertion near the beginning shifts elements. It is a strong default list when random access and iteration are common.

**Source file:** [`src/main/java/com/javamasters/collections/Arraylist.java`](src/main/java/com/javamasters/collections/Arraylist.java)  
**Class:** `Arraylist` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 081: ArrayList.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/arraylist
 */
public class Arraylist {
    public static void main(String[] args) {
        java.util.List<String> languages = new java.util.ArrayList<>();
        languages.add("Java"); languages.add("Kotlin"); languages.add(1, "Scala");
        languages.remove("Scala");
        System.out.println(languages.get(0)); System.out.println(languages);
    }
}
```

**Representative output**

```text
Java
[Java, Kotlin]
```

**Common mistake / instructor note**

Removing by index and removing by value are different overloads. For List<Integer>, remove(1) removes index one; remove(Integer.valueOf(1)) removes value one.

**Practice task**

Build a task list, update one task, remove a completed task, and print the remaining tasks.

**Mastery check**

Without looking at the source, explain the key rule behind **ArrayList**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 082: LinkedList

**What you learn**

LinkedList is a doubly linked list implementing List and Deque. It supports efficient operations at both ends, but indexed access requires traversal and it uses more memory than ArrayList. Consider ArrayDeque for stack and queue behavior.

**Source file:** [`src/main/java/com/javamasters/collections/Linkedlist.java`](src/main/java/com/javamasters/collections/Linkedlist.java)  
**Class:** `Linkedlist` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 082: LinkedList.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/linkedlist
 */
public class Linkedlist {
    public static void main(String[] args) {
        java.util.LinkedList<String> history = new java.util.LinkedList<>();
        history.addFirst("Home"); history.addLast("Products"); history.addLast("Details");
        System.out.println(history.getFirst()); System.out.println(history.getLast());
    }
}
```

**Representative output**

```text
Home
Details
```

**Common mistake / instructor note**

Do not select LinkedList simply because insertion is mentioned. Measure actual access patterns; ArrayList is often faster and more compact.

**Practice task**

Compare how browser history uses operations at the ends and by index.

**Mastery check**

Without looking at the source, explain the key rule behind **LinkedList**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 083: HashSet and Uniqueness

**What you learn**

HashSet stores unique elements using hashing. Add, remove, and contains are expected O(1) with well-distributed hashes. Iteration order is unspecified. Custom elements need consistent equals and hashCode implementations.

**Source file:** [`src/main/java/com/javamasters/collections/Hashset.java`](src/main/java/com/javamasters/collections/Hashset.java)  
**Class:** `Hashset` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 083: HashSet and Uniqueness.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/hashset
 */
public class Hashset {
    public static void main(String[] args) {
        java.util.Set<String> skills = new java.util.HashSet<>();
        skills.add("Java"); skills.add("SQL"); skills.add("Java");
        System.out.println(skills.size());
        System.out.println(skills.contains("SQL"));
    }
}
```

**Representative output**

```text
2
true
```

**Common mistake / instructor note**

Do not mutate fields used by hashCode while an element is stored in a HashSet; the collection may no longer find it.

**Practice task**

Normalize email addresses and ensure a set rejects duplicate addresses.

**Mastery check**

Without looking at the source, explain the key rule behind **HashSet and Uniqueness**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 084: LinkedHashSet

**What you learn**

LinkedHashSet combines hash-based uniqueness with insertion-order iteration. It is useful when duplicates must be removed without losing the order of first appearance. Use TreeSet for sorted order.

**Source file:** [`src/main/java/com/javamasters/collections/Linkedhashset.java`](src/main/java/com/javamasters/collections/Linkedhashset.java)  
**Class:** `Linkedhashset` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 084: LinkedHashSet.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/linkedhashset
 */
public class Linkedhashset {
    public static void main(String[] args) {
        java.util.Set<String> regions = new java.util.LinkedHashSet<>();
        regions.add("EU"); regions.add("US"); regions.add("EU"); regions.add("APAC");
        System.out.println(regions);
    }
}
```

**Representative output**

```text
[EU, US, APAC]
```

**Common mistake / instructor note**

Insertion order is not sorted order. Use TreeSet when comparator-based order is required.

**Practice task**

Deduplicate tags while preserving first-seen order.

**Mastery check**

Without looking at the source, explain the key rule behind **LinkedHashSet**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 085: TreeSet and Sorted Sets

**What you learn**

TreeSet stores elements in sorted order using natural ordering or a comparator. It implements NavigableSet, with operations such as floor, ceiling, lower, and higher. Tree operations are generally O(log n).

**Source file:** [`src/main/java/com/javamasters/collections/Treeset.java`](src/main/java/com/javamasters/collections/Treeset.java)  
**Class:** `Treeset` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 085: TreeSet and Sorted Sets.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/treeset
 */
public class Treeset {
    public static void main(String[] args) {
        java.util.NavigableSet<Integer> levels = new java.util.TreeSet<>();
        levels.addAll(java.util.List.of(30, 10, 20, 40));
        System.out.println(levels);
        System.out.println(levels.floor(25) + " / " + levels.higher(25));
    }
}
```

**Representative output**

```text
[10, 20, 30, 40]
20 / 30
```

**Common mistake / instructor note**

A comparator inconsistent with equals can make comparator-equal elements behave as duplicates.

**Practice task**

Store unique event timestamps in sorted order and query the nearest earlier and later values.

**Mastery check**

Without looking at the source, explain the key rule behind **TreeSet and Sorted Sets**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 086: HashMap

**What you learn**

HashMap stores key-value pairs and provides expected constant-time lookup and update. Keys are unique; putting an existing key replaces its value. It permits one null key and null values, but null should be a deliberate domain choice. Iteration order is unspecified.

**Source file:** [`src/main/java/com/javamasters/collections/Hashmap.java`](src/main/java/com/javamasters/collections/Hashmap.java)  
**Class:** `Hashmap` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 086: HashMap.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/hashmap
 */
public class Hashmap {
    public static void main(String[] args) {
        java.util.Map<String, Integer> inventory = new java.util.HashMap<>();
        inventory.put("BOOK", 12); inventory.put("PEN", 40);
        inventory.merge("BOOK", 3, Integer::sum);
        System.out.println(inventory.get("BOOK"));
        System.out.println(inventory.getOrDefault("BAG", 0));
    }
}
```

**Representative output**

```text
15
0
```

**Common mistake / instructor note**

Keys need stable equality and hash behavior. Use merge or compute for compound updates instead of fragile get-then-put sequences.

**Practice task**

Count word frequencies in a paragraph using HashMap.

**Mastery check**

Without looking at the source, explain the key rule behind **HashMap**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 087: LinkedHashMap

**What you learn**

LinkedHashMap preserves encounter order, normally insertion order. It helps produce predictable iteration and deterministic output. It can also be configured for access order, which can support an LRU cache.

**Source file:** [`src/main/java/com/javamasters/collections/Linkedhashmap.java`](src/main/java/com/javamasters/collections/Linkedhashmap.java)  
**Class:** `Linkedhashmap` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 087: LinkedHashMap.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/linkedhashmap
 */
public class Linkedhashmap {
    public static void main(String[] args) {
        java.util.Map<String, Integer> steps = new java.util.LinkedHashMap<>();
        steps.put("plan", 1); steps.put("build", 2); steps.put("test", 3);
        System.out.println(steps.keySet());
    }
}
```

**Representative output**

```text
[plan, build, test]
```

**Common mistake / instructor note**

An insertion-ordered map is not automatically an LRU cache; access-order configuration and eviction logic are separate.

**Practice task**

Build an insertion-ordered configuration map and prove updating a value does not change its position.

**Mastery check**

Without looking at the source, explain the key rule behind **LinkedHashMap**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 088: TreeMap

**What you learn**

TreeMap stores key-value pairs in sorted key order and implements NavigableMap. It supports ordered indexes and range queries. Core operations are generally O(log n), unlike expected O(1) HashMap lookup.

**Source file:** [`src/main/java/com/javamasters/collections/Treemap.java`](src/main/java/com/javamasters/collections/Treemap.java)  
**Class:** `Treemap` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 088: TreeMap.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/treemap
 */
public class Treemap {
    public static void main(String[] args) {
        java.util.NavigableMap<Integer, String> grades = new java.util.TreeMap<>();
        grades.put(90, "A"); grades.put(70, "C"); grades.put(80, "B");
        System.out.println(grades);
        System.out.println(grades.floorEntry(85));
    }
}
```

**Representative output**

```text
{70=C, 80=B, 90=A}
80=B
```

**Common mistake / instructor note**

TreeMap sorts keys, not values. Provide a comparator if natural key order is not appropriate.

**Practice task**

Map score thresholds to grades and find the greatest threshold not exceeding a score.

**Mastery check**

Without looking at the source, explain the key rule behind **TreeMap**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 089: Queue and Deque

**What you learn**

Queue models elements waiting to be processed. Deque supports insertion and removal at both ends and can act as FIFO or LIFO. Prefer Deque over legacy Stack. Queue operations differ in whether an empty/full condition returns a special value or throws.

**Source file:** [`src/main/java/com/javamasters/collections/QueueDeque.java`](src/main/java/com/javamasters/collections/QueueDeque.java)  
**Class:** `QueueDeque` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 089: Queue and Deque.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/queue-deque
 */
public class QueueDeque {
    public static void main(String[] args) {
        java.util.Deque<String> jobs = new java.util.ArrayDeque<>();
        jobs.offerLast("email"); jobs.offerLast("invoice");
        System.out.println(jobs.pollFirst());
        jobs.push("urgent"); System.out.println(jobs.pop());
        System.out.println(jobs);
    }
}
```

**Representative output**

```text
email
urgent
[invoice]
```

**Common mistake / instructor note**

ArrayDeque does not allow null elements. Choose throwing or sentinel-returning methods based on the contract.

**Practice task**

Use a Deque to test whether a string is a palindrome, ignoring spaces and case.

**Mastery check**

Without looking at the source, explain the key rule behind **Queue and Deque**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 090: PriorityQueue

**What you learn**

PriorityQueue orders by priority, not insertion order. By default it uses natural ordering; a comparator can define another priority. Its head is the least element under that order. Iteration does not produce a sorted sequence; repeatedly poll to consume priority order.

**Source file:** [`src/main/java/com/javamasters/collections/PriorityQueue.java`](src/main/java/com/javamasters/collections/PriorityQueue.java)  
**Class:** `PriorityQueue` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 090: PriorityQueue.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/priority-queue
 */
public class PriorityQueue {
    public static void main(String[] args) {
        var queue = new java.util.PriorityQueue<Integer>();
        queue.addAll(java.util.List.of(8, 2, 5));
        while (!queue.isEmpty()) System.out.print(queue.poll() + " ");
    }
}
```

**Representative output**

```text
2 5 8
```

**Common mistake / instructor note**

Do not assume toString or iteration shows sorted order. Use poll when priority order matters.

**Practice task**

Create a job queue that prioritizes urgent jobs and breaks ties predictably.

**Mastery check**

Without looking at the source, explain the key rule behind **PriorityQueue**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 091: Iterator and Safe Traversal

**What you learn**

Iterator exposes hasNext and next, and may support removal. Many iterators are fail-fast: they detect structural modification outside the iterator and throw ConcurrentModificationException. This is a bug detector, not a concurrency guarantee.

**Source file:** [`src/main/java/com/javamasters/collections/Iterator.java`](src/main/java/com/javamasters/collections/Iterator.java)  
**Class:** `Iterator` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 091: Iterator and Safe Traversal.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/iterator
 */
public class Iterator {
    public static void main(String[] args) {
        var names = new java.util.ArrayList<>(java.util.List.of("Ada", "Bob", "Grace"));
        var iterator = names.iterator();
        while (iterator.hasNext()) if (iterator.next().startsWith("B")) iterator.remove();
        System.out.println(names);
    }
}
```

**Representative output**

```text
[Ada, Grace]
```

**Common mistake / instructor note**

Do not structurally modify an ArrayList inside an enhanced-for loop. Use Iterator.remove or removeIf.

**Practice task**

Remove inactive users using both removeIf and an explicit iterator.

**Mastery check**

Without looking at the source, explain the key rule behind **Iterator and Safe Traversal**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 092: Comparable and Natural Ordering

**What you learn**

Comparable defines a type’s natural order through compareTo. It is useful when one default ordering is intrinsic to the type. The contract requires sign consistency and transitivity; ideally natural order is consistent with equals.

**Source file:** [`src/main/java/com/javamasters/collections/ComparableLesson.java`](src/main/java/com/javamasters/collections/ComparableLesson.java)  
**Class:** `ComparableLesson` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 092: Comparable and Natural Ordering.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/comparable
 */
public class ComparableLesson {
    public static void main(String[] args) {
        var versions = new java.util.ArrayList<>(java.util.List.of(new Version(2, 0), new Version(1, 9), new Version(1, 10)));
        java.util.Collections.sort(versions);
        System.out.println(versions);
    }

static class Version implements Comparable<Version> {
    private final int major, minor;
    Version(int major, int minor) { this.major = major; this.minor = minor; }
    public int compareTo(Version other) {
        int result = Integer.compare(major, other.major);
        return result != 0 ? result : Integer.compare(minor, other.minor);
    }
    public String toString() { return major + "." + minor; }
}
}
```

**Representative output**

```text
[1.9, 1.10, 2.0]
```

**Common mistake / instructor note**

Avoid comparing numbers by concatenating strings and avoid subtraction that can overflow. Use Integer.compare.

**Practice task**

Implement Comparable for semantic versions and test major/minor combinations.

**Mastery check**

Without looking at the source, explain the key rule behind **Comparable and Natural Ordering**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 093: Comparator and Custom Ordering

**What you learn**

Comparator defines an external order and allows several sort orders for one type. Factory methods such as comparing, thenComparing, and reversed compose readable rules. Use a Comparator when natural order is not the only useful business order.

**Source file:** [`src/main/java/com/javamasters/collections/Comparator.java`](src/main/java/com/javamasters/collections/Comparator.java)  
**Class:** `Comparator` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 093: Comparator and Custom Ordering.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/comparator
 */
public class Comparator {
    public static void main(String[] args) {
        var names = new java.util.ArrayList<>(java.util.List.of("Grace", "Ada", "Alan"));
        names.sort(java.util.Comparator.comparingInt(String::length).thenComparing(java.util.Comparator.naturalOrder()));
        System.out.println(names);
    }
}
```

**Representative output**

```text
[Ada, Alan, Grace]
```

**Common mistake / instructor note**

Avoid comparator subtraction such as `a.score - b.score`; it can overflow. Use comparator factories or Integer.compare.

**Practice task**

Sort employees by department, salary descending, then name ascending.

**Mastery check**

Without looking at the source, explain the key rule behind **Comparator and Custom Ordering**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 094: Generic Classes

**What you learn**

A generic class declares type parameters supplied by its users. The compiler checks operations for type safety and inserts required casts where appropriate. Generic types are invariant: List<String> is not a subtype of List<Object>, even though String is a subtype of Object.

**Source file:** [`src/main/java/com/javamasters/collections/GenericClasses.java`](src/main/java/com/javamasters/collections/GenericClasses.java)  
**Class:** `GenericClasses` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 094: Generic Classes.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/generic-classes
 */
public class GenericClasses {
    public static void main(String[] args) {
        Box<String> message = new Box<>("Type-safe Java");
        Box<Integer> answer = new Box<>(42);
        System.out.println(message.get());
        System.out.println(answer.get());
    }

static class Box<T> {
    private final T value;
    Box(T value) { this.value = value; }
    T get() { return value; }
}
}
```

**Representative output**

```text
Type-safe Java
42
```

**Common mistake / instructor note**

Raw types bypass generic checks. Prefer parameterized types and the diamond operator.

**Practice task**

Create a Pair<K,V> for a product code and its stock count.

**Mastery check**

Without looking at the source, explain the key rule behind **Generic Classes**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 095: Bounded Type Parameters

**What you learn**

A type parameter can have an upper bound such as `T extends Number`, making the bound’s methods available. Multiple bounds can combine a class and interfaces, with the class first. Bounds describe what the algorithm requires from input types.

**Source file:** [`src/main/java/com/javamasters/collections/BoundedGenerics.java`](src/main/java/com/javamasters/collections/BoundedGenerics.java)  
**Class:** `BoundedGenerics` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 095: Bounded Type Parameters.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/bounded-generics
 */
public class BoundedGenerics {
    public static void main(String[] args) {
        System.out.println(sumNumbers(java.util.List.of(1, 2, 3)));
        System.out.println(sumNumbers(java.util.List.of(1.5, 2.5)));
    }

static <T extends Number> double sumNumbers(java.util.List<T> values) {
    double total = 0;
    for (T value : values) total += value.doubleValue();
    return total;
}
}
```

**Representative output**

```text
6.0
4.0
```

**Common mistake / instructor note**

A bound is a compile-time API constraint, not a runtime check for arbitrary objects. Generic types are subject to type erasure.

**Practice task**

Write a generic method that finds the maximum Comparable value.

**Mastery check**

Without looking at the source, explain the key rule behind **Bounded Type Parameters**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 096: Wildcards and PECS

**What you learn**

Wildcards express variance at use sites. `? extends T` suits a producer of T; `? super T` suits a consumer of T. PECS (“Producer Extends, Consumer Super”) is a useful mnemonic, but the actual method contract should guide the choice.

**Source file:** [`src/main/java/com/javamasters/collections/WildcardsPecs.java`](src/main/java/com/javamasters/collections/WildcardsPecs.java)  
**Class:** `WildcardsPecs` · **Package:** `com.javamasters.collections`

**Complete example**

```java
package com.javamasters.collections;

/**
 * Lesson 096: Wildcards and PECS.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/wildcards-pecs
 */
public class WildcardsPecs {
    public static void main(String[] args) {
        java.util.List<Integer> source = java.util.List.of(2, 4, 6);
        java.util.List<Number> destination = new java.util.ArrayList<>();
        copyValues(source, destination);
        System.out.println(destination);
    }

static <T> void copyValues(java.util.List<? extends T> from, java.util.List<? super T> to) {
    for (T value : from) to.add(value);
}
}
```

**Representative output**

```text
[2, 4, 6]
```

**Common mistake / instructor note**

A List<? extends Number> is safe to read as Number but not to add arbitrary Number values to. A List<? super Integer> can accept Integers.

**Practice task**

Implement a generic copy method reading ? extends T and writing ? super T.

**Mastery check**

Without looking at the source, explain the key rule behind **Wildcards and PECS**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

## Functional Programming and the Stream API

Use lambdas, functional interfaces, streams, collectors, Optional, and method references to express transformations clearly.

**Track size:** 12 lessons · **Lessons:** 097–108

### Lesson 097: Lambda Expressions

**What you learn**

A lambda is a concise implementation of a functional interface. It can be passed as behavior or supplied to collection and stream operations. Lambdas work best when behavior is small and local; larger business workflows deserve named methods or classes.

**Source file:** [`src/main/java/com/javamasters/functional/Lambda.java`](src/main/java/com/javamasters/functional/Lambda.java)  
**Class:** `Lambda` · **Package:** `com.javamasters.functional`

**Complete example**

```java
package com.javamasters.functional;

/**
 * Lesson 097: Lambda Expressions.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/lambda
 */
public class Lambda {
    public static void main(String[] args) {
        java.util.List<String> names = java.util.List.of("ada", "grace", "alan");
        names.forEach(name -> System.out.println(name.toUpperCase()));
    }
}
```

**Representative output**

```text
ADA
GRACE
ALAN
```

**Common mistake / instructor note**

A lambda can capture local variables only when they are final or effectively final. Do not hide complex workflows inside lambdas.

**Practice task**

Sort orders by total with a lambda comparator, then extract it into a named method.

**Mastery check**

Without looking at the source, explain the key rule behind **Lambda Expressions**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 098: Functional Interfaces

**What you learn**

A functional interface has exactly one abstract method and can be implemented by a lambda or method reference. `@FunctionalInterface` documents intent and asks the compiler to verify the contract. Default and static methods do not count as additional abstract methods.

**Source file:** [`src/main/java/com/javamasters/functional/FunctionalInterfaceLesson.java`](src/main/java/com/javamasters/functional/FunctionalInterfaceLesson.java)  
**Class:** `FunctionalInterfaceLesson` · **Package:** `com.javamasters.functional`

**Complete example**

```java
package com.javamasters.functional;

/**
 * Lesson 098: Functional Interfaces.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/functional-interface
 */
public class FunctionalInterfaceLesson {
    public static void main(String[] args) {
        Greeting greeting = name -> "Hello, " + name;
        System.out.println(greeting.messageFor("Ada"));
    }

@FunctionalInterface
interface Greeting { String messageFor(String name); }
}
```

**Representative output**

```text
Hello, Ada
```

**Common mistake / instructor note**

There can be only one abstract method. A marker interface is not automatically a functional interface.

**Practice task**

Define a price-rule functional interface and implement fixed and percentage discounts.

**Mastery check**

Without looking at the source, explain the key rule behind **Functional Interfaces**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 099: Predicate: Boolean Conditions as Values

**What you learn**

Predicate<T> represents a function that accepts a value and returns boolean. It is used for filtering, validation, and matching. Predicates compose with `and`, `or`, and `negate`, creating reusable rules instead of embedding every condition in a loop.

**Source file:** [`src/main/java/com/javamasters/functional/Predicate.java`](src/main/java/com/javamasters/functional/Predicate.java)  
**Class:** `Predicate` · **Package:** `com.javamasters.functional`

**Complete example**

```java
package com.javamasters.functional;

/**
 * Lesson 099: Predicate: Boolean Conditions as Values.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/predicate
 */
public class Predicate {
    public static void main(String[] args) {
        var adult = (java.util.function.Predicate<Integer>) age -> age >= 18;
        var valid = adult.and(age -> age <= 120);
        System.out.println(valid.test(29));
        System.out.println(valid.test(150));
    }
}
```

**Representative output**

```text
true
false
```

**Common mistake / instructor note**

Predicates should ideally be free of side effects so they can be reused safely in filtering and parallel pipelines.

**Practice task**

Compose predicates for a username: minimum length, allowed characters, and no leading whitespace.

**Mastery check**

Without looking at the source, explain the key rule behind **Predicate: Boolean Conditions as Values**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 100: Function: Transforming Values

**What you learn**

Function<T,R> represents a transformation from T to R. It supports mapping, adapting, and composing transformations with `andThen` and `compose`. Meaningful names keep function chains understandable.

**Source file:** [`src/main/java/com/javamasters/functional/Function.java`](src/main/java/com/javamasters/functional/Function.java)  
**Class:** `Function` · **Package:** `com.javamasters.functional`

**Complete example**

```java
package com.javamasters.functional;

/**
 * Lesson 100: Function: Transforming Values.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/function
 */
public class Function {
    public static void main(String[] args) {
        java.util.function.Function<String, Integer> length = String::length;
        java.util.function.Function<Integer, Integer> twice = n -> n * 2;
        var pipeline = length.andThen(twice);
        System.out.println(pipeline.apply("Java"));
    }
}
```

**Representative output**

```text
8
```

**Common mistake / instructor note**

Composition can become opaque when every stage is anonymous. Name and test important transformations.

**Practice task**

Normalize a product code, measure its length, and map it to a category through Functions.

**Mastery check**

Without looking at the source, explain the key rule behind **Function: Transforming Values**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 101: Consumer and Supplier

**What you learn**

Consumer<T> accepts a value and returns no result, usually performing an action. Supplier<T> provides a value without input. They support callbacks, value factories, and deferred fallback creation. A Supplier is lazy only if its `get()` call is deferred.

**Source file:** [`src/main/java/com/javamasters/functional/ConsumerSupplier.java`](src/main/java/com/javamasters/functional/ConsumerSupplier.java)  
**Class:** `ConsumerSupplier` · **Package:** `com.javamasters.functional`

**Complete example**

```java
package com.javamasters.functional;

/**
 * Lesson 101: Consumer and Supplier.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/consumer-supplier
 */
public class ConsumerSupplier {
    public static void main(String[] args) {
        java.util.function.Supplier<String> requestId = () -> "REQ-" + 2048;
        java.util.function.Consumer<String> audit = value -> System.out.println("AUDIT " + value);
        audit.accept(requestId.get());
    }
}
```

**Representative output**

```text
AUDIT REQ-2048
```

**Common mistake / instructor note**

Avoid suppliers with surprising side effects. A Supplier does not make a value lazy unless evaluation is actually deferred.

**Practice task**

Use a Supplier to create a default configuration value only when a property is missing.

**Mastery check**

Without looking at the source, explain the key rule behind **Consumer and Supplier**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 102: Method References

**What you learn**

A method reference is a concise lambda that delegates to an existing method or constructor. The main forms include static, bound instance, unbound instance, and constructor references. Use one when it improves readability; a lambda is clearer when extra context or transformation is required.

**Source file:** [`src/main/java/com/javamasters/functional/MethodReference.java`](src/main/java/com/javamasters/functional/MethodReference.java)  
**Class:** `MethodReference` · **Package:** `com.javamasters.functional`

**Complete example**

```java
package com.javamasters.functional;

/**
 * Lesson 102: Method References.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/method-reference
 */
public class MethodReference {
    public static void main(String[] args) {
        java.util.List<String> names = java.util.List.of("Ada", "Grace", "Alan");
        names.stream().map(String::toUpperCase).forEach(System.out::println);
    }
}
```

**Representative output**

```text
ADA
GRACE
ALAN
```

**Common mistake / instructor note**

A method reference must match the target functional-interface signature. Do not force one where a lambda communicates intent better.

**Practice task**

Replace simple lambdas with method references and compare readability.

**Mastery check**

Without looking at the source, explain the key rule behind **Method References**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 103: Stream Pipeline: Source, Intermediate, Terminal

**What you learn**

A stream pipeline has a source, zero or more intermediate operations, and a terminal operation. Intermediate operations are lazy: work starts at the terminal operation. Streams describe transformations, not storage, and should generally be consumed once.

**Source file:** [`src/main/java/com/javamasters/functional/StreamPipeline.java`](src/main/java/com/javamasters/functional/StreamPipeline.java)  
**Class:** `StreamPipeline` · **Package:** `com.javamasters.functional`

**Complete example**

```java
package com.javamasters.functional;

/**
 * Lesson 103: Stream Pipeline: Source, Intermediate, Terminal.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/stream-pipeline
 */
public class StreamPipeline {
    public static void main(String[] args) {
        var numbers = java.util.List.of(1, 2, 3, 4, 5, 6);
        int total = numbers.stream().filter(n -> n % 2 == 0).map(n -> n * n).mapToInt(Integer::intValue).sum();
        System.out.println(total);
    }
}
```

**Representative output**

```text
56
```

**Common mistake / instructor note**

A stream is single-use. Avoid side effects in intermediate operations and do not try to reuse a consumed stream.

**Practice task**

Filter paid orders, map to totals, and calculate revenue.

**Mastery check**

Without looking at the source, explain the key rule behind **Stream Pipeline: Source, Intermediate, Terminal**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 104: Collectors and Reduction

**What you learn**

Collectors combine stream elements into lists, sets, maps, joined strings, or summaries. `collect` is a mutable reduction; `reduce` combines values using an associative operation. Choose the operation from the result shape and obey its mathematical contract.

**Source file:** [`src/main/java/com/javamasters/functional/CollectorsReduction.java`](src/main/java/com/javamasters/functional/CollectorsReduction.java)  
**Class:** `CollectorsReduction` · **Package:** `com.javamasters.functional`

**Complete example**

```java
package com.javamasters.functional;

/**
 * Lesson 104: Collectors and Reduction.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/collectors-reduction
 */
public class CollectorsReduction {
    public static void main(String[] args) {
        var names = java.util.List.of("Ada", "Grace", "Alan");
        String joined = names.stream().collect(java.util.stream.Collectors.joining(", "));
        var lengths = names.stream().map(String::length).collect(java.util.stream.Collectors.toList());
        System.out.println(joined);
        System.out.println(lengths);
    }
}
```

**Representative output**

```text
Ada, Grace, Alan
[3, 5, 4]
```

**Common mistake / instructor note**

A parallel reduction must be associative and use a valid identity. Do not mutate a shared collection from reduce.

**Practice task**

Collect product names into a set and compute count, min, max, and average price.

**Mastery check**

Without looking at the source, explain the key rule behind **Collectors and Reduction**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 105: Grouping and Partitioning

**What you learn**

`groupingBy` groups values with a classifier. `partitioningBy` splits them into true and false groups. Downstream collectors can calculate counts, sums, or nested maps. These operations replace manual map-update loops while making the rule explicit.

**Source file:** [`src/main/java/com/javamasters/functional/GroupingPartitioning.java`](src/main/java/com/javamasters/functional/GroupingPartitioning.java)  
**Class:** `GroupingPartitioning` · **Package:** `com.javamasters.functional`

**Complete example**

```java
package com.javamasters.functional;

/**
 * Lesson 105: Grouping and Partitioning.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/grouping-partitioning
 */
public class GroupingPartitioning {
    public static void main(String[] args) {
        var names = java.util.List.of("Ada", "Alan", "Grace", "Guido");
        var byLength = names.stream().collect(java.util.stream.Collectors.groupingBy(String::length));
        var shortNames = names.stream().collect(java.util.stream.Collectors.partitioningBy(n -> n.length() <= 4));
        System.out.println(byLength);
        System.out.println(shortNames);
    }
}
```

**Representative output**

```text
Map output grouped by string length; false=[Grace, Guido], true=[Ada, Alan]
```

**Common mistake / instructor note**

Map display order is not guaranteed unless the collector specifies an ordered map. Do not test unspecified iteration order.

**Practice task**

Group employees by department and calculate average salary per group.

**Mastery check**

Without looking at the source, explain the key rule behind **Grouping and Partitioning**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 106: Optional and Explicit Absence

**What you learn**

Optional<T> makes potential absence explicit in a return type. It provides `map`, `flatMap`, `filter`, and fallback operations. It is most useful as a return type, not a universal replacement for null or as a field in every model.

**Source file:** [`src/main/java/com/javamasters/functional/Optional.java`](src/main/java/com/javamasters/functional/Optional.java)  
**Class:** `Optional` · **Package:** `com.javamasters.functional`

**Complete example**

```java
package com.javamasters.functional;

/**
 * Lesson 106: Optional and Explicit Absence.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/optional
 */
public class Optional {
    public static void main(String[] args) {
        java.util.Optional<String> nickname = findNickname("ada");
        String display = nickname.map(String::toUpperCase).orElse("NO NICKNAME");
        System.out.println(display);
    }

static java.util.Optional<String> findNickname(String user) {
    return user.equalsIgnoreCase("ada") ? java.util.Optional.of("Ada") : java.util.Optional.empty();
}
}
```

**Representative output**

```text
ADA
```

**Common mistake / instructor note**

`orElse` evaluates its fallback eagerly; `orElseGet` evaluates only when empty. Avoid unchecked `get()`.

**Practice task**

Refactor a lookup method returning null into an Optional-returning method.

**Mastery check**

Without looking at the source, explain the key rule behind **Optional and Explicit Absence**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 107: Primitive Streams

**What you learn**

IntStream, LongStream, and DoubleStream specialize streams for primitives and avoid much boxing overhead. They provide numeric operations such as sum, average, min, and max. Use them when numeric operations are central to the pipeline.

**Source file:** [`src/main/java/com/javamasters/functional/PrimitiveStreams.java`](src/main/java/com/javamasters/functional/PrimitiveStreams.java)  
**Class:** `PrimitiveStreams` · **Package:** `com.javamasters.functional`

**Complete example**

```java
package com.javamasters.functional;

/**
 * Lesson 107: Primitive Streams.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/primitive-streams
 */
public class PrimitiveStreams {
    public static void main(String[] args) {
        var average = java.util.stream.IntStream.rangeClosed(1, 5).average();
        int squares = java.util.stream.IntStream.rangeClosed(1, 4).map(n -> n * n).sum();
        System.out.println(average.orElseThrow());
        System.out.println(squares);
    }
}
```

**Representative output**

```text
3.0
30
```

**Common mistake / instructor note**

An empty primitive stream has no average, so the result is optional. Primitive streams cannot represent null.

**Practice task**

Calculate average, minimum, and maximum of a numeric sequence using IntStream.

**Mastery check**

Without looking at the source, explain the key rule behind **Primitive Streams**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 108: Parallel Streams

**What you learn**

Parallel streams split work across the common ForkJoinPool. They may improve throughput for large, CPU-bound, independent operations, but can be slower for small or I/O-bound workloads. Correct parallel pipelines avoid unsafe shared mutation and unintended order dependencies.

**Source file:** [`src/main/java/com/javamasters/functional/ParallelStreams.java`](src/main/java/com/javamasters/functional/ParallelStreams.java)  
**Class:** `ParallelStreams` · **Package:** `com.javamasters.functional`

**Complete example**

```java
package com.javamasters.functional;

/**
 * Lesson 108: Parallel Streams.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/parallel-streams
 */
public class ParallelStreams {
    public static void main(String[] args) {
        long sum = java.util.stream.LongStream.rangeClosed(1, 1_000_000).parallel().sum();
        System.out.println(sum);
    }
}
```

**Representative output**

```text
500000500000
```

**Common mistake / instructor note**

Parallel streams are not a free speed switch. Measure realistic workloads and consider common-pool contention; avoid blocking I/O in parallel pipelines.

**Practice task**

Benchmark the same deterministic CPU-bound task sequentially and in parallel, recording environment and size.

**Mastery check**

Without looking at the source, explain the key rule behind **Parallel Streams**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

## File I/O, Configuration, and HTTP

Work with paths, text, bytes, encodings, directory traversal, configuration, and the standard HTTP client.

**Track size:** 8 lessons · **Lessons:** 109–116

### Lesson 109: Path and Files API

**What you learn**

Modern Java file-system work is built around `Path` and `Files` rather than the older `File` API. A Path describes a location; Files performs operations such as checking existence, creating directories, copying, moving, and deleting. Paths are platform-aware and should be composed with `resolve`, not string concatenation.

**Source file:** [`src/main/java/com/javamasters/io/PathFiles.java`](src/main/java/com/javamasters/io/PathFiles.java)  
**Class:** `PathFiles` · **Package:** `com.javamasters.io`

**Complete example**

```java
package com.javamasters.io;

/**
 * Lesson 109: Path and Files API.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh io/path-files
 */
public class PathFiles {
    public static void main(String[] args) {
        java.nio.file.Path root = java.nio.file.Path.of("build", "reports").toAbsolutePath().normalize();
        java.nio.file.Path report = root.resolve("summary.txt");
        System.out.println(root.getFileName());
        System.out.println(report.getFileName());
        System.out.println(report.startsWith(root));
    }
}
```

**Representative output**

```text
reports
summary.txt
true
```

**Common mistake / instructor note**

A Path is not proof that a file exists. Normalize and validate user-supplied paths; do not concatenate untrusted path fragments into a target location.

**Practice task**

Build a safe export directory under a configured root and reject paths that escape that root.

**Mastery check**

Without looking at the source, explain the key rule behind **Path and Files API**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 110: Reading and Writing Text Files

**What you learn**

`Files.writeString` and `Files.readString` are concise methods for small text files. Explicitly choose charsets such as UTF-8 so behavior does not depend on the machine default. For large files, use streaming readers and writers to avoid loading all content into memory.

**Source file:** [`src/main/java/com/javamasters/io/TextFileWriteRead.java`](src/main/java/com/javamasters/io/TextFileWriteRead.java)  
**Class:** `TextFileWriteRead` · **Package:** `com.javamasters.io`

**Complete example**

```java
package com.javamasters.io;

/**
 * Lesson 110: Reading and Writing Text Files.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh io/text-file-write-read
 */
public class TextFileWriteRead {
    public static void main(String[] args) throws Exception {
        java.nio.file.Path file = java.nio.file.Files.createTempFile("java-lab-", ".txt");
        try {
            java.nio.file.Files.writeString(file, "Merhaba, Java!\n", java.nio.charset.StandardCharsets.UTF_8);
            String content = java.nio.file.Files.readString(file, java.nio.charset.StandardCharsets.UTF_8);
            System.out.print(content);
        } finally {
            java.nio.file.Files.deleteIfExists(file);
        }
    }
}
```

**Representative output**

```text
Merhaba, Java!
```

**Common mistake / instructor note**

Do not rely on the platform default charset. Temporary files should be deleted in a finally block or managed with a suitable cleanup strategy.

**Practice task**

Write a UTF-8 configuration file and read it back while preserving Turkish characters.

**Mastery check**

Without looking at the source, explain the key rule behind **Reading and Writing Text Files**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 111: Buffered I/O and Large Files

**What you learn**

Buffered streams reduce expensive underlying I/O calls by reading or writing blocks of data. `BufferedReader` is useful for line-oriented text; buffered byte streams are suitable for binary data. Buffering improves efficiency but does not mean the whole file is held in memory.

**Source file:** [`src/main/java/com/javamasters/io/BufferedIo.java`](src/main/java/com/javamasters/io/BufferedIo.java)  
**Class:** `BufferedIo` · **Package:** `com.javamasters.io`

**Complete example**

```java
package com.javamasters.io;

/**
 * Lesson 111: Buffered I/O and Large Files.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh io/buffered-io
 */
public class BufferedIo {
    public static void main(String[] args) throws Exception {
        java.nio.file.Path file = java.nio.file.Files.createTempFile("lines-", ".txt");
        try {
            java.nio.file.Files.write(file, java.util.List.of("alpha", "beta", "gamma"));
            try (var reader = java.nio.file.Files.newBufferedReader(file, java.nio.charset.StandardCharsets.UTF_8)) {
                String line;
                while ((line = reader.readLine()) != null) System.out.println(line.toUpperCase());
            }
        } finally {
            java.nio.file.Files.deleteIfExists(file);
        }
    }
}
```

**Representative output**

```text
ALPHA
BETA
GAMMA
```

**Common mistake / instructor note**

Do not use readAllLines for arbitrarily large files. Close readers and writers with try-with-resources.

**Practice task**

Process a multi-gigabyte log file one line at a time and count ERROR records.

**Mastery check**

Without looking at the source, explain the key rule behind **Buffered I/O and Large Files**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 112: Byte Streams and Binary Data

**What you learn**

InputStream and OutputStream model byte-oriented I/O. They are appropriate for images, archives, and other binary formats. Always copy binary data as bytes, not by converting it to text. `transferTo` can transfer bytes between streams in modern Java.

**Source file:** [`src/main/java/com/javamasters/io/ByteStreams.java`](src/main/java/com/javamasters/io/ByteStreams.java)  
**Class:** `ByteStreams` · **Package:** `com.javamasters.io`

**Complete example**

```java
package com.javamasters.io;

/**
 * Lesson 112: Byte Streams and Binary Data.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh io/byte-streams
 */
public class ByteStreams {
    public static void main(String[] args) throws Exception {
        byte[] data = {0, 1, 2, 127, (byte) 255};
        var source = new java.io.ByteArrayInputStream(data);
        var target = new java.io.ByteArrayOutputStream();
        source.transferTo(target);
        System.out.println(java.util.Arrays.equals(data, target.toByteArray()));
        System.out.println(target.size());
    }
}
```

**Representative output**

```text
true
5
```

**Common mistake / instructor note**

A byte is signed in Java, but byte streams preserve the underlying 8-bit values. Do not use Reader/Writer for arbitrary binary files.

**Practice task**

Copy a binary file with a buffered byte stream and verify the source and destination sizes.

**Mastery check**

Without looking at the source, explain the key rule behind **Byte Streams and Binary Data**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 113: Character Streams and Encodings

**What you learn**

Reader and Writer operate on characters rather than raw bytes. A charset decoder maps bytes into characters and an encoder maps characters into bytes. Explicit UTF-8 is a sensible default for interoperable text. Character counts and byte counts are different concepts.

**Source file:** [`src/main/java/com/javamasters/io/CharacterStreams.java`](src/main/java/com/javamasters/io/CharacterStreams.java)  
**Class:** `CharacterStreams` · **Package:** `com.javamasters.io`

**Complete example**

```java
package com.javamasters.io;

/**
 * Lesson 113: Character Streams and Encodings.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh io/character-streams
 */
public class CharacterStreams {
    public static void main(String[] args) {
        String text = "İstanbul — Java ☕";
        byte[] encoded = text.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        String decoded = new String(encoded, java.nio.charset.StandardCharsets.UTF_8);
        System.out.println(decoded.equals(text));
        System.out.println("characters=" + text.length() + ", bytes=" + encoded.length);
    }
}
```

**Representative output**

```text
true
characters=16, bytes=21
```

**Common mistake / instructor note**

Never decode UTF-8 bytes using the platform default charset or assume one Java char equals one Unicode code point.

**Practice task**

Compare UTF-8 byte length and code-point count for emoji-containing text.

**Mastery check**

Without looking at the source, explain the key rule behind **Character Streams and Encodings**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 114: Directory Traversal and File Search

**What you learn**

`Files.list`, `Files.walk`, and `Files.find` expose directory contents as streams. The streams hold system resources and must be closed. Recursive traversal should account for symbolic links, access errors, and potentially huge directory trees.

**Source file:** [`src/main/java/com/javamasters/io/DirectoryWalking.java`](src/main/java/com/javamasters/io/DirectoryWalking.java)  
**Class:** `DirectoryWalking` · **Package:** `com.javamasters.io`

**Complete example**

```java
package com.javamasters.io;

/**
 * Lesson 114: Directory Traversal and File Search.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh io/directory-walking
 */
public class DirectoryWalking {
    public static void main(String[] args) throws Exception {
        java.nio.file.Path dir = java.nio.file.Files.createTempDirectory("walk-demo-");
        try {
            java.nio.file.Files.createDirectories(dir.resolve("src/main"));
            java.nio.file.Files.writeString(dir.resolve("README.md"), "guide");
            java.nio.file.Files.writeString(dir.resolve("src/main/App.java"), "class App {} ");
            try (var paths = java.nio.file.Files.walk(dir)) {
                paths.filter(java.nio.file.Files::isRegularFile)
                     .map(dir::relativize).map(Object::toString).sorted()
                     .forEach(System.out::println);
            }
        } finally {
            try (var paths = java.nio.file.Files.walk(dir)) {
                paths.sorted(java.util.Comparator.reverseOrder()).forEach(path -> {
                    try { java.nio.file.Files.deleteIfExists(path); } catch (java.io.IOException e) { throw new java.io.UncheckedIOException(e); }
                });
            }
        }
    }
}
```

**Representative output**

```text
README.md
src/main/App.java
```

**Common mistake / instructor note**

Files.walk returns a resource-backed stream: close it. Traversal order is not guaranteed, so sort when deterministic output matters.

**Practice task**

Find all `.java` files under a root directory while skipping generated build folders.

**Mastery check**

Without looking at the source, explain the key rule behind **Directory Traversal and File Search**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 115: Properties-Based Configuration

**What you learn**

The Properties API stores simple key/value configuration and supports loading and writing text properties. Properties are strings; parse and validate them at the application boundary. For larger systems, layered configuration often combines defaults, environment variables, and external configuration files.

**Source file:** [`src/main/java/com/javamasters/io/PropertiesConfig.java`](src/main/java/com/javamasters/io/PropertiesConfig.java)  
**Class:** `PropertiesConfig` · **Package:** `com.javamasters.io`

**Complete example**

```java
package com.javamasters.io;

/**
 * Lesson 115: Properties-Based Configuration.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh io/properties-config
 */
public class PropertiesConfig {
    public static void main(String[] args) {
        java.util.Properties properties = new java.util.Properties();
        properties.setProperty("app.name", "Java Mastery Lab");
        properties.setProperty("server.port", "8080");
        String name = properties.getProperty("app.name");
        int port = Integer.parseInt(properties.getProperty("server.port", "8080"));
        System.out.println(name + " on " + port);
    }
}
```

**Representative output**

```text
Java Mastery Lab on 8080
```

**Common mistake / instructor note**

A missing property and a malformed numeric property are different failure cases. Validate values and avoid storing secrets in committed files.

**Practice task**

Load a port and feature flag from a properties file, providing safe defaults.

**Mastery check**

Without looking at the source, explain the key rule behind **Properties-Based Configuration**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 116: HTTP Client: GET, Status, and JSON Boundary

**What you learn**

Java 11 introduced the standard `HttpClient`. It supports synchronous and asynchronous requests, timeouts, redirects, and HTTP/2. The JDK does not include a general JSON object mapper; a real application normally adds a library such as Jackson. This demonstration makes a request to a local in-process HTTP server so it does not need internet access.

**Source file:** [`src/main/java/com/javamasters/io/HttpClient.java`](src/main/java/com/javamasters/io/HttpClient.java)  
**Class:** `HttpClient` · **Package:** `com.javamasters.io`

**Complete example**

```java
package com.javamasters.io;

/**
 * Lesson 116: HTTP Client: GET, Status, and JSON Boundary.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh io/http-client
 */
public class HttpClient {
    public static void main(String[] args) throws Exception {
        var server = com.sun.net.httpserver.HttpServer.create(new java.net.InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/health", exchange -> {
            byte[] body = "{\"status\":\"UP\"}".getBytes(java.nio.charset.StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, body.length);
            try (var out = exchange.getResponseBody()) { out.write(body); }
        });
        server.start();
        try {
            var client = java.net.http.HttpClient.newBuilder().connectTimeout(java.time.Duration.ofSeconds(2)).build();
            var request = java.net.http.HttpRequest.newBuilder(java.net.URI.create("http://127.0.0.1:" + server.getAddress().getPort() + "/health")).GET().build();
            var response = client.send(request, java.net.http.HttpResponse.BodyHandlers.ofString());
            System.out.println(response.statusCode());
            System.out.println(response.body());
        } finally { server.stop(0); }
    }
}
```

**Representative output**

```text
200
{"status":"UP"}
```

**Common mistake / instructor note**

Set connect and request timeouts. Check status codes and content types, and do not assume a successful transport means a successful business operation.

**Practice task**

Extend the local server with `/items/{id}` and handle 404 responses explicitly.

**Mastery check**

Without looking at the source, explain the key rule behind **HTTP Client: GET, Status, and JSON Boundary**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

## Concurrency and Multithreading

Reason about visibility, atomicity, task execution, cancellation, concurrent data structures, blocking queues, and Java 21 virtual threads.

**Track size:** 14 lessons · **Lessons:** 117–130

```mermaid
flowchart TD
    A[Work arrives] --> B{CPU-bound or I/O-bound?}
    B -- CPU-bound --> C[Bounded worker pool]
    B -- Blocking I/O --> D[Consider virtual threads]
    C --> E[Bound queue and define rejection policy]
    D --> F[Limit scarce downstream resources]
    E --> G[Measure throughput and latency]
    F --> G
```

### Lesson 117: Threads and Thread Lifecycle

**What you learn**

A thread is an independent path of execution. Java threads can be created directly, but application code should usually submit tasks to an executor. Thread states include NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING, and TERMINATED. Scheduling is nondeterministic, so examples should synchronize before asserting output.

**Source file:** [`src/main/java/com/javamasters/concurrency/ThreadBasics.java`](src/main/java/com/javamasters/concurrency/ThreadBasics.java)  
**Class:** `ThreadBasics` · **Package:** `com.javamasters.concurrency`

**Complete example**

```java
package com.javamasters.concurrency;

/**
 * Lesson 117: Threads and Thread Lifecycle.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/thread-basics
 */
public class ThreadBasics {
    public static void main(String[] args) throws Exception {
        Thread worker = new Thread(() -> System.out.println("Task on " + Thread.currentThread().getName()), "lesson-worker");
        worker.start();
        worker.join();
        System.out.println(worker.getState());
    }
}
```

**Representative output**

```text
Task on lesson-worker
TERMINATED
```

**Common mistake / instructor note**

Calling `run()` directly does not start a new thread. Calling `start()` more than once on the same Thread throws IllegalThreadStateException.

**Practice task**

Create two named threads and coordinate their completion with join().

**Mastery check**

Without looking at the source, explain the key rule behind **Threads and Thread Lifecycle**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 118: Runnable and Callable

**What you learn**

Runnable represents a task with no return value and no checked exception in its functional method. Callable<T> returns a value and may throw checked exceptions. Executors accept both and return Futures for submitted tasks. Separate task definition from the mechanism that runs it.

**Source file:** [`src/main/java/com/javamasters/concurrency/RunnableCallable.java`](src/main/java/com/javamasters/concurrency/RunnableCallable.java)  
**Class:** `RunnableCallable` · **Package:** `com.javamasters.concurrency`

**Complete example**

```java
package com.javamasters.concurrency;

/**
 * Lesson 118: Runnable and Callable.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/runnable-callable
 */
public class RunnableCallable {
    public static void main(String[] args) throws Exception {
        java.util.concurrent.Callable<Integer> calculate = () -> 6 * 7;
        try (var executor = java.util.concurrent.Executors.newSingleThreadExecutor()) {
            var future = executor.submit(calculate);
            System.out.println(future.get());
        }
    }
}
```

**Representative output**

```text
42
```

**Common mistake / instructor note**

Do not block on Future.get() from latency-sensitive threads without considering the wait. Executors must be shut down; try-with-resources is supported for ExecutorService in Java 21.

**Practice task**

Extend the Runnable and Callable example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Runnable and Callable**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 119: ExecutorService and Thread Pools

**What you learn**

ExecutorService manages task scheduling and worker lifecycle. A bounded pool limits concurrency, while an unbounded queue can still create memory pressure. Choose pool size and queue policy from workload characteristics, and always define shutdown behavior.

**Source file:** [`src/main/java/com/javamasters/concurrency/ExecutorService.java`](src/main/java/com/javamasters/concurrency/ExecutorService.java)  
**Class:** `ExecutorService` · **Package:** `com.javamasters.concurrency`

**Complete example**

```java
package com.javamasters.concurrency;

/**
 * Lesson 119: ExecutorService and Thread Pools.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/executor-service
 */
public class ExecutorService {
    public static void main(String[] args) throws Exception {
        try (var pool = java.util.concurrent.Executors.newFixedThreadPool(2)) {
            var tasks = java.util.List.of(
                pool.submit(() -> "catalog"),
                pool.submit(() -> "pricing"),
                pool.submit(() -> "inventory"));
            for (var task : tasks) System.out.println(task.get());
        }
    }
}
```

**Representative output**

```text
catalog
pricing
inventory
```

**Common mistake / instructor note**

A thread pool is not automatically bounded in every dimension. Consider queue capacity, rejection policy, task duration, and graceful shutdown.

**Practice task**

Extend the ExecutorService and Thread Pools example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **ExecutorService and Thread Pools**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 120: Future, Cancellation, and Timeouts

**What you learn**

Future represents a result that may not be ready yet. `get` blocks until completion; timed get bounds the wait. Tasks may be cancelled, but interruption is cooperative: code should respond to interruption instead of silently swallowing it.

**Source file:** [`src/main/java/com/javamasters/concurrency/FutureCompletion.java`](src/main/java/com/javamasters/concurrency/FutureCompletion.java)  
**Class:** `FutureCompletion` · **Package:** `com.javamasters.concurrency`

**Complete example**

```java
package com.javamasters.concurrency;

/**
 * Lesson 120: Future, Cancellation, and Timeouts.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/future-completion
 */
public class FutureCompletion {
    public static void main(String[] args) throws Exception {
        try (var pool = java.util.concurrent.Executors.newSingleThreadExecutor()) {
            var future = pool.submit(() -> 21 * 2);
            System.out.println(future.get(2, java.util.concurrent.TimeUnit.SECONDS));
            System.out.println(future.isDone());
        }
    }
}
```

**Representative output**

```text
42
true
```

**Common mistake / instructor note**

A timeout on get does not necessarily stop the underlying task. Use cancel(true) when cancellation is appropriate and make tasks interruption-aware.

**Practice task**

Extend the Future, Cancellation, and Timeouts example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Future, Cancellation, and Timeouts**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 121: CompletableFuture Pipelines

**What you learn**

CompletableFuture composes asynchronous stages without manually coordinating every Future. `thenApply` transforms a value, `thenCompose` chains another asynchronous operation, and `thenCombine` joins independent results. Async methods may use the common pool unless an executor is supplied.

**Source file:** [`src/main/java/com/javamasters/concurrency/CompletableFuture.java`](src/main/java/com/javamasters/concurrency/CompletableFuture.java)  
**Class:** `CompletableFuture` · **Package:** `com.javamasters.concurrency`

**Complete example**

```java
package com.javamasters.concurrency;

/**
 * Lesson 121: CompletableFuture Pipelines.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/completable-future
 */
public class CompletableFuture {
    public static void main(String[] args) {
        var user = java.util.concurrent.CompletableFuture.supplyAsync(() -> "Ada");
        var greeting = user.thenApply(name -> "Hello, " + name).thenApply(String::toUpperCase);
        System.out.println(greeting.join());
    }
}
```

**Representative output**

```text
HELLO, ADA
```

**Common mistake / instructor note**

Do not confuse thenApply with thenCompose. Handle exceptional completion deliberately; unobserved failures can otherwise be hard to diagnose.

**Practice task**

Extend the CompletableFuture Pipelines example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **CompletableFuture Pipelines**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 122: synchronized and Intrinsic Locks

**What you learn**

The synchronized keyword provides mutual exclusion and establishes a happens-before relationship between unlock and subsequent lock operations on the same monitor. It protects compound state transitions, not merely individual field reads or writes. Keep critical sections small and avoid calling unknown external code while holding a lock.

**Source file:** [`src/main/java/com/javamasters/concurrency/Synchronization.java`](src/main/java/com/javamasters/concurrency/Synchronization.java)  
**Class:** `Synchronization` · **Package:** `com.javamasters.concurrency`

**Complete example**

```java
package com.javamasters.concurrency;

/**
 * Lesson 122: synchronized and Intrinsic Locks.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/synchronization
 */
public class Synchronization {
    public static void main(String[] args) throws Exception {
        class Counter {
            private int value;
            synchronized void increment() { value++; }
            synchronized int value() { return value; }
        }
        var counter = new Counter();
        try (var pool = java.util.concurrent.Executors.newFixedThreadPool(4)) {
            for (int i = 0; i < 1_000; i++) pool.submit(counter::increment);
            pool.shutdown();
            if (!pool.awaitTermination(5, java.util.concurrent.TimeUnit.SECONDS)) throw new IllegalStateException("Timed out");
        }
        System.out.println(counter.value());
    }
}
```

**Representative output**

```text
1000
```

**Common mistake / instructor note**

`volatile` does not make `value++` atomic. Synchronization is required for read-modify-write operations.

**Practice task**

Extend the synchronized and Intrinsic Locks example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **synchronized and Intrinsic Locks**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 123: ReentrantLock and Conditions

**What you learn**

ReentrantLock provides explicit locking with capabilities such as timed acquisition, interruptible acquisition, fairness configuration, and multiple Condition queues. Every successful lock must be paired with unlock in a finally block. Prefer intrinsic synchronization when its simpler semantics are sufficient.

**Source file:** [`src/main/java/com/javamasters/concurrency/ReentrantLock.java`](src/main/java/com/javamasters/concurrency/ReentrantLock.java)  
**Class:** `ReentrantLock` · **Package:** `com.javamasters.concurrency`

**Complete example**

```java
package com.javamasters.concurrency;

/**
 * Lesson 123: ReentrantLock and Conditions.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/reentrant-lock
 */
public class ReentrantLock {
    public static void main(String[] args) {
        var lock = new java.util.concurrent.locks.ReentrantLock();
        int[] value = {0};
        lock.lock();
        try { value[0]++; }
        finally { lock.unlock(); }
        System.out.println(value[0]);
    }
}
```

**Representative output**

```text
1
```

**Common mistake / instructor note**

Forgetting unlock can permanently block other threads. Do not mix unrelated lock protocols over the same state.

**Practice task**

Extend the ReentrantLock and Conditions example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **ReentrantLock and Conditions**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 124: volatile and Visibility

**What you learn**

A volatile write happens-before a subsequent read of the same variable. It provides visibility and ordering guarantees, but it does not make multi-step operations atomic. Use it for simple state flags; use locks or atomic classes for compound updates.

**Source file:** [`src/main/java/com/javamasters/concurrency/VolatileVisibility.java`](src/main/java/com/javamasters/concurrency/VolatileVisibility.java)  
**Class:** `VolatileVisibility` · **Package:** `com.javamasters.concurrency`

**Complete example**

```java
package com.javamasters.concurrency;

/**
 * Lesson 124: volatile and Visibility.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/volatile-visibility
 */
public class VolatileVisibility {
    public static void main(String[] args) {
        class Switch {
            private volatile boolean running = true;
            void stop() { running = false; }
            boolean isRunning() { return running; }
        }
        var switcher = new Switch();
        switcher.stop();
        System.out.println(switcher.isRunning());
    }
}
```

**Representative output**

```text
false
```

**Common mistake / instructor note**

Volatile is not a replacement for synchronization around compound invariants or increments.

**Practice task**

Extend the volatile and Visibility example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **volatile and Visibility**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 125: Atomic Variables and Compare-and-Set

**What you learn**

AtomicInteger and related classes offer lock-free atomic operations for single variables. Their compare-and-set operation succeeds only if the current value matches the expected value. Atomics are useful for counters and state transitions, but multi-field invariants still require a stronger coordination strategy.

**Source file:** [`src/main/java/com/javamasters/concurrency/AtomicVariables.java`](src/main/java/com/javamasters/concurrency/AtomicVariables.java)  
**Class:** `AtomicVariables` · **Package:** `com.javamasters.concurrency`

**Complete example**

```java
package com.javamasters.concurrency;

/**
 * Lesson 125: Atomic Variables and Compare-and-Set.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/atomic-variables
 */
public class AtomicVariables {
    public static void main(String[] args) {
        var counter = new java.util.concurrent.atomic.AtomicInteger(10);
        int before = counter.getAndAdd(5);
        boolean changed = counter.compareAndSet(15, 20);
        System.out.println(before);
        System.out.println(changed + ":" + counter.get());
    }
}
```

**Representative output**

```text
10
true:20
```

**Common mistake / instructor note**

Atomic operations on one variable do not make updates across several variables atomic. Understand ABA and contention trade-offs for advanced lock-free algorithms.

**Practice task**

Extend the Atomic Variables and Compare-and-Set example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Atomic Variables and Compare-and-Set**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 126: Concurrent Collections

**What you learn**

ConcurrentHashMap, CopyOnWriteArrayList, and concurrent queues are designed for multi-threaded access. Their guarantees differ: CopyOnWriteArrayList is useful for read-heavy, rarely-mutated lists, while ConcurrentHashMap supports scalable concurrent map operations. Choose a collection based on access patterns and consistency requirements.

**Source file:** [`src/main/java/com/javamasters/concurrency/ConcurrentCollections.java`](src/main/java/com/javamasters/concurrency/ConcurrentCollections.java)  
**Class:** `ConcurrentCollections` · **Package:** `com.javamasters.concurrency`

**Complete example**

```java
package com.javamasters.concurrency;

/**
 * Lesson 126: Concurrent Collections.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/concurrent-collections
 */
public class ConcurrentCollections {
    public static void main(String[] args) {
        var counts = new java.util.concurrent.ConcurrentHashMap<String, java.util.concurrent.atomic.LongAdder>();
        counts.computeIfAbsent("java", key -> new java.util.concurrent.atomic.LongAdder()).increment();
        counts.computeIfAbsent("java", key -> new java.util.concurrent.atomic.LongAdder()).increment();
        System.out.println(counts.get("java").sum());
    }
}
```

**Representative output**

```text
2
```

**Common mistake / instructor note**

A concurrent collection does not make arbitrary multi-step business logic atomic. Use atomic map methods or a larger transaction boundary.

**Practice task**

Extend the Concurrent Collections example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Concurrent Collections**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 127: BlockingQueue and Producer–Consumer

**What you learn**

BlockingQueue safely transfers elements between producer and consumer threads. Bounded queues provide backpressure by preventing producers from growing memory usage without limit. The queue coordinates waiting and notification without manually writing wait/notify loops.

**Source file:** [`src/main/java/com/javamasters/concurrency/BlockingQueue.java`](src/main/java/com/javamasters/concurrency/BlockingQueue.java)  
**Class:** `BlockingQueue` · **Package:** `com.javamasters.concurrency`

**Complete example**

```java
package com.javamasters.concurrency;

/**
 * Lesson 127: BlockingQueue and Producer–Consumer.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/blocking-queue
 */
public class BlockingQueue {
    public static void main(String[] args) throws Exception {
        var queue = new java.util.concurrent.ArrayBlockingQueue<String>(2);
        queue.put("job-1");
        queue.put("job-2");
        System.out.println(queue.take());
        System.out.println(queue.take());
    }
}
```

**Representative output**

```text
job-1
job-2
```

**Common mistake / instructor note**

Define shutdown signaling and interruption behavior. A bounded queue is only useful when the producer reacts correctly to a full queue.

**Practice task**

Extend the BlockingQueue and Producer–Consumer example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **BlockingQueue and Producer–Consumer**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 128: ThreadLocal and Scoped State

**What you learn**

ThreadLocal gives each thread an independent value. It can isolate per-thread context, but in pooled threads values may outlive a request and leak across tasks unless removed. Prefer explicit parameter passing or structured context where possible.

**Source file:** [`src/main/java/com/javamasters/concurrency/ThreadLocalLesson.java`](src/main/java/com/javamasters/concurrency/ThreadLocalLesson.java)  
**Class:** `ThreadLocalLesson` · **Package:** `com.javamasters.concurrency`

**Complete example**

```java
package com.javamasters.concurrency;

/**
 * Lesson 128: ThreadLocal and Scoped State.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/thread-local
 */
public class ThreadLocalLesson {
    public static void main(String[] args) {
        ThreadLocal<String> traceId = new ThreadLocal<>();
        try {
            traceId.set("trace-abc");
            System.out.println(traceId.get());
        } finally {
            traceId.remove();
        }
    }
}
```

**Representative output**

```text
trace-abc
```

**Common mistake / instructor note**

Always remove ThreadLocal values in pooled-thread environments when their lifetime ends. ThreadLocal is not a substitute for request-scoped dependency injection.

**Practice task**

Extend the ThreadLocal and Scoped State example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **ThreadLocal and Scoped State**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 129: Virtual Threads (Java 21)

**What you learn**

Virtual threads are lightweight threads designed to support thread-per-task programming at high scale, especially for blocking I/O workloads. They are scheduled by the runtime over a smaller set of carrier threads. Virtual threads simplify concurrency but do not make CPU-bound code faster or remove the need for resource limits.

**Source file:** [`src/main/java/com/javamasters/concurrency/VirtualThreads.java`](src/main/java/com/javamasters/concurrency/VirtualThreads.java)  
**Class:** `VirtualThreads` · **Package:** `com.javamasters.concurrency`

**Complete example**

```java
package com.javamasters.concurrency;

/**
 * Lesson 129: Virtual Threads (Java 21).
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/virtual-threads
 */
public class VirtualThreads {
    public static void main(String[] args) throws Exception {
        try (var executor = java.util.concurrent.Executors.newVirtualThreadPerTaskExecutor()) {
            var one = executor.submit(() -> "request-A");
            var two = executor.submit(() -> "request-B");
            System.out.println(one.get());
            System.out.println(two.get());
        }
    }
}
```

**Representative output**

```text
request-A
request-B
```

**Common mistake / instructor note**

Do not create unbounded database connections just because virtual threads are cheap. Apply limits at scarce resources such as connection pools and remote APIs.

**Practice task**

Extend the Virtual Threads (Java 21) example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Virtual Threads (Java 21)**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 130: Structured Concurrency: Design Concept

**What you learn**

Structured concurrency treats related concurrent tasks as one lexical unit with a clear lifetime, improving cancellation and error propagation. The exact structured concurrency API has been preview/incubator across Java releases, so this lesson explains the design principle without depending on a preview API. In production, verify the status and syntax for the JDK you target.

**Source file:** [`src/main/java/com/javamasters/concurrency/StructuredConcurrencyOverview.java`](src/main/java/com/javamasters/concurrency/StructuredConcurrencyOverview.java)  
**Class:** `StructuredConcurrencyOverview` · **Package:** `com.javamasters.concurrency`

**Complete example**

```java
package com.javamasters.concurrency;

/**
 * Lesson 130: Structured Concurrency: Design Concept.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/structured-concurrency-overview
 */
public class StructuredConcurrencyOverview {
    public static void main(String[] args) throws Exception {
        var tasks = java.util.List.of("profile", "orders", "recommendations");
        try (var executor = java.util.concurrent.Executors.newVirtualThreadPerTaskExecutor()) {
            var futures = tasks.stream().map(name -> executor.submit(() -> "loaded " + name)).toList();
            for (var future : futures) System.out.println(future.get());
        }
    }
}
```

**Representative output**

```text
loaded profile
loaded orders
loaded recommendations
```

**Common mistake / instructor note**

Do not enable preview features without pinning the JDK and documenting compiler/runtime flags. Structured lifetime is the important concept, not a specific preview class.

**Practice task**

Extend the Structured Concurrency: Design Concept example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Structured Concurrency: Design Concept**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

## Advanced Java, the JVM, and Platform APIs

Explore precise arithmetic, date/time, locales, annotations, reflection, class loading, memory, garbage collection, logging, processes, and modules.

**Track size:** 20 lessons · **Lessons:** 131–150

### Lesson 131: BigDecimal and Monetary Precision

**What you learn**

Binary floating-point types approximate many decimal fractions. BigDecimal represents decimal values with explicit scale and precision, making it suitable for monetary calculations when created from strings or exact integer units. Rounding mode and scale are business rules and must be explicit.

**Source file:** [`src/main/java/com/javamasters/advanced/BigdecimalMoney.java`](src/main/java/com/javamasters/advanced/BigdecimalMoney.java)  
**Class:** `BigdecimalMoney` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 131: BigDecimal and Monetary Precision.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/bigdecimal-money
 */
public class BigdecimalMoney {
    public static void main(String[] args) {
        java.math.BigDecimal unit = new java.math.BigDecimal("19.99");
        java.math.BigDecimal quantity = new java.math.BigDecimal("3");
        java.math.BigDecimal total = unit.multiply(quantity).setScale(2, java.math.RoundingMode.HALF_EVEN);
        System.out.println(total.toPlainString());
    }
}
```

**Representative output**

```text
59.97
```

**Common mistake / instructor note**

Do not use `new BigDecimal(0.1)`: it captures the binary approximation. Prefer string constructors or integer minor units and document the rounding rule.

**Practice task**

Calculate tax and a final total with a stated rounding mode.

**Mastery check**

Without looking at the source, explain the key rule behind **BigDecimal and Monetary Precision**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 132: Math, Random, and SecureRandom

**What you learn**

The Math API provides common numeric functions and constants. Random is suitable for reproducible simulations when seeded; ThreadLocalRandom is useful for concurrent non-security randomness. SecureRandom is designed for security-sensitive random values such as tokens.

**Source file:** [`src/main/java/com/javamasters/advanced/MathApi.java`](src/main/java/com/javamasters/advanced/MathApi.java)  
**Class:** `MathApi` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 132: Math, Random, and SecureRandom.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/math-api
 */
public class MathApi {
    public static void main(String[] args) {
        var random = new java.util.Random(42);
        System.out.println(Math.max(12, 7));
        System.out.println(Math.round(3.6));
        System.out.println(random.nextInt(100));
    }
}
```

**Representative output**

```text
12
4
30
```

**Common mistake / instructor note**

Never use java.util.Random for passwords, session identifiers, or cryptographic tokens. Floating-point math may have rounding error.

**Practice task**

Extend the Math, Random, and SecureRandom example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Math, Random, and SecureRandom**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 133: Date and Time API

**What you learn**

The java.time API separates date-only values, time-only values, local date-time values, and timeline instants. Immutable types such as LocalDate and Instant are thread-safe. Choose the type that matches the meaning of the data rather than storing every timestamp as a string.

**Source file:** [`src/main/java/com/javamasters/advanced/DateTimeApi.java`](src/main/java/com/javamasters/advanced/DateTimeApi.java)  
**Class:** `DateTimeApi` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 133: Date and Time API.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/date-time-api
 */
public class DateTimeApi {
    public static void main(String[] args) {
        var date = java.time.LocalDate.of(2026, 12, 21);
        var nextWeek = date.plusWeeks(1);
        var instant = java.time.Instant.parse("2026-12-21T12:00:00Z");
        System.out.println(nextWeek);
        System.out.println(instant);
    }
}
```

**Representative output**

```text
2026-12-28
2026-12-21T12:00:00Z
```

**Common mistake / instructor note**

LocalDateTime has no time-zone offset and cannot uniquely identify an instant during daylight-saving overlaps. Use Instant or OffsetDateTime for timeline moments.

**Practice task**

Extend the Date and Time API example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Date and Time API**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 134: Time Zones and Daylight-Saving Rules

**What you learn**

ZoneId represents a region-based time zone whose rules can change over time. ZonedDateTime converts between local wall-clock time and timeline instants. Store instants for event timestamps and preserve the intended zone when future local appointments matter.

**Source file:** [`src/main/java/com/javamasters/advanced/ZonesDaylightSaving.java`](src/main/java/com/javamasters/advanced/ZonesDaylightSaving.java)  
**Class:** `ZonesDaylightSaving` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 134: Time Zones and Daylight-Saving Rules.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/zones-daylight-saving
 */
public class ZonesDaylightSaving {
    public static void main(String[] args) {
        var meeting = java.time.ZonedDateTime.of(2026, 12, 21, 10, 0, 0, 0, java.time.ZoneId.of("Europe/Istanbul"));
        System.out.println(meeting);
        System.out.println(meeting.toInstant());
    }
}
```

**Representative output**

```text
2026-12-21T10:00+03:00[Europe/Istanbul]
2026-12-21T07:00:00Z
```

**Common mistake / instructor note**

Do not hard-code a fixed UTC offset for a region whose daylight-saving rules may change. A zone ID and an offset are not interchangeable.

**Practice task**

Extend the Time Zones and Daylight-Saving Rules example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Time Zones and Daylight-Saving Rules**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 135: Date Formatting and Parsing

**What you learn**

DateTimeFormatter provides immutable formatters for parsing and displaying temporal values. Prefer ISO-8601 formats for machine-readable interchange and localized formatters for user-facing display. Parsing should reject invalid input at the boundary.

**Source file:** [`src/main/java/com/javamasters/advanced/DateFormattingParsing.java`](src/main/java/com/javamasters/advanced/DateFormattingParsing.java)  
**Class:** `DateFormattingParsing` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 135: Date Formatting and Parsing.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/date-formatting-parsing
 */
public class DateFormattingParsing {
    public static void main(String[] args) {
        var formatter = java.time.format.DateTimeFormatter.ofPattern("dd.MM.uuuu");
        var date = java.time.LocalDate.parse("21.12.2026", formatter);
        System.out.println(date.format(java.time.format.DateTimeFormatter.ISO_LOCAL_DATE));
    }
}
```

**Representative output**

```text
2026-12-21
```

**Common mistake / instructor note**

Use `uuuu` for proleptic year in strict date patterns; `YYYY` is week-based year and can produce surprising results near year boundaries.

**Practice task**

Extend the Date Formatting and Parsing example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Date Formatting and Parsing**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 136: Locale-Aware Numbers and Currency

**What you learn**

Locale controls conventions such as decimal separators, grouping, and currency symbols. Formatting is a presentation concern: do not parse user-formatted currency strings as an internal monetary representation without carefully defined locale rules. Use NumberFormat for UI output.

**Source file:** [`src/main/java/com/javamasters/advanced/LocaleNumberFormat.java`](src/main/java/com/javamasters/advanced/LocaleNumberFormat.java)  
**Class:** `LocaleNumberFormat` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 136: Locale-Aware Numbers and Currency.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/locale-number-format
 */
public class LocaleNumberFormat {
    public static void main(String[] args) {
        var formatter = java.text.NumberFormat.getCurrencyInstance(java.util.Locale.US);
        System.out.println(formatter.format(1234.5));
    }
}
```

**Representative output**

```text
$1,234.50
```

**Common mistake / instructor note**

Do not hard-code currency symbol placement or decimal separators. A locale is not the same thing as a currency or a time zone.

**Practice task**

Extend the Locale-Aware Numbers and Currency example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Locale-Aware Numbers and Currency**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 137: Annotations and Metadata

**What you learn**

Annotations attach metadata to declarations and can be consumed by compilers, tools, frameworks, or reflection at runtime. Common annotations include Override, Deprecated, SuppressWarnings, and functional annotations. Annotation metadata does not automatically change program behavior; a consumer must interpret it.

**Source file:** [`src/main/java/com/javamasters/advanced/Annotations.java`](src/main/java/com/javamasters/advanced/Annotations.java)  
**Class:** `Annotations` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 137: Annotations and Metadata.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/annotations
 */
public class Annotations {
    public static void main(String[] args) {
        System.out.println(Mapper.class.isAnnotationPresent(FunctionalInterface.class));
    }

@Deprecated(since = "2.0", forRemoval = false)
static void oldApi() { }
@FunctionalInterface
interface Mapper<T, R> { R map(T value); }
}
```

**Representative output**

```text
true
```

**Common mistake / instructor note**

Annotations are metadata, not executable magic by themselves. Retention policy determines whether they are available at runtime.

**Practice task**

Extend the Annotations and Metadata example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Annotations and Metadata**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 138: Defining Custom Annotations

**What you learn**

A custom annotation uses `@interface` and can define elements with defaults. Retention controls how long metadata is kept; Target restricts where it may be used. Runtime frameworks often combine custom annotations with reflection to implement validation, mapping, or dependency injection.

**Source file:** [`src/main/java/com/javamasters/advanced/CustomAnnotations.java`](src/main/java/com/javamasters/advanced/CustomAnnotations.java)  
**Class:** `CustomAnnotations` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 138: Defining Custom Annotations.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/custom-annotations
 */
public class CustomAnnotations {
    public static void main(String[] args) throws Exception {
        var method = AccountService.class.getMethod("transfer");
        System.out.println(method.getAnnotation(Audited.class).value());
    }

@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(java.lang.annotation.ElementType.METHOD)
@interface Audited { String value(); }
static class AccountService {
    @Audited("money-transfer")
    public void transfer() { }
}
}
```

**Representative output**

```text
money-transfer
```

**Common mistake / instructor note**

Pick the narrowest useful @Target and the least powerful retention policy that meets the requirement. Runtime annotations have reflective overhead and compatibility implications.

**Practice task**

Extend the Defining Custom Annotations example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Defining Custom Annotations**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 139: Reflection and Runtime Introspection

**What you learn**

Reflection inspects classes, methods, fields, constructors, and annotations at runtime. It enables frameworks, test tools, serializers, and dependency containers, but weakens compile-time guarantees and can complicate native-image and module boundaries. Prefer ordinary polymorphism when types are known.

**Source file:** [`src/main/java/com/javamasters/advanced/Reflection.java`](src/main/java/com/javamasters/advanced/Reflection.java)  
**Class:** `Reflection` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 139: Reflection and Runtime Introspection.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/reflection
 */
public class Reflection {
    public static void main(String[] args) {
        Class<?> type = java.util.ArrayList.class;
        System.out.println(type.getSimpleName());
        System.out.println(type.isAssignableFrom(java.util.ArrayList.class));
        System.out.println(java.util.Arrays.stream(type.getDeclaredMethods()).anyMatch(m -> m.getName().equals("add")));
    }
}
```

**Representative output**

```text
ArrayList
true
true
```

**Common mistake / instructor note**

Reflection can fail due to access restrictions and module boundaries. Avoid reflective access to private internals unless the design explicitly requires it.

**Practice task**

Extend the Reflection and Runtime Introspection example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Reflection and Runtime Introspection**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 140: Class Objects and Class Loading

**What you learn**

Every loaded class has a Class object describing its runtime type. Class loading, linking, and initialization are distinct phases. Static initialization occurs when a class is actively used, while loading may happen earlier. ClassLoader identity also participates in runtime type identity.

**Source file:** [`src/main/java/com/javamasters/advanced/ClassObjectAndLoading.java`](src/main/java/com/javamasters/advanced/ClassObjectAndLoading.java)  
**Class:** `ClassObjectAndLoading` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 140: Class Objects and Class Loading.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/class-object-and-loading
 */
public class ClassObjectAndLoading {
    public static void main(String[] args) {
        System.out.println(String.class.getName());
        System.out.println(Integer.class.getSuperclass().getName());
        System.out.println(java.util.List.class.isInterface());
    }
}
```

**Representative output**

```text
java.lang.String
java.lang.Number
true
```

**Common mistake / instructor note**

Two classes with the same fully qualified name loaded by different class loaders are distinct runtime types. Avoid assuming that class loading is identical to initialization.

**Practice task**

Extend the Class Objects and Class Loading example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Class Objects and Class Loading**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 141: JVM Runtime Memory Areas

**What you learn**

The JVM runtime uses areas such as heap, Java stacks, method area/metaspace, and per-thread program counters. Objects generally live on the heap, while stack frames hold local variables and operand stacks. These are conceptual runtime areas; JIT optimization may change physical allocation while preserving observable semantics.

**Source file:** [`src/main/java/com/javamasters/advanced/JvmMemoryModel.java`](src/main/java/com/javamasters/advanced/JvmMemoryModel.java)  
**Class:** `JvmMemoryModel` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 141: JVM Runtime Memory Areas.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/jvm-memory-model
 */
public class JvmMemoryModel {
    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();
        long used = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Processors: " + runtime.availableProcessors());
        System.out.println("Max memory configured: " + (runtime.maxMemory() > 0));
        System.out.println("Used heap sample available: " + (used >= 0));
    }
}
```

**Representative output**

```text
Processors: [machine-dependent]
Max memory configured: true
Used heap sample available: true
```

**Common mistake / instructor note**

Do not treat one heap measurement as a leak diagnosis. Memory readings fluctuate and are affected by GC, allocation, and JVM configuration.

**Practice task**

Extend the JVM Runtime Memory Areas example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **JVM Runtime Memory Areas**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 142: Garbage Collection and Object Reachability

**What you learn**

Garbage collection reclaims heap objects that are no longer reachable from GC roots. Developers should design clear object lifetimes and release non-memory resources deterministically. Calling System.gc() is only a hint and must not be used as a correctness mechanism.

**Source file:** [`src/main/java/com/javamasters/advanced/GarbageCollection.java`](src/main/java/com/javamasters/advanced/GarbageCollection.java)  
**Class:** `GarbageCollection` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 142: Garbage Collection and Object Reachability.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/garbage-collection
 */
public class GarbageCollection {
    public static void main(String[] args) {
        var values = new java.util.ArrayList<byte[]>();
        values.add(new byte[1024]);
        System.out.println(values.size());
        values.clear();
        System.out.println(values.size());
    }
}
```

**Representative output**

```text
1
0
```

**Common mistake / instructor note**

Garbage collection does not close files, sockets, or database connections. Use try-with-resources for resources with explicit lifetimes.

**Practice task**

Extend the Garbage Collection and Object Reachability example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Garbage Collection and Object Reachability**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 143: Weak, Soft, and Phantom References

**What you learn**

Reference types provide different reachability strengths. Weak references are useful for structures such as canonicalizing maps when paired with a ReferenceQueue; soft references have historically been used for memory-sensitive caches but are not a substitute for a bounded cache. Phantom references support post-mortem cleanup coordination.

**Source file:** [`src/main/java/com/javamasters/advanced/WeakReferences.java`](src/main/java/com/javamasters/advanced/WeakReferences.java)  
**Class:** `WeakReferences` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 143: Weak, Soft, and Phantom References.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/weak-references
 */
public class WeakReferences {
    public static void main(String[] args) {
        var object = new Object();
        var weak = new java.lang.ref.WeakReference<>(object);
        System.out.println(weak.get() == object);
        object = null;
        System.out.println("A weak reference may be cleared after GC; do not assert its timing.");
    }
}
```

**Representative output**

```text
true
A weak reference may be cleared after GC; do not assert its timing.
```

**Common mistake / instructor note**

GC timing is nondeterministic. A weak reference may clear at any time after the referent becomes weakly reachable; do not build correctness on when it happens.

**Practice task**

Extend the Weak, Soft, and Phantom References example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Weak, Soft, and Phantom References**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 144: Logging with java.util.logging

**What you learn**

Logging records diagnostic events at levels such as SEVERE, WARNING, INFO, and FINE. Prefer parameterized messages and include relevant context without leaking secrets. Applications commonly use a logging facade and structured logging backend, but the JDK includes java.util.logging for dependency-free examples.

**Source file:** [`src/main/java/com/javamasters/advanced/LoggingJul.java`](src/main/java/com/javamasters/advanced/LoggingJul.java)  
**Class:** `LoggingJul` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 144: Logging with java.util.logging.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/logging-jul
 */
public class LoggingJul {
    public static void main(String[] args) {
        var logger = java.util.logging.Logger.getLogger("com.example.checkout");
        logger.info(() -> "Checkout accepted: orderId=ORD-42");
        System.out.println("Logging call completed");
    }
}
```

**Representative output**

```text
[INFO log line]
Logging call completed
```

**Common mistake / instructor note**

Avoid logging passwords, access tokens, payment card data, or personal information. Configure levels and handlers intentionally; default console output can vary by runtime.

**Practice task**

Extend the Logging with java.util.logging example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Logging with java.util.logging**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 145: Assertions and Defensive Validation

**What you learn**

Java assertions (`assert`) express internal assumptions that should hold if the program is correct. They are disabled by default unless the runtime enables assertions. They are not a replacement for validation of untrusted external input or business-rule exceptions.

**Source file:** [`src/main/java/com/javamasters/advanced/Assertions.java`](src/main/java/com/javamasters/advanced/Assertions.java)  
**Class:** `Assertions` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 145: Assertions and Defensive Validation.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/assertions
 */
public class Assertions {
    public static void main(String[] args) {
        int quantity = 3;
        assert quantity > 0 : "quantity must be positive";
        System.out.println("Invariant holds");
    }
}
```

**Representative output**

```text
Invariant holds
```

**Common mistake / instructor note**

Assertions may be disabled. Validate API input and business invariants with explicit checks that always execute.

**Practice task**

Extend the Assertions and Defensive Validation example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Assertions and Defensive Validation**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 146: ProcessBuilder and External Processes

**What you learn**

ProcessBuilder starts operating-system processes with explicit arguments, working directory, environment, and I/O handling. Avoid shell command concatenation; pass arguments as separate strings to reduce injection risks. Process lifetime, exit code, and output streams must be handled.

**Source file:** [`src/main/java/com/javamasters/advanced/ProcessApi.java`](src/main/java/com/javamasters/advanced/ProcessApi.java)  
**Class:** `ProcessApi` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 146: ProcessBuilder and External Processes.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/process-api
 */
public class ProcessApi {
    public static void main(String[] args) throws Exception {
        var process = new ProcessBuilder("java", "-version").redirectErrorStream(true).start();
        try (var reader = new java.io.BufferedReader(new java.io.InputStreamReader(process.getInputStream()))) {
            System.out.println(reader.readLine());
        }
        int exit = process.waitFor();
        System.out.println("exit=" + exit);
    }
}
```

**Representative output**

```text
[JDK version line]
exit=0
```

**Common mistake / instructor note**

Never concatenate untrusted user input into shell commands. Capture or redirect output to avoid a child process blocking on a full pipe.

**Practice task**

Extend the ProcessBuilder and External Processes example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **ProcessBuilder and External Processes**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 147: UUIDs and Identifiers

**What you learn**

UUID provides 128-bit identifiers and standard textual formatting. Random UUIDs are useful for unique identifiers, but they are not automatically ordered or suitable as secrets. Identifier design should also consider database index locality, entropy, privacy, and interoperability.

**Source file:** [`src/main/java/com/javamasters/advanced/Uuid.java`](src/main/java/com/javamasters/advanced/Uuid.java)  
**Class:** `Uuid` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 147: UUIDs and Identifiers.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/uuid
 */
public class Uuid {
    public static void main(String[] args) {
        var id = java.util.UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        System.out.println(id);
        System.out.println(id.version());
    }
}
```

**Representative output**

```text
123e4567-e89b-12d3-a456-426614174000
1
```

**Common mistake / instructor note**

UUID uniqueness is probabilistic, not a mathematical guarantee. Do not expose internal identifiers if they reveal sensitive business information.

**Practice task**

Extend the UUIDs and Identifiers example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **UUIDs and Identifiers**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 148: ServiceLoader and Pluggable Implementations

**What you learn**

ServiceLoader discovers provider implementations of a service interface, enabling plugin-style architectures without hard-coding each implementation. Providers are declared through module metadata or service configuration files. The pattern is useful for drivers and extension points but should be used only when runtime discovery adds value.

**Source file:** [`src/main/java/com/javamasters/advanced/ServiceLoader.java`](src/main/java/com/javamasters/advanced/ServiceLoader.java)  
**Class:** `ServiceLoader` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 148: ServiceLoader and Pluggable Implementations.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/service-loader
 */
public class ServiceLoader {
    public static void main(String[] args) {
        interface Formatter { String format(String value); }
        class UpperFormatter implements Formatter { public String format(String value) { return value.toUpperCase(); } }
        Formatter formatter = new UpperFormatter();
        System.out.println(formatter.format("service"));
    }
}
```

**Representative output**

```text
SERVICE
```

**Common mistake / instructor note**

A manual example can teach the provider interface, but actual ServiceLoader discovery requires provider registration. Document the service configuration or module declaration in real plugin systems.

**Practice task**

Extend the ServiceLoader and Pluggable Implementations example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **ServiceLoader and Pluggable Implementations**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 149: Java Platform Module System

**What you learn**

JPMS introduces named modules with explicit dependencies and exported packages. `module-info.java` declares `requires`, `exports`, `opens`, `uses`, and `provides`. Modules improve encapsulation and dependency readability, but adoption should match deployment and library requirements.

**Source file:** [`src/main/java/com/javamasters/advanced/JavaModules.java`](src/main/java/com/javamasters/advanced/JavaModules.java)  
**Class:** `JavaModules` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 149: Java Platform Module System.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/java-modules
 */
public class JavaModules {
    public static void main(String[] args) {
        // Conceptual module-info.java:
        // module com.example.catalog {
        //     requires java.logging;
        //     exports com.example.catalog.api;
        // }
        System.out.println(ModuleLayer.boot().modules().stream().anyMatch(m -> m.getName().equals("java.base")));
    }
}
```

**Representative output**

```text
true
```

**Common mistake / instructor note**

A package being public does not mean it is exported from a named module. Distinguish exports (compile-time API access) from opens (deep reflection).

**Practice task**

Extend the Java Platform Module System example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Java Platform Module System**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 150: JVM Options and Runtime Observability

**What you learn**

JVM flags configure heap sizing, garbage collection, diagnostics, and runtime behavior. Production tuning should start from measurements: CPU, allocation rate, pause time, latency percentiles, thread counts, and heap occupancy. Keep reproducible options in deployment configuration instead of folklore.

**Source file:** [`src/main/java/com/javamasters/advanced/JvmOptionsObservability.java`](src/main/java/com/javamasters/advanced/JvmOptionsObservability.java)  
**Class:** `JvmOptionsObservability` · **Package:** `com.javamasters.advanced`

**Complete example**

```java
package com.javamasters.advanced;

/**
 * Lesson 150: JVM Options and Runtime Observability.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/jvm-options-observability
 */
public class JvmOptionsObservability {
    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();
        System.out.println("JVM=" + System.getProperty("java.vm.name"));
        System.out.println("Java=" + System.getProperty("java.version"));
        System.out.println("Processors=" + runtime.availableProcessors());
    }
}
```

**Representative output**

```text
JVM=[runtime-specific]
Java=21...
Processors=[machine-dependent]
```

**Common mistake / instructor note**

Do not tune flags without a representative workload and baseline. Heap settings that help throughput may worsen latency or container memory pressure.

**Practice task**

Extend the JVM Options and Runtime Observability example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **JVM Options and Runtime Observability**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

## Design, Testing, and Professional Engineering

Apply principles and patterns to manage change, define boundaries, test behavior, profile performance, and review code professionally.

**Track size:** 16 lessons · **Lessons:** 151–166

```mermaid
flowchart TD
    A[External input] --> B[Delivery / Controller]
    B --> C[Application use case]
    C --> D[Domain model and rules]
    C --> E[Ports / Interfaces]
    E --> F[Infrastructure adapters]
    F --> G[Database, HTTP, filesystem]
```

### Lesson 151: SOLID Principles in Java

**What you learn**

SOLID is a set of design heuristics: Single Responsibility, Open/Closed, Liskov Substitution, Interface Segregation, and Dependency Inversion. They guide change boundaries and substitution behavior, but are not mechanical rules. A small cohesive design is usually better than introducing abstractions for hypothetical futures.

**Source file:** [`src/main/java/com/javamasters/design/SolidPrinciples.java`](src/main/java/com/javamasters/design/SolidPrinciples.java)  
**Class:** `SolidPrinciples` · **Package:** `com.javamasters.design`

**Complete example**

```java
package com.javamasters.design;

/**
 * Lesson 151: SOLID Principles in Java.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/solid-principles
 */
public class SolidPrinciples {
    public static void main(String[] args) {
        interface DiscountPolicy { java.math.BigDecimal discountFor(java.math.BigDecimal amount); }
        class NoDiscount implements DiscountPolicy {
            public java.math.BigDecimal discountFor(java.math.BigDecimal amount) { return java.math.BigDecimal.ZERO; }
        }
        class Checkout {
            private final DiscountPolicy policy;
            Checkout(DiscountPolicy policy) { this.policy = policy; }
            java.math.BigDecimal total(java.math.BigDecimal amount) { return amount.subtract(policy.discountFor(amount)); }
        }
        System.out.println(new Checkout(new NoDiscount()).total(new java.math.BigDecimal("50.00")));
    }
}
```

**Representative output**

```text
50.00
```

**Common mistake / instructor note**

SOLID does not mean one class per method or interface for every class. Apply principles to reduce real coupling and make expected changes local.

**Practice task**

Extend the SOLID Principles in Java example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **SOLID Principles in Java**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 152: Strategy Pattern

**What you learn**

The Strategy pattern encapsulates interchangeable algorithms behind a common interface. A caller depends on the abstraction and receives a concrete strategy through construction or configuration. This reduces conditional branching when multiple policies vary independently.

**Source file:** [`src/main/java/com/javamasters/design/StrategyPattern.java`](src/main/java/com/javamasters/design/StrategyPattern.java)  
**Class:** `StrategyPattern` · **Package:** `com.javamasters.design`

**Complete example**

```java
package com.javamasters.design;

/**
 * Lesson 152: Strategy Pattern.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/strategy-pattern
 */
public class StrategyPattern {
    public static void main(String[] args) {
        interface ShippingCost { int calculate(int distanceKm); }
        class StandardShipping implements ShippingCost { public int calculate(int km) { return km * 2; } }
        class ExpressShipping implements ShippingCost { public int calculate(int km) { return km * 4 + 10; } }
        ShippingCost strategy = new ExpressShipping();
        System.out.println(strategy.calculate(5));
    }
}
```

**Representative output**

```text
30
```

**Common mistake / instructor note**

A strategy abstraction is valuable when there are meaningful alternatives. Do not create a pattern just to replace a single clear if statement.

**Practice task**

Extend the Strategy Pattern example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Strategy Pattern**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 153: Factory Pattern

**What you learn**

A factory centralizes object creation when construction depends on configuration, input, or implementation choice. It hides creation details from callers and can enforce valid combinations. Keep factories simple; dependency injection containers often perform this role in larger applications.

**Source file:** [`src/main/java/com/javamasters/design/FactoryPattern.java`](src/main/java/com/javamasters/design/FactoryPattern.java)  
**Class:** `FactoryPattern` · **Package:** `com.javamasters.design`

**Complete example**

```java
package com.javamasters.design;

/**
 * Lesson 153: Factory Pattern.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/factory-pattern
 */
public class FactoryPattern {
    public static void main(String[] args) {
        Exporter selected = exporter("json");
        System.out.println(selected.export("order-1"));
    }

interface Exporter { String export(String value); }
static class CsvExporter implements Exporter { public String export(String value) { return "CSV:" + value; } }
static class JsonExporter implements Exporter { public String export(String value) { return "JSON:" + value; } }
static Exporter exporter(String type) {
    return switch (type.toLowerCase()) { case "csv" -> new CsvExporter(); case "json" -> new JsonExporter(); default -> throw new IllegalArgumentException("Unsupported: " + type); };
}
}
```

**Representative output**

```text
JSON:order-1
```

**Common mistake / instructor note**

Avoid giant factories with dozens of unrelated branches. Consider registration or polymorphism when the set of implementations grows.

**Practice task**

Extend the Factory Pattern example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Factory Pattern**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 154: Builder Pattern

**What you learn**

Builder separates object construction from the finished object representation. It is useful when a type has many optional parameters, validation rules, or a fluent construction API. A builder should produce a valid object and prevent partial invalid state from escaping.

**Source file:** [`src/main/java/com/javamasters/design/BuilderPattern.java`](src/main/java/com/javamasters/design/BuilderPattern.java)  
**Class:** `BuilderPattern` · **Package:** `com.javamasters.design`

**Complete example**

```java
package com.javamasters.design;

/**
 * Lesson 154: Builder Pattern.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/builder-pattern
 */
public class BuilderPattern {
    public static void main(String[] args) {
        record ReportRequest(String title, int pageSize, boolean includeArchived) {
            static class Builder {
                private String title = "Untitled";
                private int pageSize = 20;
                private boolean includeArchived;
                Builder title(String value) { title = value; return this; }
                Builder pageSize(int value) { pageSize = value; return this; }
                Builder includeArchived(boolean value) { includeArchived = value; return this; }
                ReportRequest build() {
                    if (pageSize < 1 || pageSize > 500) throw new IllegalArgumentException("pageSize out of range");
                    return new ReportRequest(title, pageSize, includeArchived);
                }
            }
        }
        var request = new ReportRequest.Builder().title("Sales").pageSize(50).build();
        System.out.println(request);
    }
}
```

**Representative output**

```text
ReportRequest[title=Sales, pageSize=50, includeArchived=false]
```

**Common mistake / instructor note**

Builders should not become mutable domain objects. Validate at build time and keep required fields impossible to omit where practical.

**Practice task**

Extend the Builder Pattern example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Builder Pattern**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 155: Observer Pattern and Events

**What you learn**

Observer defines a one-to-many notification relationship between a publisher and listeners. It is useful for in-process events such as UI updates or domain notifications. Listener lifecycle, exception isolation, ordering, and synchronous versus asynchronous delivery must be explicit.

**Source file:** [`src/main/java/com/javamasters/design/ObserverPattern.java`](src/main/java/com/javamasters/design/ObserverPattern.java)  
**Class:** `ObserverPattern` · **Package:** `com.javamasters.design`

**Complete example**

```java
package com.javamasters.design;

/**
 * Lesson 155: Observer Pattern and Events.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/observer-pattern
 */
public class ObserverPattern {
    public static void main(String[] args) {
        interface Listener { void onEvent(String event); }
        class Publisher {
            private final java.util.List<Listener> listeners = new java.util.ArrayList<>();
            void subscribe(Listener listener) { listeners.add(listener); }
            void publish(String event) { listeners.forEach(listener -> listener.onEvent(event)); }
        }
        var publisher = new Publisher();
        publisher.subscribe(event -> System.out.println("audit=" + event));
        publisher.publish("ORDER_CREATED");
    }
}
```

**Representative output**

```text
audit=ORDER_CREATED
```

**Common mistake / instructor note**

One listener throwing an exception may stop later listeners in a naive publisher. Decide whether to isolate listener failures and how subscription removal works.

**Practice task**

Extend the Observer Pattern and Events example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Observer Pattern and Events**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 156: Decorator Pattern

**What you learn**

Decorator adds behavior around an object while preserving the same interface. It supports composition of features such as compression, encryption, caching, and metrics. A decorator should preserve the wrapped abstraction’s contract and avoid surprising changes to semantics.

**Source file:** [`src/main/java/com/javamasters/design/DecoratorPattern.java`](src/main/java/com/javamasters/design/DecoratorPattern.java)  
**Class:** `DecoratorPattern` · **Package:** `com.javamasters.design`

**Complete example**

```java
package com.javamasters.design;

/**
 * Lesson 156: Decorator Pattern.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/decorator-pattern
 */
public class DecoratorPattern {
    public static void main(String[] args) {
        interface Message { String text(); }
        class PlainMessage implements Message { public String text() { return "hello"; } }
        class BracketMessage implements Message {
            private final Message inner;
            BracketMessage(Message inner) { this.inner = inner; }
            public String text() { return "[" + inner.text() + "]"; }
        }
        Message message = new BracketMessage(new PlainMessage());
        System.out.println(message.text());
    }
}
```

**Representative output**

```text
[hello]
```

**Common mistake / instructor note**

Too many decorator layers can make debugging difficult. Keep composition visible and preserve behavioral expectations of the wrapped interface.

**Practice task**

Extend the Decorator Pattern example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Decorator Pattern**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 157: Adapter Pattern

**What you learn**

Adapter translates one interface into another expected by a client. It is useful for integrating legacy APIs, third-party SDKs, and external systems without spreading their types throughout the application. The adapter is also a natural boundary for mapping errors and data formats.

**Source file:** [`src/main/java/com/javamasters/design/AdapterPattern.java`](src/main/java/com/javamasters/design/AdapterPattern.java)  
**Class:** `AdapterPattern` · **Package:** `com.javamasters.design`

**Complete example**

```java
package com.javamasters.design;

/**
 * Lesson 157: Adapter Pattern.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/adapter-pattern
 */
public class AdapterPattern {
    public static void main(String[] args) {
        interface PaymentGateway { boolean charge(int cents); }
        class LegacyBankApi { int debit(int cents) { return cents > 0 ? 0 : -1; } }
        class BankAdapter implements PaymentGateway {
            private final LegacyBankApi bank;
            BankAdapter(LegacyBankApi bank) { this.bank = bank; }
            public boolean charge(int cents) { return bank.debit(cents) == 0; }
        }
        System.out.println(new BankAdapter(new LegacyBankApi()).charge(2500));
    }
}
```

**Representative output**

```text
true
```

**Common mistake / instructor note**

Do not let vendor-specific exceptions or DTOs leak across every layer. Translate them at the integration boundary.

**Practice task**

Extend the Adapter Pattern example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Adapter Pattern**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 158: Dependency Injection by Constructor

**What you learn**

Dependency injection supplies an object’s collaborators from the outside. Constructor injection makes dependencies explicit, supports immutability, and simplifies unit testing. Frameworks such as Spring automate object creation, but the underlying design works with plain Java.

**Source file:** [`src/main/java/com/javamasters/design/DependencyInjection.java`](src/main/java/com/javamasters/design/DependencyInjection.java)  
**Class:** `DependencyInjection` · **Package:** `com.javamasters.design`

**Complete example**

```java
package com.javamasters.design;

/**
 * Lesson 158: Dependency Injection by Constructor.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/dependency-injection
 */
public class DependencyInjection {
    public static void main(String[] args) {
        interface Clock { String now(); }
        class FixedClock implements Clock { public String now() { return "2026-12-21"; } }
        class GreetingService {
            private final Clock clock;
            GreetingService(Clock clock) { this.clock = java.util.Objects.requireNonNull(clock); }
            String greeting() { return "Hello at " + clock.now(); }
        }
        System.out.println(new GreetingService(new FixedClock()).greeting());
    }
}
```

**Representative output**

```text
Hello at 2026-12-21
```

**Common mistake / instructor note**

Avoid field injection when explicit constructor dependencies would be clearer. Do not make the service locator a hidden global dependency container.

**Practice task**

Extend the Dependency Injection by Constructor example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Dependency Injection by Constructor**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 159: Layered Architecture and Dependency Direction

**What you learn**

A layered application separates delivery, application/use-case, domain, and infrastructure concerns. A controller translates transport input; an application service coordinates a use case; the domain owns business rules; repositories adapt persistence. Keep dependencies pointing toward stable business rules rather than allowing the domain to depend on web or database frameworks.

**Source file:** [`src/main/java/com/javamasters/design/LayeredArchitecture.java`](src/main/java/com/javamasters/design/LayeredArchitecture.java)  
**Class:** `LayeredArchitecture` · **Package:** `com.javamasters.design`

**Complete example**

```java
package com.javamasters.design;

/**
 * Lesson 159: Layered Architecture and Dependency Direction.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/layered-architecture
 */
public class LayeredArchitecture {
    public static void main(String[] args) {
        // Illustrative dependency direction:
        // Web Controller -> Application Service -> Domain Model
        //                                      -> Repository Port <- Database Adapter
        record Transfer(String from, String to, int cents) {
            Transfer { if (cents <= 0) throw new IllegalArgumentException("cents must be positive"); }
        }
        System.out.println(new Transfer("A", "B", 500));
    }
}
```

**Representative output**

```text
Transfer[from=A, to=B, cents=500]
```

**Common mistake / instructor note**

Layering is not a reason to create empty pass-through classes. Add boundaries where they protect business rules, testability, or change isolation.

**Practice task**

Extend the Layered Architecture and Dependency Direction example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Layered Architecture and Dependency Direction**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 160: DTOs, Mapping, and Boundary Validation

**What you learn**

A DTO is a data shape for a boundary such as HTTP, messaging, or persistence. It should not automatically become the domain model. Validate untrusted data at entry, map it deliberately into domain values, and avoid exposing persistence entities as public API contracts.

**Source file:** [`src/main/java/com/javamasters/design/DtoMappingValidation.java`](src/main/java/com/javamasters/design/DtoMappingValidation.java)  
**Class:** `DtoMappingValidation` · **Package:** `com.javamasters.design`

**Complete example**

```java
package com.javamasters.design;

/**
 * Lesson 160: DTOs, Mapping, and Boundary Validation.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/dto-mapping-validation
 */
public class DtoMappingValidation {
    public static void main(String[] args) {
        record CreateUserRequest(String email, String displayName) {
            CreateUserRequest {
                if (email == null || !email.contains("@")) throw new IllegalArgumentException("Invalid email");
                if (displayName == null || displayName.isBlank()) throw new IllegalArgumentException("Name required");
            }
        }
        var request = new CreateUserRequest("ada@example.com", "Ada");
        System.out.println(request.displayName());
    }
}
```

**Representative output**

```text
Ada
```

**Common mistake / instructor note**

Validation annotations are useful in frameworks, but understand which layer actually triggers validation. Do not assume declaring an annotation executes it.

**Practice task**

Extend the DTOs, Mapping, and Boundary Validation example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **DTOs, Mapping, and Boundary Validation**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 161: Unit Testing with JUnit Concepts

**What you learn**

A unit test verifies one behavior with controlled inputs and observable outcomes. Arrange–Act–Assert makes intent readable. JUnit 5 provides test discovery, assertions, lifecycle, parameterized tests, and extensions; this lesson keeps the code dependency-free while showing the core testing contract.

**Source file:** [`src/main/java/com/javamasters/design/UnitTestingAssertions.java`](src/main/java/com/javamasters/design/UnitTestingAssertions.java)  
**Class:** `UnitTestingAssertions` · **Package:** `com.javamasters.design`

**Complete example**

```java
package com.javamasters.design;

/**
 * Lesson 161: Unit Testing with JUnit Concepts.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/unit-testing-assertions
 */
public class UnitTestingAssertions {
    public static void main(String[] args) {
        int actual = calculateTotal(3, 1999);
        if (actual != 5997) throw new AssertionError("Expected 5997 but got " + actual);
        System.out.println("PASS: total calculation");
    }

static int calculateTotal(int quantity, int unitPriceCents) {
    if (quantity < 0 || unitPriceCents < 0) throw new IllegalArgumentException("negative input");
    return Math.multiplyExact(quantity, unitPriceCents);
}
}
```

**Representative output**

```text
PASS: total calculation
```

**Common mistake / instructor note**

A test that only executes code is not a meaningful assertion. Test edge cases, failure behavior, and business rules; avoid making tests depend on implementation details.

**Practice task**

Add tests for zero quantity, negative price, and integer overflow.

**Mastery check**

Without looking at the source, explain the key rule behind **Unit Testing with JUnit Concepts**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 162: Parameterized and Edge-Case Testing

**What you learn**

Parameterized tests run the same behavioral contract against multiple inputs. They reduce duplication and make boundary coverage visible. A useful test matrix includes ordinary inputs, boundaries, empty values, malformed inputs, and exceptional cases.

**Source file:** [`src/main/java/com/javamasters/design/ParameterizedTesting.java`](src/main/java/com/javamasters/design/ParameterizedTesting.java)  
**Class:** `ParameterizedTesting` · **Package:** `com.javamasters.design`

**Complete example**

```java
package com.javamasters.design;

/**
 * Lesson 162: Parameterized and Edge-Case Testing.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/parameterized-testing
 */
public class ParameterizedTesting {
    public static void main(String[] args) {
        var cases = java.util.Map.of(0, "zero", 1, "one", 2, "many", 10, "many");
        for (var entry : cases.entrySet()) {
            String actual = entry.getKey() == 0 ? "zero" : entry.getKey() == 1 ? "one" : "many";
            if (!actual.equals(entry.getValue())) throw new AssertionError(entry);
        }
        System.out.println("4 cases passed");
    }
}
```

**Representative output**

```text
4 cases passed
```

**Common mistake / instructor note**

A passing test suite does not prove all behavior is correct. Select cases from requirements, equivalence classes, and boundaries rather than arbitrary numbers.

**Practice task**

Extend the Parameterized and Edge-Case Testing example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Parameterized and Edge-Case Testing**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 163: Stubs, Fakes, Mocks, and Test Doubles

**What you learn**

A stub returns controlled values, a fake provides a lightweight working implementation, and a mock verifies interactions. Use the simplest test double that makes the test deterministic. Over-mocking can couple tests to internal call sequences and make refactoring unnecessarily expensive.

**Source file:** [`src/main/java/com/javamasters/design/TestDoubles.java`](src/main/java/com/javamasters/design/TestDoubles.java)  
**Class:** `TestDoubles` · **Package:** `com.javamasters.design`

**Complete example**

```java
package com.javamasters.design;

/**
 * Lesson 163: Stubs, Fakes, Mocks, and Test Doubles.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/test-doubles
 */
public class TestDoubles {
    public static void main(String[] args) {
        interface Inventory { boolean available(String sku); }
        class InMemoryInventory implements Inventory {
            private final java.util.Set<String> stock = java.util.Set.of("BOOK-1");
            public boolean available(String sku) { return stock.contains(sku); }
        }
        Inventory inventory = new InMemoryInventory();
        System.out.println(inventory.available("BOOK-1"));
        System.out.println(inventory.available("BOOK-2"));
    }
}
```

**Representative output**

```text
true
false
```

**Common mistake / instructor note**

A fake should preserve the relevant contract, not necessarily every production detail. Avoid verifying interactions when a state/result assertion expresses the behavior better.

**Practice task**

Extend the Stubs, Fakes, Mocks, and Test Doubles example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Stubs, Fakes, Mocks, and Test Doubles**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 164: Performance Measurement and Profiling

**What you learn**

Performance work begins with a reproducible workload and a baseline. Microbenchmarks are vulnerable to JIT warmup, dead-code elimination, GC, CPU frequency scaling, and measurement noise. Use JMH for JVM microbenchmarks and profilers for CPU, allocation, lock contention, and I/O bottlenecks.

**Source file:** [`src/main/java/com/javamasters/design/PerformanceProfiling.java`](src/main/java/com/javamasters/design/PerformanceProfiling.java)  
**Class:** `PerformanceProfiling` · **Package:** `com.javamasters.design`

**Complete example**

```java
package com.javamasters.design;

/**
 * Lesson 164: Performance Measurement and Profiling.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/performance-profiling
 */
public class PerformanceProfiling {
    public static void main(String[] args) {
        long start = System.nanoTime();
        long checksum = 0;
        for (int i = 0; i < 1_000_000; i++) checksum += i;
        long elapsed = System.nanoTime() - start;
        System.out.println("checksum=" + checksum);
        System.out.println("elapsedNanos=" + (elapsed >= 0));
    }
}
```

**Representative output**

```text
checksum=499999500000
elapsedNanos=true
```

**Common mistake / instructor note**

A single nanoTime loop is not a trustworthy benchmark. Use JMH with warmup, forks, measurement iterations, and realistic data.

**Practice task**

Extend the Performance Measurement and Profiling example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Performance Measurement and Profiling**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 165: Build Lifecycle and Dependency Management

**What you learn**

A build tool compiles source, resolves dependencies, runs tests, packages artifacts, and supports repeatable automation. Maven uses a declarative POM and standard lifecycle phases; Gradle offers a programmable model. Pin plugin versions and keep build logic reproducible.

**Source file:** [`src/main/java/com/javamasters/design/BuildTooling.java`](src/main/java/com/javamasters/design/BuildTooling.java)  
**Class:** `BuildTooling` · **Package:** `com.javamasters.design`

**Complete example**

```java
package com.javamasters.design;

/**
 * Lesson 165: Build Lifecycle and Dependency Management.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/build-tooling
 */
public class BuildTooling {
    public static void main(String[] args) {
        // Typical Maven lifecycle commands (run in a terminal):
        // mvn clean
        // mvn test
        // mvn verify
        // mvn package
        System.out.println("Builds should be repeatable and automated");
    }
}
```

**Representative output**

```text
Builds should be repeatable and automated
```

**Common mistake / instructor note**

Do not rely on dependencies that exist only on a developer machine. Pin versions and run the same verification command in CI and locally.

**Practice task**

Extend the Build Lifecycle and Dependency Management example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Build Lifecycle and Dependency Management**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

### Lesson 166: Git Workflow and Code Review

**What you learn**

A professional change is easier to review when it is focused, tested, documented, and split into meaningful commits. Code review examines correctness, maintainability, security, observability, and compatibility. A good pull request explains the problem, approach, trade-offs, and verification performed.

**Source file:** [`src/main/java/com/javamasters/design/GitWorkflowCodeReview.java`](src/main/java/com/javamasters/design/GitWorkflowCodeReview.java)  
**Class:** `GitWorkflowCodeReview` · **Package:** `com.javamasters.design`

**Complete example**

```java
package com.javamasters.design;

/**
 * Lesson 166: Git Workflow and Code Review.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/git-workflow-code-review
 */
public class GitWorkflowCodeReview {
    public static void main(String[] args) {
        var checklist = java.util.List.of("problem is clear", "tests cover behavior", "errors are handled", "secrets are absent", "docs are updated");
        checklist.forEach(item -> System.out.println("[ ] " + item));
    }
}
```

**Representative output**

```text
[ ] problem is clear
[ ] tests cover behavior
[ ] errors are handled
[ ] secrets are absent
[ ] docs are updated
```

**Common mistake / instructor note**

A large PR is not automatically impressive. Small, coherent, verifiable changes make engineering judgment visible.

**Practice task**

Extend the Git Workflow and Code Review example with a second realistic scenario, add one edge case, and write an assertion that verifies the expected behavior.

**Mastery check**

Without looking at the source, explain the key rule behind **Git Workflow and Code Review**, predict what changes if one important line is modified, and implement the practice task. If you cannot explain the behavior clearly, rerun the example with a debugger and return to the concept paragraph.

---

## Suggested study plan

The plan below is a paced path rather than a deadline. Spend more time on the sections that are new to you; the important measure is whether you can solve variations without copying.

| Phase | Focus | Suggested work | Evidence of mastery |
|---|---|---|---|
| 1 | Lessons 001–030 | Syntax, types, expressions, conditions, loops | Write small console programs and explain the output precisely. |
| 2 | Lessons 031–060 | Methods, arrays, text, OOP foundations | Model a small domain with validated classes and tests. |
| 3 | Lessons 061–090 | Exceptions, generics, collections | Choose the right collection and handle failure explicitly. |
| 4 | Lessons 091–115 | Lambdas, streams, Optional, I/O | Transform data and process files without unnecessary shared state. |
| 5 | Lessons 116–145 | Concurrency, JVM, advanced APIs | Explain race conditions, visibility, task lifetimes, and runtime behavior. |
| 6 | Lessons 146–166 | Design patterns, architecture, testing, delivery | Build a small, tested application with clear boundaries and a documented trade-off. |

### A repeatable 60–90 minute study session

1. **Read (10–15 min):** Identify the concept, why it exists, and the guarantee it provides.
2. **Trace (10–15 min):** Predict the output before running the program. Write down variable values after each statement.
3. **Run and modify (15–20 min):** Execute the sample, then deliberately change inputs and edge cases.
4. **Practice (20–30 min):** Solve the exercise from a blank file without copying the implementation.
5. **Teach back (5–10 min):** Explain the topic as if a teammate asked why the code behaves this way.

## Repository structure

```text
java-mastery-lab/
├── README.md                      # The complete textbook and all 166 source listings
├── pom.xml                        # Java 21 Maven build
├── LICENSE
├── CONTRIBUTING.md
├── LESSON_MANIFEST.json           # Machine-readable lesson index
├── assets/
│   └── java-mastery-banner.svg
├── docs/
│   ├── CURRICULUM.md
│   ├── GLOSSARY.md
│   └── STUDY_PLAN.md
├── scripts/
│   ├── run-example.sh
│   ├── verify.sh
│   └── list-lessons.sh
├── .github/workflows/ci.yml
└── src/main/java/com/javamasters/
    ├── foundation/                       # 10 independent lesson classes
    ├── operators/                       # 10 independent lesson classes
    ├── controlflow/                       # 10 independent lesson classes
    ├── methods/                       # 9 independent lesson classes
    ├── arraysstrings/                       # 13 independent lesson classes
    ├── oop/                       # 19 independent lesson classes
    ├── exceptions/                       # 8 independent lesson classes
    ├── collections/                       # 17 independent lesson classes
    ├── functional/                       # 12 independent lesson classes
    ├── io/                       # 8 independent lesson classes
    ├── concurrency/                       # 14 independent lesson classes
    ├── advanced/                       # 20 independent lesson classes
    ├── design/                       # 16 independent lesson classes
```

## Learning outcomes

After completing this curriculum and its exercises, a learner should be able to:

- Read and explain common Java syntax, types, control flow, methods, and object behavior.
- Choose between classes, records, interfaces, composition, and inheritance based on the domain model.
- Use generics and collections without losing type safety or relying on accidental iteration order.
- Build readable transformations with lambdas and streams and know when a loop is clearer.
- Handle errors, external input, files, character encodings, HTTP responses, and resource lifetimes.
- Explain concurrency concepts such as visibility, atomicity, synchronization, task execution, and virtual threads.
- Reason about runtime behavior, date/time correctness, precision, memory, and JVM diagnostics.
- Apply basic design principles, patterns, testing techniques, and review practices to maintainable code.

## Version and compatibility policy

This repository targets **Java 21**. That version provides a modern LTS baseline and supports the language features used here, including records, sealed types, pattern matching for `instanceof`, pattern matching for `switch`, and virtual threads. The examples avoid preview language features. A few lessons discuss APIs or concepts whose status changed across Java releases; those chapters explicitly call out version considerations.

The repository deliberately uses the JDK wherever practical so that learners can focus on Java itself before introducing a framework. Frameworks such as Spring, persistence technologies, build automation, and cloud deployment are valuable next steps, but they are separate subjects from the Java language and core platform.

## Important teaching notes

- Output containing timestamps, memory sizes, processor counts, JDK version strings, logging metadata, or process version strings is intentionally marked as runtime-dependent.
- Collections such as `HashMap` and `HashSet` do not promise a stable iteration order unless an ordered implementation is selected.
- Concurrency examples avoid asserting scheduler timing. Correctness must not depend on a thread winning a race by chance.
- A lesson may show a compact example of a larger subject. Use the exercise and the linked source as a starting point for deeper experimentation, not as a substitute for the Java Language Specification or API documentation.
- Always check the official JDK documentation for version-specific details when applying a topic in production.

## Contributing

Corrections and carefully scoped new lessons are welcome. Follow [CONTRIBUTING.md](./CONTRIBUTING.md): keep examples standalone, make claims precise, document version assumptions, and verify every Java source file with Java 21.

## License

The educational content and code in this repository are provided under the [MIT License](./LICENSE).

---

**The standard for every lesson:** explain the concept, show working code, make the result understandable, expose a common mistake, and give the learner something meaningful to build.
