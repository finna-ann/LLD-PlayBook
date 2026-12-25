package SOLID.v3_ISP;

interface Flyable{
    public void fly();
}

class Bird{
    private String species;
    private String color;
    private int size;
}

class FlappingFlyingBehavior extends Bird implements Flyable{
    public void fly(){
        System.out.println("Flapping Flying Behavior");
    }
}

class HoveringFlyingBehavior extends Bird implements Flyable{
    public void fly(){
        System.out.println("Hovering Flying Behavior");
    }
}

class Pigeon extends FlappingFlyingBehavior {
    private String species;
    private String color;
    private int size;

    public void eat(){
        System.out.println("Penguin eats");
    }
    FlappingFlyingBehavior flyingBehavior = new FlappingFlyingBehavior();
    public void fly(){
        flyingBehavior.fly();
    }


}

class Eagle extends HoveringFlyingBehavior{
    private String species;
    private String color;
    private int size;

    public void eat(){
        System.out.println("Eagle eats");
    }
    HoveringFlyingBehavior flyingBehavior = new HoveringFlyingBehavior();
    public void fly(){
        flyingBehavior.fly();
    }
}


public class BirdClass {
    public static void main(String[] args) {
        Pigeon p = new Pigeon();
        p.eat();
    }
}
