# Design Patterns in Java

A comprehensive collection of design pattern implementations in Java, based on examples from [refactoring.guru/design-patterns](https://refactoring.guru/design-patterns).

This repository contains practical code examples demonstrating 23 classic design patterns organized into three main categories: Creational, Structural, and Behavioral patterns.

## Table of Contents

- [Overview](#overview)
- [Project Structure](#project-structure)
- [Creational Patterns](#creational-patterns)
- [Structural Patterns](#structural-patterns)
- [Behavioral Patterns](#behavioral-patterns)
- [How to Use](#how-to-use)
- [Source](#source)

## Overview

This project serves as a learning resource for understanding design patterns through working Java code examples. Each pattern is implemented as a standalone example with a `Main.java` file that demonstrates the pattern in action.

**Note:** This is a code collection project - it contains Java source files but is not configured as a full Java project with build tools. The code can be compiled and run individually for educational purposes.

## Project Structure

```
design-patterns/
├── CreationalPatterns/     # Patterns for object creation
├── StructuralPatterns/      # Patterns for object composition
└── BehavioralPatterns/      # Patterns for object communication
```

Each pattern folder contains:
- `Main.java` - Demonstration of the pattern
- Supporting classes organized in subdirectories

## Creational Patterns

Creational patterns provide various object creation mechanisms, which increase flexibility and reuse of existing code.

### 1. **Abstract Factory**
Creates families of related objects without specifying their concrete classes.
- **Location:** `CreationalPatterns/AbstractFactory/`
- **Example:** GUI factory creating Windows/Mac buttons and checkboxes

### 2. **Builder**
Constructs complex objects step by step, allowing different representations.
- **Location:** `CreationalPatterns/Builder/`
- **Example:** Building cars and their manuals with various components

### 3. **Factory Method**
Provides an interface for creating objects, letting subclasses decide which class to instantiate.
- **Location:** `CreationalPatterns/FactoryMethod/`
- **Example:** Dialog factory creating platform-specific buttons

### 4. **Prototype**
Creates objects by cloning existing instances rather than creating new ones.
- **Location:** `CreationalPatterns/Prototype/`
- **Example:** Cloning shape objects (circles, rectangles)

### 5. **Singleton**
Ensures a class has only one instance and provides global access to it.
- **Location:** `CreationalPatterns/Singleton/`
- **Example:** Data service with single instance guarantee

## Structural Patterns

Structural patterns explain how to assemble objects and classes into larger structures while keeping them flexible and efficient.

### 6. **Adapter**
Allows objects with incompatible interfaces to collaborate.
- **Location:** `StructuralPatterns/Adapter/`
- **Example:** Adapting square pegs to fit round holes

### 7. **Bridge**
Separates an object's abstraction from its implementation so both can vary independently.
- **Location:** `StructuralPatterns/Bridge/`
- **Example:** Remote controls for different devices (TV, Radio)

### 8. **Composite**
Composes objects into tree structures to represent part-whole hierarchies.
- **Location:** `StructuralPatterns/Composite/`
- **Example:** Graphic shapes that can contain other shapes

### 9. **Decorator**
Attaches additional responsibilities to objects dynamically.
- **Location:** `StructuralPatterns/Decorator/`
- **Example:** Data source with encryption and compression decorators

### 10. **Facade**
Provides a simplified interface to a complex subsystem.
- **Location:** `StructuralPatterns/Facade/`
- **Example:** Video conversion facade simplifying codec operations

### 11. **Flyweight**
Reduces memory usage by sharing common parts of state between multiple objects.
- **Location:** `StructuralPatterns/Flyweight/`
- **Example:** Forest rendering with shared tree type data

### 12. **Proxy**
Provides a placeholder or surrogate for another object to control access to it.
- **Location:** `StructuralPatterns/Proxy/`
- **Example:** YouTube video caching proxy

## Behavioral Patterns

Behavioral patterns are concerned with algorithms and the assignment of responsibilities between objects.

### 13. **Chain of Responsibility**
Passes requests along a chain of handlers until one handles it.
- **Location:** `BehavioralPatterns/ChainOfRespsibility/`
- **Example:** Authentication middleware chain (throttling, user check, role check)

### 14. **Command**
Turns requests into objects, allowing parameterization and queuing.
- **Location:** `BehavioralPatterns/Command/`
- **Example:** Text editor with copy, cut, paste commands

### 15. **Iterator**
Provides a way to access elements of a collection sequentially.
- **Location:** `BehavioralPatterns/Iterator/`
- **Example:** Iterating over social network profiles (Facebook, LinkedIn)

### 16. **Mediator**
Reduces coupling between components by having them communicate through a mediator.
- **Location:** `BehavioralPatterns/Mediator/`
- **Example:** Authentication dialog coordinating UI components

### 17. **Memento**
Captures and externalizes an object's internal state for later restoration.
- **Location:** `BehavioralPatterns/Memento/`
- **Example:** Text editor with undo/redo functionality

### 18. **Observer**
Notifies multiple objects about events happening to the object they're observing.
- **Location:** `BehavioralPatterns/Observer/`
- **Example:** Event manager with email and log notification listeners

### 19. **State**
Allows an object to alter its behavior when its internal state changes.
- **Location:** `BehavioralPatterns/State/`
- **Example:** Audio player with different states (ready, playing, locked)

### 20. **Strategy**
Defines a family of algorithms, encapsulates each one, and makes them interchangeable.
- **Location:** `BehavioralPatterns/Strategy/`
- **Example:** Payment processing with different strategies (PayPal, Credit Card)

### 21. **Template Method**
Defines the skeleton of an algorithm in a method, deferring some steps to subclasses.
- **Location:** `BehavioralPatterns/TemplateMethod/`
- **Example:** Social network authentication template (Facebook, Twitter)

### 22. **Visitor**
Separates algorithms from the objects on which they operate.
- **Location:** `BehavioralPatterns/Visitor/`
- **Example:** XML export visitor for shape objects

## How to Use

### Compiling and Running Examples

Each pattern can be compiled and run independently. Here's how:

1. **Navigate to a pattern directory:**
   ```bash
   cd CreationalPatterns/Singleton
   ```

2. **Compile the Java files:**
   ```bash
   javac -d . *.java **/*.java
   ```
   Or compile all files in the pattern directory:
   ```bash
   javac -d . -sourcepath . Main.java
   ```

3. **Run the example:**
   ```bash
   java CreationalPatterns.Singleton.Main
   ```

### Using an IDE

You can import this project into any Java IDE (IntelliJ IDEA, Eclipse, VS Code with Java extensions) and run the `Main.java` files directly from the IDE.

### Project Setup (Optional)

If you want to set up as a proper Java project:

1. Create a `pom.xml` for Maven or `build.gradle` for Gradle
2. Organize source files in `src/main/java/`
3. Add build configuration

However, the code works as-is for educational purposes.

## Source

All examples are based on the excellent design pattern explanations and pseudo-code from:

**🔗 [refactoring.guru/design-patterns](https://refactoring.guru/design-patterns)**

The implementations in this repository translate the conceptual examples from refactoring.guru into working Java code, making them practical learning resources for understanding design patterns in Java.

---

## Notes

- This is an educational project focused on demonstrating design patterns
- Code examples are simplified for clarity and learning purposes
- Each pattern is self-contained and can be studied independently
- The implementations follow the structure and concepts from refactoring.guru

---

**Happy Learning! **

