package LectureNote.ConditionStatement.Exercise.Exercise05;

import java.util.Scanner;

public class SwitchForStudentMarks {

    public static void main(String [] args) {
        Scanner scanner= new Scanner(System.in);

        System.out.println("Enter student Marks");
        int stMarks = scanner.nextInt();

        String Grade = "";
        switch (stMarks/5) {
            case 15: case 16: case 17: case 18: case 19: case 20:
                    Grade = "A";
                    break;
            case 14: case 13:
                Grade = "B";
                break;
            case 12: case 11:
                Grade = "C";
                break;
            case 10: case 9:
                Grade = "S";
                break;
            default:
                Grade = "Fail";
                break;
        }
        System.out.println("Student Name ---->>> " + stMarks);
        System.out.println("Student Grade ---->>> " + Grade);
    }
}
