package Creational.Factory.Approach.SimpleFactory;

interface Character{
    void attack();
    void defend();
}

class Warrior implements Character {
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

class CharacterFactory{
    public static Character createCharacter(String type){
        return switch (type.toLowerCase()) {
            case "wizard" -> new Wizard();
            case "archer" -> new Archer();
            case "warrior" -> new Warrior();
            default -> throw new IllegalArgumentException("Invalid type");
        };
    }
}

public class SimpleFactoryClass {
    public static void main(String[] args) {
        Character character = CharacterFactory.createCharacter("wizard");
        character.attack();
        character.defend();

    }
}
