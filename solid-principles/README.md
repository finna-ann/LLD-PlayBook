# SOLID Design Principles – Low Level Design (LLD)
This repository contains detailed implementations and explanations of the SOLID design principles — a foundational set of five object-oriented design guidelines that help engineers write clean, maintainable, and scalable code.

Each principle is broken down with clear explanations, highlighting limitations, and practical code examples to bridge the gap between theory and application, making this a useful reference for anyone preparing for Low Level Design (LLD) interviews or looking to strengthen their software design fundamentals.

# What are Principles ?

> **Principles -** Principles are rules , values and ethics that serves as the foundation for a system of belief or behaviour.
>

**System Design Principles -** Qualities or rules a software design should have to create a reliable software architecture.

## What is SRP?

> Single Responsibility Principle states that every code unit (class, modules , packages) should have only one reason to change.
In other words, `each class unit should have only one responsibility` .
>

**This is called Separation of Concern.**

*Violating SRP often leads to code that is harder to maintain and understand.*

### Identifying violation of SRP —

- Multiple IF/ELSE method
- Monster methods
- Helper or Utility Classes



## What is OCP?

> The Open-Closed Principle (OCP) states that software units (e.g., classes, modules, packages) should be open for extension but closed for modification.
>
- **Extensibility —** adding new functionality and features
- **Maintainability —** ensuring system keeps on working even after adding new features.


## What is LSP?

> *The Liskov Substitution Principle (LSP) states that objects of a derived class should be able to replace objects of the base class without affecting the correctness of the program.*
>

*Violating the LSP can lead to unexpected behavior when using polymorphism.*



## What is ISP?

> *Interface Segregation suggests that a class should not be forced to implement interfaces it doesn't use. It promotes breaking down large interfaces into smaller, more specific ones so that classes only need to implement the methods that are relevant to them.*
>
- TLDR;
    - Light Interface instead of thick, generalized ones.
    - Interface should be specific with less no. of methods (*Functional Interfaces are preferable as it would also follow SRP*)


## What is DIP?

> *Dependency Inversion states that high-level modules should not depend on low-level modules; both should depend on abstractions.*
>

In other words , no 2 classes should directly depend on each other. They should depend on each other via an interface in between.
