package Behavioral.Command.Examples;

interface Command{
    void execute();
}

class TV{
    void turnOn(){
        System.out.println("TV turned on");
    }

    void turnOff(){
        System.out.println("TV turned off");
    }
}

class TurnOnTVCommand implements Command{
    private final TV tv;

    public TurnOnTVCommand(TV tv){
        this.tv = tv;
    }

    @Override
    public void execute(){
        tv.turnOn();
    }
}

class TurnOffTVCommand implements Command{
    private final TV tv;

    public TurnOffTVCommand(TV tv){
        this.tv = tv;
    }

    @Override
    public void execute(){
        tv.turnOff();
    }
}

class Remote{
    private Command powerButton;
    private Command onCommand;
    private Command offCommand;
    public boolean isOn = false;

    public Remote(Command onCommand, Command offCommand){
        this.onCommand =onCommand;
        this.offCommand = offCommand;
        this.powerButton = onCommand;
    }

    public void pressPowerButton(){
        powerButton.execute();
        isOn = !isOn;
        powerButton = isOn ? offCommand : onCommand;
    }

}


public class TVSystem {
    static void main(String[] args) {
        TV tv = new TV();
        Remote remote = new Remote(new TurnOnTVCommand(tv), new TurnOffTVCommand(tv));
        remote.pressPowerButton();
    }
}
