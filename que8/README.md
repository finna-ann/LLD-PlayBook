## 8) Fluent HTTP Request Builder + Immutability

Design a fluent HTTP Request builder with:

- required: `url` and `method`
- optional: headers, body, timeout (default: 30 seconds)

Add validation inside `build()` that throws an `IllegalStateException` if `url` or `method` is missing.

Explain why the resulting `HttpRequest` object should be made immutable.