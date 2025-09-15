package OOPPractice.abstractionExplaination;

public abstract class RemoteControlledDevice {

    // Abstract method to turn the device on
    public abstract void turnOn();

    // Abstract method to turn the device off
    public abstract void turnOff();

    public abstract void changingChanel();

    // Common method to display device status
    public void displayStatus() {
        System.out.println("The device is in use.");
    }

}
