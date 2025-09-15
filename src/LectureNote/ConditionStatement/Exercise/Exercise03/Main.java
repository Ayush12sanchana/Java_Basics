package LectureNote.ConditionStatement.Exercise.Exercise03;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();


        if (age >= 18) {
            System.out.println("You are an adult.");

            if (age >= 21) {
                System.out.println("You are eligible to vote and drink alcohol.");
            } else {
                System.out.println("You are eligible to vote, but not drink alcohol.");
            }
        } else {
            System.out.println("You are a minor.");

            if (age >= 16) {
                System.out.println("You are eligible to apply for a driving license.");
            } else {
                System.out.println("You are not eligible to apply for a driving license yet.");
            }
        }

        scanner.close();
    }
}

