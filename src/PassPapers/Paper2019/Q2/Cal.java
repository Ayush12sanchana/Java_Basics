package PassPapers.Paper2019.Q2;

import java.util.Objects;
import java.util.Scanner;

public class Cal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String u_name = "";
        int age;

        while (!u_name.equals("Hi")){
            System.out.println("Enter user name");
            u_name = scanner.nextLine();
            if(!Objects.equals(u_name, "Hi")){
                System.out.println("Enter user age");
                age = scanner.nextInt();
                scanner.nextLine();
            }


        }

        /*int count =0;
        int inputNumber=0;
        int max=0;
        int min=10000000;
        double avg=0.0;
        int sum = 0;
        do{
            System.out.println("Enter Integer number (enter 0 to stop the process)");
            inputNumber = scanner.nextInt();
            sum = sum + inputNumber;
            if(inputNumber > max){
                max = inputNumber;
            }
            if(inputNumber > 0){
                if(inputNumber < min){
                    min = inputNumber;
                }
            }
            count ++;
        }while (inputNumber != 0);
        avg = (double) sum /count;
        System.out.println("Sum ----- >>>>> " + sum);
        System.out.println("Avg ----- >>>>> " + avg);
        System.out.println("Max ----- >>>>> " + max);
        System.out.println("Min ----- >>>>> " + min);*/
    }
}
