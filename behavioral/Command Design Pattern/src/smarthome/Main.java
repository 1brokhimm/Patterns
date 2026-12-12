package smarthome;

public class Main {

    public static void main(String[] args) {

        Light light = new Light();
        AirConditioner airConditioner = new AirConditioner();
        
        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);

        Command acOn = new AirConditionerOnCommand(airConditioner);
        Command acOff = new AirConditionerOffCommand(airConditioner);


        RemoteControl remote = new RemoteControl();


        System.out.println("1. Turning ON the light:");
        remote.setCommand(lightOn);
        remote.pressButton();


        System.out.println("\n2. Turning OFF the light:");
        remote.setCommand(lightOff);
        remote.pressButton();


        System.out.println("\n3. Turning ON the air conditioner:");
        remote.setCommand(acOn);
        remote.pressButton();

        System.out.println("\n4. Turning OFF the air conditioner:");
        remote.setCommand(acOff);
        remote.pressButton();
    }
}