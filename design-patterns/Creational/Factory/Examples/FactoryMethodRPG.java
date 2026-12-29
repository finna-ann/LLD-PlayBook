package Creational.Factory.Examples;

interface Party {
    void member();
}

interface PartyFactory{
    Party getMember();
}

class Mage implements Party {
    @Override
    public void member() {
        System.out.println("Mage is member");
    }
}

class Knight implements Party {
    @Override
    public void member() {
        System.out.println("Knight is member");
    }
}

class MageFactory implements PartyFactory {
    @Override
    public Party getMember() {
        return new Mage();
    }
}

class KnightFactory implements PartyFactory {
    @Override
    public Party getMember() {
        return new Knight();
    }
}

public class FactoryMethodRPG {
    public static void main(String[] args) {
        Party knight = new KnightFactory().getMember();
    }
}
