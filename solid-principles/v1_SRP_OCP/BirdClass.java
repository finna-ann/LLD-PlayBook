package SOLID.v1_SRP_OCP;

abstract class Fly {
    abstract void fly();
}


abstract class Bird extends Fly{
    private String species;
    private String color;
    private int size;
    abstract void fly();

}

class Pigeon extends Bird{
    void fly(){
        System.out.println("Pigeon flies");
    }
}

public class BirdClass {
    public static void main(String[] args) {
        Pigeon p = new Pigeon();
        p.fly();
    }
}
