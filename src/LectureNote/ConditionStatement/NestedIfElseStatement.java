package LectureNote.ConditionStatement;

public class NestedIfElseStatement {

    public static void main(String[] args) {
        int x = 10;

        if(x>0){
            System.out.println("positive number");

            if(x % 2 == 0){
                System.out.println("Even number");
            }
            else{
                System.out.println("Odd number");
            }

        }
        else{
            System.out.println("negative number");
        }
    }
}
