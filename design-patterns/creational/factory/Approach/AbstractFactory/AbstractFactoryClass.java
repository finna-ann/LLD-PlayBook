package Creational.Factory.Approach.AbstractFactory;


interface Warrior {
    void attack();
    void defend();
}

interface Mage{
    void attack();
    void defend();
}

interface Sharphshooter{
    void attack();
    void defend();
}

class HolyKnight implements Warrior {
    @Override
    public void attack() {
        System.out.println("Knight attacks with a sword!");
    }
    @Override
    public void defend() {System.out.println("Knight defends with a shield!");}
}

class HolyWizard implements Mage{
    @Override
    public void attack() {System.out.println("Wizard attacks with magic!");}
    @Override
    public void defend() {System.out.println("Wizard defends with a spell!");}
}

class HolyArcher implements Sharphshooter{
    @Override
    public void attack() {
        System.out.println("Archer attacks with a bow!");
    }
    @Override
    public void defend() {
        System.out.println("Archer defends with a dodge!");
    }
}

class ShadowAssassin implements Warrior {
    @Override
    public void attack() {
        System.out.println("Assassin strikes in silence!");
    }
    @Override
    public void defend() {
        System.out.println("Assassin defends by escaping");
    }

}

class ShadowWitch implements Mage {
    @Override
    public void attack() {System.out.println("Witch spills her curse!");}
    @Override
    public void defend() {System.out.println("Wizard transforms and escapes!");}
}

class ShadowCloak implements Sharphshooter {
    @Override
    public void attack() {
        System.out.println("Shadow Cloak spreads his pestilence! ");
    }
    @Override
    public void defend() {
        System.out.println("Shadow Cloak melts into darkness! ");
    }
}

interface CharacterFactory{
     Warrior createWarrior();
     Mage createMage();
     Sharphshooter createSharphshooter();
}

class HeroesGuild implements CharacterFactory{
    @Override
    public Warrior createWarrior() {return new HolyKnight();}
    @Override
    public Mage createMage() {return new HolyWizard();}
    @Override
    public Sharphshooter createSharphshooter() {return new HolyArcher();}
}

class ShadowOrder implements CharacterFactory{
    @Override
    public Warrior createWarrior() {return new ShadowAssassin();}
    @Override
    public Mage createMage() {return new ShadowWitch();}
    @Override
    public Sharphshooter createSharphshooter() {return new ShadowCloak();}
}

class Party{
    private final Warrior warrior;
    private final Mage mage;
    private final Sharphshooter sharphshooter;
    public Party(CharacterFactory characterFactory){
        this.warrior = characterFactory.createWarrior();
        this.mage = characterFactory.createMage();
        this.sharphshooter = characterFactory.createSharphshooter();
    }
    public void buildParty(){
        warrior.attack();
        mage.attack();
        sharphshooter.defend();
    }
}

class PartyFactory{
    public static CharacterFactory getFactory(String type){
        return switch (type.toLowerCase()) {
            case "hero" -> new HeroesGuild();
            case "shadow" -> new ShadowOrder();
            default -> throw new IllegalArgumentException("Invalid type");
        };
    }
}

public class AbstractFactoryClass {
    public static void main(String[] args) {
        CharacterFactory p1 = PartyFactory.getFactory("hero");
        Party party = new Party(p1);
        party.buildParty();
    }
}
