package LectureNote.OOP.abstraction.Interface;

abstract class Vehicle {
    String brand;

    Vehicle(String brand){
        this.brand = brand;
    }
     abstract void fuelType();

     void displayBrand(){
         System.out.println("Brand: " + brand);
     }
}
