package LectureNote.UserInputs;

import java.util.Scanner;

public class UserInput {

    public static void main(String [] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your name :");
        String studentName = scanner.nextLine();

        System.out.println("My name is : " + studentName);




    }
}
