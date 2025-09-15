package Lecture;

import java.util.Scanner;

public class Q4 {

    public static void main(String [] args)
    {
        Scanner scanner = new Scanner(System.in);
        double radius;
        double area;

        System.out.println("Enter raius ofa circle ?");
        radius = scanner.nextDouble();

        area = Math.PI * radius * radius;
        System.out.println(area);
    }
}
