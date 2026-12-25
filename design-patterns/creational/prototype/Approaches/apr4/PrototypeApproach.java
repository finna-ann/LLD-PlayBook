package Creational.Prototype.Approaches.apr4;

import java.util.List;

abstract class Bird{
    String species;
    String color;
    abstract Bird copy();
}

class Pigeon extends Bird{
    String species;
    String color;
    Bird copy(){
        Pigeon p = new Pigeon();
        p.species = this.species;
        p.color = this.color;
        return p;
    }
}

class Eagle extends Bird{
    String species;
    String color;
    Bird copy(){
        Eagle e = new Eagle();
        e.species = this.species;
        e.color = this.color;
        return e;
    }
}

class BirdSanctury{
    List<Bird> reproduce(List<Bird> parents){
        List<Bird> children = null;
        for(Bird b : parents){
            children.add(b.copy());
        }
        return children;
    }
}

public class PrototypeApproach {
}
