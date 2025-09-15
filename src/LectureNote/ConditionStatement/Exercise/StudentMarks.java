package LectureNote.ConditionStatement.Exercise;

import java.util.Scanner;

public class StudentMarks {

    public static void main(String []args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the marks : ");
        int marks = scanner.nextInt();
        String grade = "";

        if(marks >= 75){
            grade = "A";
        }else if(marks >= 65){
            grade = "B";
        } else if(marks >= 55){
            grade = "C";
        } else if (marks >= 45) {
            grade = "S";
        } else {
            grade = "Fail";
        }
        System.out.println("Your grade is : " + grade);
        System.out.println("Your mark is : " + marks + "%");
    }
}
