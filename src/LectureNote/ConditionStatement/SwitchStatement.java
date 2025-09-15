package LectureNote.ConditionStatement;

public class SwitchStatement {


    public static void main(String [] args){

        String studentNames ="Lakshan";

        int age= 0;
        String Grade = "";
        switch (studentNames){
            case "Theekshana" :
                Grade = "B";
                age = 25;
                break;
            case "Lakshan":
                Grade = "A";
                age  = 23;
                break;
            case "Dasiru":
                age = 30;
                Grade = "C";
                break;
            case "Asma":
                age = 28;
                Grade = "B";
        }
        System.out.println("Student Name ---->>> " +studentNames);
        System.out.println("Student Age ---->>> " +age);
        System.out.println("Student Grade ---->>> " +Grade);
    }

















    /*public static void main(String[] args) {
        int x = 10;

        // switch-case statement
        switch (x) {
            case 1:
                System.out.println("x is 1");
                break;
            case 5:
                System.out.println("x is 5");
                break;
            case 10:
                System.out.println("x is 10");
                break;
            default:
                System.out.println("x is neither 1 nor 5 nor 10");
        }
    }*/
}
