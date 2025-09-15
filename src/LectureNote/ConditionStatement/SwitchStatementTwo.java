package LectureNote.ConditionStatement;

public class SwitchStatementTwo {

    public static void main(String[] args)
    {
        int userId = 20;
        switch (userId){
            case 1:
                System.out.println("student 1");
                break;
            case 5:
                System.out.println("student 5");
                break;
            case 10:
                System.out.println("student 10");
                break;
            default:
                System.out.println("this noi not valid");
                break;
        }
    }

}
