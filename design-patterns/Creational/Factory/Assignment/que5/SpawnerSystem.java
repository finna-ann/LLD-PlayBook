package Creational.Factory.Assignment.que5;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

interface Enemy{
    void attack();
}

interface EnemySpawner{
    Enemy spawner();
}

class Goblin implements Enemy{
    public void attack(){
        System.out.println("Goblin attacks!");
    }
}

class Skeleton implements Enemy{
    public void attack(){
        System.out.println("Skeleton attacks!");
    }
}

class ForestSpawner implements EnemySpawner{
    public Enemy spawner(){
        return new Goblin();
    }
}

class DungeonSpawner implements EnemySpawner{
    public Enemy spawner(){
        return new Skeleton();
    }
}

class RandomSpawner implements EnemySpawner {

    private static List<EnemySpawner> enemyPool = new ArrayList<>(List.of(
            new ForestSpawner(),
            new DungeonSpawner()
    ));

    @Override
    public Enemy spawner() {
        Random random = new Random();
        return enemyPool.get(random.nextInt(enemyPool.size())).spawner();
    }
}

class SpawnerFactory {
    public static EnemySpawner getSpawner() {
        return new RandomSpawner();
    }
    public static EnemySpawner getSpawner(String type) {
        return switch (type.toLowerCase()) {
            case "forest" -> new ForestSpawner();
            case "dungeon" -> new DungeonSpawner();
            case "random" -> new RandomSpawner();
            default -> throw new IllegalArgumentException("Unknown type: " + type);
        };
    }
}

public class SpawnerSystem {
    public static void main(String[] args) {
        EnemySpawner spawn = SpawnerFactory.getSpawner();
        spawn.spawner().attack();
    }
}
