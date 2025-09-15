package OOPPractice.abstractionExplaination;

public class RemoteControlTest {

    public static void main(String[] args) {
        // Create instances of TV and Fan
        RemoteControlledDevice myTV = new TV();

        // Use the devices
        myTV.turnOn();      // Prints: TV is now ON.
        myTV.displayStatus(); // Prints: The device is in use.
        myTV.changingChanel(); // Change Chanel

}
}
