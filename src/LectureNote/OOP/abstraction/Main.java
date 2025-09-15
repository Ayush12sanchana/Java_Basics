package LectureNote.OOP.abstraction;

public class Main {

    public static void main(String[] args) {
        // Creating objects of Circle and Rectangle
        Circle c1 = new Circle(10);
        Rectangle r1 = new Rectangle(10,20);
        double cArea = c1.calculateArea();
        double rArea = r1.calculateArea();

        // Printing areas
        System.out.println("Area of Circle: " + cArea);
        System.out.println("Area of Rectangle: " + rArea);
    }

}
