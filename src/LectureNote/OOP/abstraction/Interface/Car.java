package LectureNote.OOP.abstraction.Interface;

public class Car extends Vehicle implements VehicleFeatures{
    Car(String brand) {
        super(brand);
    }
    @Override
    void fuelType() {
        System.out.println("No Fuel | EV");
    }
    @Override
    public void start() {
        System.out.println("Car Start with a KEY");
    }
    @Override
    public void stop() {
        System.out.println("Car Stop with a BTN");
    }
}
