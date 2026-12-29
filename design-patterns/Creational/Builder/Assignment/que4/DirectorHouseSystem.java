package Creational.Builder.Assignment.que4;


class House{
    private int walls;
    private String roof;
    private int floors;
    private boolean hasPool;
    private boolean hasGarage;

    House(HouseBuilder builder){
        this.walls = builder.walls;
        this.roof = builder.roof;
        this.floors = builder.floors;
        this.hasPool = builder.hasPool;
        this.hasGarage = builder.hasGarage;
    }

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
    int walls;
    String roof;
    int floors;
    boolean hasPool;
    boolean hasGarage;

    public HouseBuilder hasWalls(int walls){ this.walls = walls; return this; }
    public HouseBuilder hasRoof(String roof){ this.roof = roof; return this; }
    public HouseBuilder hasFloors(int floors){ this.floors = floors; return this; }
    public HouseBuilder hasGarage(){ this.hasPool = true; return this; }
    public HouseBuilder hasPool(){ this.hasGarage = true; return this; }

    public House build(){
        return new House(this);
    }
}

class ConstructorDirector{
    private HouseBuilder builder;
    public ConstructorDirector(HouseBuilder builder){
        this.builder = builder;
    }
    public House buildBasicHouse(){
        return builder.hasWalls(4).
                hasFloors(1).
                hasRoof("Suburban").
                build();
    }

    public House buildPremiumHouse(){
        return builder.hasWalls(4).
                hasRoof("Roman").
                hasFloors(3).
                hasGarage().
                hasPool().
                build();
    }
}

public class DirectorHouseSystem {
    public static void main(String[] args) {
        ConstructorDirector director = new ConstructorDirector(new HouseBuilder());
        House basic = director.buildBasicHouse();
        System.out.println(basic);

        House premium = director.buildPremiumHouse();
        System.out.println(premium);
    }
}
