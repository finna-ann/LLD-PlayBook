package Creational.Factory.Assignment.que7;


interface Button{
    void render();
}

interface Checkbox{
    void render();
}

interface UIFactory{
    Button createButton();
    Checkbox createCheckbox();
}

class LightButton implements Button{
    public void render() {
        System.out.println("LightButton");
    }
}

class DarkButton implements Button{
    public void render() {
        System.out.println("DarkButton");
    }
}

class LightCheckbox implements Checkbox{
    public void render() {
        System.out.println("LightCheckbox");
    }
}

class DarkCheckbox implements Checkbox{
    public void render() {
        System.out.println("DarkCheckbox");
    }
}

class LightFactory implements UIFactory{
    public Button createButton(){
        return new LightButton();
    }
    public Checkbox createCheckbox(){
        return new LightCheckbox();
    }
}

class DarkFactory implements UIFactory{
    public Button createButton(){
        return new DarkButton();
    }
    public Checkbox createCheckbox(){
        return new DarkCheckbox();
    }
}

class Application{
    private final Button button;
    private final Checkbox checkbox;
    public Application(UIFactory factory){
        this.button = factory.createButton();
        this.checkbox = factory.createCheckbox();
    }
    public void buildUI(){
        button.render();
        checkbox.render();
    }

}

public class UIToolkit {
    public static UIFactory getFactory(String theme){
        return switch (theme.toLowerCase()) {
            case "light" -> new LightFactory();
            case "dark" -> new DarkFactory();
            default -> throw new IllegalArgumentException("Unknown UI theme: " + theme);
        };
    }
    public static void main(String[] args) {
        UIFactory factory = getFactory("light");
        Application app = new Application(factory);
        app.buildUI();
    }
}
