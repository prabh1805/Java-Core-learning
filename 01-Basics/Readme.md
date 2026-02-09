# Java Basics – Day 1

This folder covers the **absolute foundations of Core Java**, written from the perspective of someone coming from a **C++ background**. The goal is not just to run Java code, but to understand **how Java thinks and executes programs**.

---

## 1. What is Java?

Java is a **platform-independent, object-oriented programming language**.

Unlike C++, Java code is **not compiled directly to machine code**.

### Compilation flow

```
.java  →  .class (bytecode)  →  JVM  →  Machine code
```

- **JDK**: Tools to develop Java programs (compiler, debugger, etc.)
- **JRE**: Environment required to run Java programs
- **JVM**: Executes bytecode and manages memory

---

## 2. Why is `main` the Entry Point?

Every Java program starts execution from:

```java
public static void main(String[] args)
```

The JVM looks **only** for this exact method signature to start the program.

---

## 3. Why is `main` Static?

- When the JVM starts, **no objects exist yet**
- The JVM needs a method it can call **without creating an object**

```java
ClassName.main(args);
```

Therefore, `main` must be declared `static`.

> `main` is static because the JVM needs an entry point that does not depend on object creation.

---

## 4. What does `String[] args` mean?

`args` represents **command-line arguments** passed to the program.

Example:

```bash
java MyApp hello 123
```

Inside `main`:

```java
args[0] = "hello"
args[1] = "123"
```

- Arguments are always received as **strings**
- Type conversion must be done manually

---

## 5. Java Memory Model (Stack vs Heap)

### Stack Memory

- Stores method calls
- Stores local variables
- Memory is automatically freed when a method ends

### Heap Memory

- Stores objects created using `new`
- Shared across methods via references
- Managed by **Garbage Collector**

```java
Person p = new Person();
```

- `p` → stored in stack
- `Person` object → stored in heap

---

## 6. References (No Pointers in Java)

Java does **not** support pointers like C++.

- Variables store **references**, not memory addresses
- References point to objects in the heap

Multiple references can point to the **same object**.

---

## 7. Static Blocks

Static blocks run **when a class is loaded**, not when `main` runs.

```java
static {
    System.out.println("Static block");
}
```

Key rules:

- Runs **once per class**
- Runs **before main**
- Runs **only if the class is loaded**

Java uses **lazy class loading** — classes are loaded only when first used.

---

## 8. Key Takeaways

- `main` is the entry point, but **not the first code executed**
- Static blocks run during **class loading**
- Java is **pass-by-value**, even for objects
- Objects live in the heap, references live in the stack

---

## Files in this Folder

- `HelloJava.java` → Basic program structure
- `MemoryTest.java` → Stack vs Heap behavior
- `PassTest.java` → Pass-by-value demonstration

---

This folder builds the foundation required to understand **OOP, Collections, and Streams** later in the repository.
