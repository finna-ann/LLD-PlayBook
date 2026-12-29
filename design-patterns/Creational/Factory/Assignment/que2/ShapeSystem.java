package Creational.Factory.Assignment.que2;

interface Shape{
    void draw();
}

class Circle implements Shape{
    private String color;
    public Circle(String color) {
        this.color = color;
    }
    public void draw() {
        System.out.println("This circle is of color:"+color);
    }
}

class Rectangle implements Shape{
    private String color;
    public Rectangle(String color) {
        this.color = color;
    }
    public void draw() {
        System.out.println("This rectangle is of color:"+color);
    }
}

class ShapeFactory{
    public static Shape createShape(String shape,String color){
        switch (shape.toLowerCase()){
            case "circle":  return new Circle(color);
            case "rectangle":  return new Rectangle(color);
            default: throw new RuntimeException("Invalid shape");
        }
    }
}

public class ShapeSystem {
    public static void main(String[] args) {
        Shape sf = ShapeFactory.createShape("Circle","Red");
        sf.draw();
    }
}
