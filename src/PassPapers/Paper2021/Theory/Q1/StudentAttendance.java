package PassPapers.Paper2021.Theory.Q1;

import java.util.Scanner;

public class StudentAttendance {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int c = 0;
        while(c<1200)
        {
            System.out.println("Enter admission no of student: ");
            int admissionNo= scanner.nextInt();

            System.out.println("Enter no of days attend : ");
            int noOfDays = scanner.nextInt();

            if(noOfDays == 200)
            {
                System.out.println("Admission No is : " + admissionNo);
            }
            c++;
        }
    }
}
