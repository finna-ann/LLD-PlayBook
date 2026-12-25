Our class `Bird-v3` violates DIP , as 2 classes are directly dependent on each other.

Therefore, we modify our class to `Bird-v4` which adheres DIP —

- Instead of directly depending on each other (`Eagle`and`HoveringBehavior`), let us introduce an interface in between them.