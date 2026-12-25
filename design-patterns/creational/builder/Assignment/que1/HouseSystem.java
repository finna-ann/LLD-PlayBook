package Creational.Builder.Assignment.que1;

class House{
    private int walls;
    private String roof;
    private int floors;
    private boolean hasPool;
    private boolean hasGarage;

    void setWalls(int walls) {this.walls = walls;}
    void setRoof(String roof) {this.roof = roof;}
    void setFloors(int floors) {this.floors = floors;}
    void setHasPool(boolean hasPool) {this.hasPool = hasPool;}
    void setHasGarage(boolean hasGarage) {this.hasGarage = hasGarage;}

    public String toString(){
        return
                """
               ===================================
                 Walls        : %d
                 Roof         : %s
                 Floors       : %d
                 Garage       : %s
                 Swimming Pool: %s
               ===================================""".formatted(
                        walls, roof, floors,
                        hasGarage ? "Yes" : "No",
                        hasPool   ? "Yes" : "No"
                );
    }
}

class HouseBuilder{
    private House house;
    public HouseBuilder(){
        this.house = new House();
    }
    public HouseBuilder buildWalls(int walls){ house.setWalls(walls); return this; }
    public HouseBuilder buildRoof(String roofStyle){house.setRoof(roofStyle); return this; }
    public HouseBuilder buildFloors(int floors){house.setFloors(floors); return this; }
    public HouseBuilder buildHasPool(){house.setHasPool(true); return this; }
    public HouseBuilder buildHasGarage(){house.setHasGarage(true); return this; }

    public House build(){
        House res = this.house;
        this.house = new House();
        return res;
    }
}

public class HouseSystem {
    public static void main(String[] args) {
        HouseBuilder hb = new HouseBuilder();
        House basic = hb.buildWalls(4).buildFloors(1).buildRoof("Suburban").build();
        System.out.println(basic);
        House premium = hb.buildWalls(4).buildFloors(3).buildRoof("italian").buildHasGarage().buildHasPool().build();
        System.out.println(premium);
    }
}
