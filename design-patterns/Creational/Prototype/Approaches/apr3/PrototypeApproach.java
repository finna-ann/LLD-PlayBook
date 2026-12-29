package Creational.Prototype.Approaches.apr3;

import java.util.List;

class Bird{
    String species;
    String color;

}

class Pigeon extends Bird{

}

class Eagle extends Bird{

}

class BirdSanctury{
    List<Bird> reproduce(List<Bird> parents){
        List<Bird> children = null;
        for(Bird parent : parents){
            Bird child = new Bird();
            child.species = parent.species;
            child.color = parent.color;
            children.add(child);
        }
        return children; // generalized approach - we don't know what species parents and child are.
    }
}

public class PrototypeApproach {
}
