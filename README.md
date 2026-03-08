# Java Pass-by-Value Demonstration

## Overview

This project demonstrates how Java handles parameter passing. Java always uses **pass-by-value** but the value passed may be either a primitive value or a reference to an object.

This example shows how primitive variables and object references behave differently when passed to methods.

## How to Compile and Run

Compile the program:

```bash
javac PassExample.java
```

Run the program:

```bash
java PassExample
```

## Expected Output

- Primitive value after method call: 10
- Object value after method call: 50

## Explanation

### Primitive Variables

When a primitive variable is passed to a method, Java sends a **copy of the value**. Any changes made inside the method affect only the copy and not the original variable.

### Object References

When an object is passed to a method, Java passes a **copy of the reference**. Both the original reference and the copied reference point to the same object in memory. Therefore, changes made to the object's fields inside the method are reflected outside the method.

## Key Concept

Java **always passes arguments by value**: - Primitive types → copy of the value - Objects → copy of the reference