What if there are some other implementations that are different , say Bird eat different food, so `eat()` is different for each Bird.

- Then if we were to implement the same, the logic would take up 2^n classes, causing a class explosion.
- There is no way to get a list of birds that can Fly or cannot Fly from just `Bird` class alone.
