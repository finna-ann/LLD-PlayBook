package Creational.Factory.Examples;

interface Character {
    void loggedIn();
}

interface CharacterFactory{
    Character createCharacter();
}

interface Type {
    Character getMembers();
}

class Paladin implements Character {
    @Override
    public void loggedIn() {
        System.out.println("Paladin is Present");
    }
}

class Cleric implements Character {
    @Override
    public void loggedIn() {
        System.out.println("Cleric is Present");
    }
}

class Witch implements Character {
    @Override
    public void loggedIn() {
        System.out.println("Witch is Present");
    }
}

class Rogue implements Character {
    @Override
    public void loggedIn() {
        System.out.println("Rogue is Present");
    }
}

class HeroesParty implements CharacterFactory {
    @Override
    public Character createCharacter() {
        switch ((int) (Math.round(Math.random()))) {
            case 0:
                return new Cleric();
                case 1:
                    return new Paladin();
                    default:
                        throw new IllegalArgumentException("Invalid Character");
        }
    }
}

class DemonClan implements CharacterFactory {
    @Override
    public Character createCharacter() {
        switch ((int) (Math.round(Math.random()))) {
            case 0:
                return new Rogue();
                case 1:
                    return new Witch();
                    default:
                    throw new IllegalArgumentException("Invalid Character");
        }
    }
}

class GuildFactory  {
    public static CharacterFactory createGuild(String type) {
        switch (type.toLowerCase()) {
            case "heroes":
                return new HeroesParty();
            case "demons" :
                return new DemonClan();
                default:
                    throw new IllegalArgumentException("Invalid Character");
        }
    }
}

public class AbstractFactoryRPG {
    public static void main(String[] args) {
        CharacterFactory guild = GuildFactory.createGuild("heroes");
        guild.createCharacter().loggedIn();
    }
}
