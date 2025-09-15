package JavaSessionThree;

import java.util.Scanner;

public class Student {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int option = 0;
        int num1 =0 ;
        int num2 =0;

        do {
            System.out.println("Options");
            System.out.println("--------------------");
            System.out.println("1 -- ADD");
            System.out.println("2 -- SUB");
            System.out.println("3 -- DEV");
            System.out.println("4 -- MUL");
            System.out.println("5 -- Exit");
            System.out.println("--------------------");
            option = sc.nextInt();

            switch (option){
                case 1 :
                    System.out.println("Enter first value : ");
                    num1 = sc.nextInt();
                    System.out.println("Enter second value :");
                    num2 = sc.nextInt();

                    add(num1,num2);
                    break;
                case 2 :
                    num1 = sc.nextInt();
                    System.out.println("Enter second value :");
                    num2 = sc.nextInt();
                    sub(num1,num2);
                    break;
                case 3 :
                    num1 = sc.nextInt();
                    System.out.println("Enter second value :");
                    num2 = sc.nextInt();
                    dev(num1,num2);
                    break;
                case 4 :
                    num1 = sc.nextInt();
                    System.out.println("Enter second value :");
                    num2 = sc.nextInt();
                    mul(num1,num2);
                    break;
            }

        }while (option != 5);
    }

    public static void add(int a, int b){
        int results = a + b;
        System.out.println("Results ------- >> " + results);
    }

    public static void sub(int a, int b){
        int results = a - b;
        System.out.println("Results ------- >> " + results);
    }

    public static void dev(int a, int b){
        int results = a / b;
        System.out.println("Results ------- >> " + results);
    }

    public static void mul(int a, int b){
        int results = a * b;
        System.out.println("Results ------- >> " + results);
    }


}
