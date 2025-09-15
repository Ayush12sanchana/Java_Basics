package LectureNote.ConditionStatement.Badge2024;

import java.util.Scanner;

public class Test {
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);

        System.out.println("enter value");
        int num = scanner.nextInt();

        if(num > 0){
            System.out.println("positive number");
        } else if (num < 0) {
            System.out.println("Negative number");
        }else{

        }

    }
}
