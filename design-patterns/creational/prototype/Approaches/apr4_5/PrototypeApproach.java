package Creational.Prototype.Approaches.apr4_5;

import java.util.*;

abstract class Bird{
    String name;
    String color;
    abstract Bird copy();

    public String toString() {
        return "{" +
                "name='" + this.name + '\'' +
                ", color='" + this.color + '\'' +
                '}';
    }
}

class Pigeon extends Bird{
    Bird copy(){
        Pigeon p = new Pigeon();
        p.name = this.name;
        p.color = this.color;
        System.out.print(p.toString());
        return p;
    }
}

class BirdRegistry{
    Map<String,Bird> birds = new HashMap<>();
    void registerBird(String name, Bird obj){
        birds.put(name,obj);
    }
    Bird getCopy(String name){
        return birds.get(name).copy();
    }
}

public class PrototypeApproach {
    public static void main(String[] args) {
        BirdRegistry r1 = new BirdRegistry();
        r1.registerBird("Empty Pigeon", new Pigeon());
        Pigeon ip = new Pigeon();
        ip.name = "Pidgey";
        ip.color = "white";
        r1.registerBird("Pidgey",ip);
        r1.getCopy("Pidgey");
    }
}
