package SOLID.v2_LSP;


class Bird{
    private String species;
    private String color;
    private int size;
}

abstract class FlyableBird extends Bird{
    abstract void fly();
}

abstract class NonFlyableBird extends Bird{

}

class Pigeon extends FlyableBird {
    // Pigeon identity
    void fly(){
        System.out.println("Pigeon flies");
    }
}

class Penguin extends NonFlyableBird{
    // Penguin identity
}

public class BirdClass {
    public static void main(String[] args) {
        Bird bird = new Pigeon();
    }
}
