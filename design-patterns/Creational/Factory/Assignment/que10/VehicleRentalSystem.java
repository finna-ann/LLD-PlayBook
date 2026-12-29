package Creational.Factory.Assignment.que10;

interface Vehicle{
    void rent();
}

class Car implements Vehicle{
    public void rent() {
        System.out.println("Car rented");
    }
}

class Bike implements Vehicle{
    public void rent() {
        System.out.println("Bike rented");
    }
}

class Truck implements Vehicle{
    public void rent() {
        System.out.println("Truck rented");
    }
}

class UnsupportedVehicle extends RuntimeException{
    public UnsupportedVehicle(String type) {
        super(type+" is not available");
    }
}

class VehicleFactory {
    public static Vehicle getVehicle(String type){
        return switch (type.trim().toLowerCase()){
            case "car" -> new Car();
            case "bike" -> new Bike();
            case "truck" -> new Truck();
            default -> throw new UnsupportedVehicle(type);
        };
    }
}

public class VehicleRentalSystem {
    public static void main(String[] args) {

            Vehicle c1 = VehicleFactory.getVehicle("car");
            c1.rent();
        try {
            Vehicle c2 = VehicleFactory.getVehicle("helicopter");
            c2.rent();
        }catch (UnsupportedVehicle e){
            System.out.println(e.getMessage());
        }
    }
}
