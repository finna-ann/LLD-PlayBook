package Structural.Decorator.Examples;


interface Coffee{
    double cost();
    String description();
}

class SimpleCoffee implements Coffee{

    @Override
    public double cost(){
        return 15.0;
    }

    @Override
    public String description(){
        return "Black Coffee";
    }
}

abstract class CoffeeDecorator implements Coffee{
    protected Coffee decoratedCoffee;

    public CoffeeDecorator(Coffee coffee){
        this.decoratedCoffee = coffee;
    }

    @Override
    public double cost(){
        return decoratedCoffee.cost();
    }

    @Override
    public String description(){
        return decoratedCoffee.description();
    }
}

class MilkDecorator extends CoffeeDecorator{
    public MilkDecorator(Coffee coffee){
        super(coffee);
    }

    @Override
    public double cost(){
        return super.cost() + 2.0;
    }

    @Override
    public String description(){
        return super.description() + "Milk";
    }
}

class CreamDecorator extends CoffeeDecorator{
    public CreamDecorator(Coffee coffee){
        super(coffee);
    }

    @Override
    public double cost(){
        return super.cost() + 3.0;
    }

    @Override
    public String description(){
        return super.description() + "Cream";
    }
}

public class CoffeeSystem {
    static void main(String[] args) {
        Coffee coffee = new CreamDecorator(new MilkDecorator(new SimpleCoffee()));
        System.out.println(coffee.cost() + coffee.description());
    }
}
