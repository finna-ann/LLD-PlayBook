package Creational.Builder.Assignment.que5;

class Meal{
    private final String mainCourse;
    private final String sideDish;
    private final String drink;
    private final String dessert;

    Meal(MealBuilder builder){
        this.mainCourse = builder.mainCourse;
        this.sideDish = builder.sideDish;
        this.drink = builder.drink;
        this.dessert = builder.dessert;
    }

    public String toString() {
        return """
               ===================================
                 Main Course : %s
                 Side Dish   : %s
                 Drink       : %s
                 Dessert     : %s
               ===================================""".formatted(
                mainCourse, sideDish, drink, dessert
        );
    }
}

abstract class MealBuilder{
     String mainCourse;
     String sideDish;
     String drink;
     String dessert;

    abstract MealBuilder buildKidsMeal();
    abstract MealBuilder buildVeganMeal();

    public Meal build(){
        return new Meal(this);
    }
}

class FastFoodMealBuilder extends MealBuilder{
    public MealBuilder buildKidsMeal(){
        this.mainCourse = "Pizza";
        this.sideDish = "Cheese";
        this.drink = "Coke";
        this.dessert = "Brownies";
        return this;
    }
    public MealBuilder buildVeganMeal(){
        this.mainCourse = "Veg Burger";
        this.sideDish = "Caesar Salad";
        this.drink = "Fruit Juice";
        this.dessert = "Fruit Cup";
        return this;
    }
}

class FineDiningMealBuilder extends MealBuilder{
    public MealBuilder buildKidsMeal(){
        this.mainCourse = "Cheese Sandwiches";
        this.sideDish = "Nuggets";
        this.drink = "Chocolate Shake";
        this.dessert = "Chocolate Cake";
        return this;
    }
    public MealBuilder buildVeganMeal(){
        this.mainCourse = "Veg Ramen";
        this.sideDish = "Kim-bap";
        this.drink = "Fruit Soda";
        this.dessert = "Sorbet";
        return this;
    }
}

class MealDirector{
    private final MealBuilder builder;
    public MealDirector(MealBuilder builder){
        this.builder = builder;
    }
    public Meal kidsMeal(){
        return builder.buildKidsMeal().build();
    }
    public Meal veganMeal(){
        return builder.buildVeganMeal().build();
    }
}

public class MealSystem {
    public static void main(String[] args) {
        MealDirector md = new MealDirector(new FastFoodMealBuilder());
        Meal kidsMeal = md.kidsMeal();
        Meal veganMeal = md.veganMeal();
        System.out.println(kidsMeal);
        System.out.println(veganMeal);
    }
}
