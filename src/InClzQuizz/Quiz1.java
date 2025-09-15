package InClzQuizz;

import java.util.Scanner;

public class Quiz1 {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        double balance = 100000.0;

        System.out.println("Input User Name");
        String userName = sc.nextLine();

        System.out.println("Bank Account Management System");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");
        System.out.print("Please enter your choice (1-4): ");
        int option =sc.nextInt();
        do{
            if(option == 1)
            {
                System.out.println("Enter Deposite Amount");
                double depAmount = sc.nextDouble();

                double totValue = balance + depAmount;
                System.out.println("Your Balance is------>> " + totValue);
            } else if (option == 2) {
                System.out.println("Enter withDraw Amount");
                double withAmount = sc.nextDouble();

                double totValue = balance + withAmount;
                System.out.println("Your Balance is------>> " + totValue);

            }


        }while (option!= 4);

    }
}