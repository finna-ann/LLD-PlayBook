package Creational.Factory.Approach.StaticFactoryMethod;

interface Animal {}

class Dog implements Animal {}
class Cat implements Animal {}

public class AnimalFactory {
    public static Animal createAnimal(String animal){
        if(animal.equals("cat")){
            return new Cat();
        }
        if(animal.equals("dog")){
            return new Dog();
        }
        throw new IllegalArgumentException("Invalid animal");
    }
}
