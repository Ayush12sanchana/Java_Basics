package LectureNote.OOP.encapsulation.Assignment;

public class Car {
    private String make;
    private String model;
    private int  year;
    private double milage;
    public Car(){
    }
    public Car(String make, String model, int year, double milage) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.milage = milage;}
    public String getMake() {
        return make;}

    public void setMake(String make) {
        this.make = make;}

    public String getModel() {
        return model;}

    public void setModel(String model) {
        this.model = model;}

    public int getYear() {
        return year;}

    public void setYear(int year) {
        if (year > 1900)
            this.year = year;}

    public double getMilage() {
        return milage;}

    public void setMilage(double milage) {
        if(milage > 0)
            this.milage = milage;}
}
