package Creational.Factory.Approach.FactoryMethod;

interface Character{
    void attack();
    void defend();
}

class Warrior implements Character{
    @Override
    public void attack() {
        System.out.println("Warrior attacks with a sword!");
    }
    @Override
    public void defend() {
        System.out.println("Warrior defends with a shield!");
    }
}


class Wizard implements Character {
    @Override
    public void attack() {
        System.out.println("Wizard attacks with magic!");
    }
    @Override
    public void defend() {
        System.out.println("Wizard defends with a spell!");
    }
}

class Archer implements Character {
    @Override
    public void attack() {
        System.out.println("Archer attacks with a bow!");
    }
    @Override
    public void defend() {
        System.out.println("Archer defends with a dodge!");
    }
}

// new character
class Ninja implements Character{
    @Override
    public void attack() {
        System.out.println("Ninja attacks with a katana!");
    }
    @Override
    public void defend() {
        System.out.println("Ninja defends with an escape!");
    }
}

abstract class CharacterFactory{
    abstract Character createCharacter();
}

class WarriorFactory extends CharacterFactory{
    Character createCharacter(){
        return new Warrior();
    }
}

class WizardFactory extends CharacterFactory{
    Character createCharacter(){
        return new Wizard();
    }
}

class ArcherFactory extends CharacterFactory{
    Character createCharacter(){
        return new Archer();
    }
}

// new Factory
class NinjaFactory extends CharacterFactory{
    Character createCharacter(){
        return new Ninja();
    }
}

public class FactoryMethodClass {
    public static void main(String[] args) {
        CharacterFactory characterFactory = new WarriorFactory();
        Character character = characterFactory.createCharacter();
        character.attack();
        character.defend();

    }
}
