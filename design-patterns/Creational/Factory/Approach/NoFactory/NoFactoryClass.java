package Creational.Factory.Approach.NoFactory;

abstract class Character{
    abstract void attack();
    abstract void defend();
}

class Warrior extends Character{
    @Override
    public void attack() {
        System.out.println("Warrior attacks with a sword!");
    }
    @Override
    public void defend() {
        System.out.println("Warrior defends with a shield!");
    }
}

class Wizard extends Character{
    @Override
    public void attack() {
        System.out.println("Wizard attacks with magic!");
    }
    @Override
    public void defend() {
        System.out.println("Wizard defends with a spell!");
    }
}

class Archer extends Character{
    @Override
    public void attack() {
        System.out.println("Archer attacks with a bow!");
    }
    @Override
    public void defend() {
        System.out.println("Archer defends with a dodge!");
    }
}

public class NoFactoryClass {
    public static void main(String[] args) {
        // Create a Warrior character
        Character warrior = new Warrior();
        warrior.attack();
        warrior.defend();

        // Create a Wizard character
        Character wizard = new Wizard();
        wizard.attack();
        wizard.defend();

        // Create an Archer character
        Character archer = new Archer();
        archer.attack();
        archer.defend();

        // do something with the characters ...
    }

}
