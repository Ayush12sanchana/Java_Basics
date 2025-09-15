package PracticalArrays;

import java.util.Scanner;

public class Session_01 {

    public static void main(String[] args)
    {
        int student_number = 5;
        int grade = 2;
        Scanner scanner = new Scanner(System.in);
        int[][] grades = new int[student_number][grade];
        System.out.println("Enter student grades");
        for(int i = 0; i < student_number; i++)
        {
            System.out.println("Student No " + (i) + ":");
            for(int y = 0; y < grade; y++)
            {
                System.out.println("Enter grades : ");
                grades[i][y] = scanner.nextInt();
            }
        }


        for(int i = 0; i < student_number; i++)
        {
            System.out.println("Student name" + (i) + ":");
            for(int y = 0; y < grade; y++)
            {
                System.out.println(grades[i][y]);

            }
        }
    }
}
