## 7) Fluent Person Builder

Implement a fluent `Person` builder that allows the following chaining syntax:

`Person p = new PersonBuilder().setName("John").setAge(21).setCity("Pune").build();`

Explain:

- why each setter must return `this` instead of `void`
- what the `build()` method returns