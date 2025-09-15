package LectureNote.ReadUserInput;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter their name
        System.out.print("Enter your name: ");

        // Read the input provided by the user
        String name = scanner.nextLine();

        // Display a greeting message with the entered name
        System.out.println("Hello, " + name + "!");

        // Close the scanner
        scanner.close();
    }

}
