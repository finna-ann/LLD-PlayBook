package SOLID.v0;

class Bird{
    private String species;
    private String color;
    private int size;

    void fly(){
        System.out.println("Bird fly");
    }
    void eat(){
        System.out.println("Bird eat");
    }

}

public class BirdClass {
    public static void main(String[] args) {
        Bird bird = new Bird();
        bird.fly();
    }
}
