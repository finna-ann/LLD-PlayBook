# Factory Design Pattern
This repository contains curated questions and implementations for the Factory Design Pattern — one of the most widely used creational design patterns in Low Level Design (LLD). 
Each question is accompanied by a clean implementation along with the limitations and trade-offs of the approach, helping you go beyond textbook definitions and develop a practical, well-rounded understanding of when and how to apply the pattern effectively.

## What is the Factory Design Pattern?
The Factory Design Pattern is a creational design pattern that provides an interface for creating objects without exposing the instantiation logic to the client. 
Instead of calling `new` directly, you delegate the responsibility of object creation to a factory — keeping your code loosely coupled and easier to extend.

## Types of Factory Pattern
### 1. Simple Factory
The simplest form — a single class with a static method that takes a parameter and returns the appropriate object.
- **How it works:** A `ShapeFactory` takes a string like "circle" or "square" and returns the corresponding object.
- **When to use:** When object creation logic is simple and unlikely to change often.
- **Drawback:** Violates the Open/Closed Principle — every time you add a new type, you have to modify the factory class.

### 2. Factory Method
Defines an interface or abstract class for creating an object, but lets subclasses decide which class to instantiate. The creation logic is pushed to child classes.
- **How it works**: A `Notification` abstract class has a `createNotification()` factory method. `SMSNotificationFactory` and `EmailNotificationFactory` each override it to return their respective objects.
- **When to use:** When you want subclasses to control what gets created, or when you anticipate adding new types frequently.
- **Drawback:** Can lead to a large number of subclasses as the number of product types grows.

### 3. Abstract Factory
**A factory of factories.** Provides an interface for creating families of related objects without specifying their concrete classes.
- **How it works:** A `UIFactory` interface has methods like `createButton()` and `createCheckbox()`. `WindowsUIFactory` and `MacUIFactory` implement it to return platform-specific components — ensuring consistency across a family of objects.
- **When to use:** When your system needs to work with multiple families of related objects and you want to enforce consistency among them.
- **Drawback:** Adding a new product type requires changes to all factory implementations, making it harder to extend individual products.
