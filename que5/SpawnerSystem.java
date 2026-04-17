package Creational.Factory.que5;

interface Enemy{
    public void attack();
}

interface EnemySpawner{
    public Enemy spawner();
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

class RandomSpawner{
    public static Enemy spawnEnemy(){
        EnemySpawner forestSpawner = new ForestSpawner();
        EnemySpawner dungeonSpawner = new DungeonSpawner();
        double randNum = Math.random();
        Enemy enemy;
        enemy = randNum>0.5 ? forestSpawner.spawner() : dungeonSpawner.spawner();
        return enemy;
    }
}


public class SpawnerSystem {
    public static void main(String[] args) {
        Enemy e1 = RandomSpawner.spawnEnemy();
        e1.attack();
    }
}
