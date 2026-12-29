## 5) MealDirector + OCP (Multiple Builders)

A `MealDirector` constructs meals using a `MealBuilder`. It defines two meal types:

- a kids meal
- a vegan meal

Implement two separate builders:

- `FastFoodMealBuilder`
- `FineDiningMealBuilder`

These builders should produce different results for the same director method calls without modifying the Director class.

Justify how this satisfies the Open/Closed Principle (OCP).