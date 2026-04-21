package Creational.Builder.Assignment.que2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Pizza {
    private final String name;
    private final double size;
    private final String crustType;
    private final String Cheese;
    private final List<String> toppings;
    private final boolean extraSauce;

    Pizza(PizzaBuilder builder) {
        this.name = builder.name;
        this.size = builder.size;
        this.crustType = builder.crustType;
        this.Cheese = builder.Cheese;
        this.toppings = builder.toppings;
        this.extraSauce = builder.extraSauce;
    }

    public String toString() {
        return """
                ===================================
                  Name       : %s
                  Size       : %s
                  Crust      : %s
                  Cheese     : %s
                  Toppings   : %s
                  Extra Sauce: %s
                ===================================""".formatted(
                        name,
                size,
                crustType,
                Cheese != null ? Cheese : "None",
                toppings.isEmpty() ? "None" : toppings,
                extraSauce ? "Yes" : "No"
        );
    }
}

class PizzaBuilder{
    String name;
     double size;
     String crustType;
    String Cheese = null;
    List<String> toppings = new ArrayList<>();
    boolean extraSauce = false;

    public PizzaBuilder(String name, double size, String crustType) {
        this.name = name;
        this.size = size;
        this.crustType = crustType;
    }
    public PizzaBuilder addCheese(String cheese) {
        this.Cheese = cheese;
        return this;
    }
    public PizzaBuilder addToppings(String... toppings) {
        Collections.addAll(this.toppings, toppings);
        return this;
    }
    public PizzaBuilder addExtraSauce() {
        this.extraSauce = true;
        return this;
    }

    public Pizza createPizza() {
        return new Pizza(this);
    }

}

public class PizzaSystem {
        public static void main(String[] args) {
            PizzaBuilder p1 = new PizzaBuilder("Margherita",10, "Baked");
            System.out.println(p1.createPizza());

            PizzaBuilder p2 = new PizzaBuilder("Corn Cheese",17.5, "Handmade").addCheese("Mozzarella").addToppings("Oregano","Chilli").addExtraSauce();
            System.out.println(p2.createPizza());
        }
}

