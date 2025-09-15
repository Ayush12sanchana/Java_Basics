package PaperDiscussion.Theory2020.Q4;

import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {

        int count = 0;
        int number = 2;

        int sum = 0;
        while(count < 100){
            boolean prime = true;
            for(int i = 2; i < number; i++){
                if(number%i==0){
                    prime = false;
                    break;
                }
            }
            if(prime == true){
                sum = sum + number;
                count++;
            }
            number++;

        }
        System.out.println("Sum Of primt Numbers : " + sum);
    }
}
