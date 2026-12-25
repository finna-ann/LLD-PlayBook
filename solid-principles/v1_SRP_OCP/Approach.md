Our class `Bird-v0` violates both SRP and OCP , as adding new bird without changing the class’s implementation is nearly impossible right now .

Therefore, we modify our class to `Bird-v1` which adheres SRP and OCP —

- the abstract class `Fly` leaves the implementation of behaviors and attributes to its subclasses , while still holding a single responsibility. [SRP]
- If we have to extend to a new bird , (say, Eagle) , it can easily be done so by extending class `Fly` to class `Eagle` and defining the implementation in `Eagle` class. [OCP]