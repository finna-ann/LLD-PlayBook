## 3) SQL Query Builder

Design a `SQLQueryBuilder` that supports:

- `SELECT`
- `FROM`
- `WHERE`
- `ORDER BY`
- `LIMIT`

Rules:

- `SELECT` and `FROM` are mandatory; the rest are optional.
- Calling `WHERE` more than once should append conditions using `AND` rather than overwriting the previous condition.
- The `build()` method must throw an exception if `SELECT` or `FROM` has not been set.