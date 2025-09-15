package LectureNote.ConditionStatement.Exercise.Exercise04;

import java.util.Scanner;

public class StudentMarksSwitch {

    public static void main (String [] args) {
        Scanner scanner = new Scanner(System.in);
        String grade = "";
        int marks = 0;

        System.out.println("Enter your marks : ");
        marks = scanner.nextInt();
        Boolean a= true;

        int gRange = marks/10;

        switch (gRange){
            case 9:
                grade = "A";
                break;
            case 8:
                grade = "B";
                break;
            case 7:
                grade = "C";
                break;
            case 6:
                grade = "S";
                break;
            default:
                grade = "F";
        }
        System.out.println("Grade is " + grade);


    }
}
