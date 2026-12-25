You have a Simple Factory that creates `DatabaseConnection` objects (MySQl, MongoDB , PostgreSQL).

The Factory currently uses a long if-else chain. Refactor it using `Map<String, Supplier<DatabaseConnection>>` to eliminate the chain. 

Explain : why is it still considered Simple Factory and not Factory Method even after the refactor?