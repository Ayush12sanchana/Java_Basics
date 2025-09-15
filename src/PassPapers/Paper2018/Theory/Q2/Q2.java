package PassPapers.Paper2018.Theory.Q2;

import java.util.Scanner;

public class Q2 {

    static int age =18;

    public static void main(String [] args){

        System.out.println(age);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter capital amount : ");
        double capitalAmount = scanner.nextDouble();

        System.out.println("Enter Annual Interest Rate : ");
        double annualInterestRate = scanner.nextDouble();

        System.out.println("Enter Number of years : ");
        double durationYears = scanner.nextDouble();

        double interestAmount = (capitalAmount * annualInterestRate * durationYears)/100;
        double totAmount = capitalAmount + interestAmount;

        System.out.println("Interest amount : " + interestAmount);
        System.out.println("Total amount : " + totAmount);


    }

}
