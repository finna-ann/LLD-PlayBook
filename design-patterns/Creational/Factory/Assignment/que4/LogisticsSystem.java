package Creational.Factory.Assignment.que4;

interface Transport{
    public void deliver();
}
abstract class Logistic{
    abstract public Transport createTransport();

    public void planDelivery(){
        Transport t = createTransport();
        t.deliver();
    }
}

class Truck implements Transport{
    public void deliver() {
        System.out.println("Truck delivery");
    }
}

class Ship implements Transport{
    public void deliver() {
        System.out.println("Ship delivery");
    }
}

class RoadLogistic extends Logistic{
    public Transport createTransport() {
        return new Truck();
    }
}

class SeaLogistic extends Logistic{
    public Transport createTransport() {
        return new Ship();
    }
}

class LogisticFactory{
    public static Logistic chooseTransport(String type){
        switch(type.toLowerCase()){
            case "road": return new RoadLogistic();
            case "ship": return new SeaLogistic();
            default: throw new AssertionError();
        }
    }
}


public class LogisticsSystem {
    public static void main(String[] args) {
        Logistic l1 = LogisticFactory.chooseTransport("road");
        l1.planDelivery();
    }
}
