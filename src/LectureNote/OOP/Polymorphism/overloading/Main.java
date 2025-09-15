package LectureNote.OOP.Polymorphism.overloading;

public class Main {

    public static void main(String[] args) {
        Calculator calculator = new Calculator();


        // Calling different overloaded methods
        int sum1 = calculator.add(5, 10);
        int sum2 = calculator.add(5, 10, 15);
        double sum3 = calculator.add(2.5, 3.5);
        String concatenatedString = calculator.add("Hello", " World");

        // Printing results
        System.out.println("Sum 1: " + sum1);
        System.out.println("Sum 2: " + sum2);
        System.out.println("Sum 3: " + sum3);
        System.out.println("Concatenated String: " + concatenatedString);
    }

}
