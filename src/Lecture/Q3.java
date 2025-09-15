package Lecture;

import java.util.Scanner;

public class Q3 {

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter value ?");
        int val = scanner.nextInt();

        if(val % 2 == 0)
        {
            System.out.println("number is even");
        }
        else {
            System.out.println("num is odd");
        }
    }
}
