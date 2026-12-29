package Creational.Factory.Examples;

interface Animal{
    void eat();
}

class Cat implements Animal{
    @Override
    public void eat() {
        System.out.println("Cat eating");
    }
}
class Dog implements Animal{
    @Override
    public void eat() {
        System.out.println("Dog eating");
    }
}

class AnimalFactory{
    public static Animal createAnimal(String name){
        switch (name){
            case "Cat":
                return new Cat();
            case "Dog":
                return new Dog();
                default:
                    throw new IllegalArgumentException("Invalid animal name");
        }
    }
}

public class AnimalSystem {
    public static void main(String[] args) {
        Animal cat = AnimalFactory.createAnimal("Cat");
    }
}
