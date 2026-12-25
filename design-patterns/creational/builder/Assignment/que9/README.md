## 9) Fluent Email Builder + Step Builder Constraint

Implement a fluent `EmailBuilder` that supports:

- multiple `to()` recipients
- multiple `cc()` recipients
- a single `subject()`
- a single `body()`

- optional attachments

A `send()` method should internally call `build()` before dispatching.

Additionally, enforce at compile time that `cc()` cannot be called before `to()` using the Step Builder pattern.

Explain how Step Builder provides stronger guarantees compared to runtime validation.