package OOPPractice.abstractionExplaination;

public class TV extends RemoteControlledDevice{

    @Override
    public void turnOn() {
        System.out.println("TV is now ON.");
    }

    @Override
    public void turnOff() {
        System.out.println("TV is now OFF.");
    }

    @Override
    public void changingChanel(){
        int chanelNo = 20;
        System.out.println("goto channel ->> " + 20);
    }
}
