Our class `Bird-v1` violates LSP , as adding new bird does not fully replace the original `Bird` class.

Therefore, we modify our class to `Bird-v2` which adheres LSP —

- We implement `fly()` method in a child class, say `Flyables` instead of having it in the `Bird` class