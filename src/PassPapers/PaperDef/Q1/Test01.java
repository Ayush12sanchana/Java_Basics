package PassPapers.PaperDef.Q1;

import java.util.Scanner;

public class Test01 {

    public static void main(String[] args)
    {
        Scanner scanner =new Scanner(System.in);
        System.out.println("Enter Student Count ? ");
        int numberOfStudent = scanner.nextInt();
        int studentCount = 1;
        while (studentCount <= numberOfStudent)
        {
            System.out.println("Enter Student Name : ");
            String name = scanner.nextLine();
            System.out.println("Enter Student State (Present/Absent)");
            String state = scanner.nextLine();

            if(state.equals("Present"))
            {
                System.out.println("Student State ---> " + state);
            }else if(state.equals("Absent"))
            {
                System.out.println("Student State ---> " + state);
            }
            else {
                System.out.println("Error ---> invalid state");
            }
            studentCount++;
        }
    }
}
