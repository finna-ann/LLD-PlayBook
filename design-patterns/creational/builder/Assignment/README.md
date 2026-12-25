# Builder Design Pattern
This repository contains curated questions and implementations for the Builder Design Pattern of Low Level Design (LLD). Each question is accompanied by a clean implementation along with the limitations and trade-offs of the approach, helping you go beyond textbook definitions and develop a practical, well-rounded understanding of when and how to apply the pattern effectively.

# What is Builder Design Pattern? 

The Builder is a creational design pattern that lets you construct complex objects step by step.
It separates the construction of a complex object from its representation, and allows the same construction process to create different representations.

## Problem
Imagine a complex object that requires laborious, step-by-step initialization of many fields and nested objects.
Constructing such complex objects with numerous optional parameters often leads to a mess of telescoping constructors or error-prone setter methods.

### Example
For example, let’s think about how to create a `House` object. To build a simple house, you need to construct four walls and a floor, install a door, fit a pair of windows, and build a roof. 
But what if you want a bigger, brighter house, with a backyard and other goodies (like a heating system, plumbing, and electrical wiring)?

- One way is to extend the base House class and create a set of subclasses to cover all combinations of the parameters. But it creates a considerable number of subclasses. Any new parameter will require growing this hierarchy even more.

- Another approach is to create a giant constructor right in the base House class with all possible parameters that control the house object. While this approach indeed eliminates the need for subclasses, it makes constructor calls pretty ugly.

## Solution
The Builder pattern suggests that you extract the object construction code out of its own class and move it to separate objects called builders.

**The Builder class  “builds” the Main class.**

So, where is Builder Design Pattern actually used?

- Where our creational logic is complex . (Multiple attributes)
- Where we have to validate the attributes before object creation.
- Where the object is immutable. (No Setters)






