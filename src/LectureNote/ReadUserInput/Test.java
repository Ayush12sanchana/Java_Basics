package LectureNote.ReadUserInput;

import java.util.Scanner;

public class Test {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter user Name  : ");
        String username = scanner.nextLine();

        System.out.println("Enter user age : ");
        int userAge = scanner.nextInt();

        System.out.println("Enter user weight");
        double weight = scanner.nextDouble();

        System.out.println("user name is ----->>>> " + username);
        System.out.println("user age is ----->>>> " + userAge);
        System.out.println("user weight is ----->>>> " + weight);
    }
}
