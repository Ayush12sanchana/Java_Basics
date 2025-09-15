package Lecture;

import java.util.Scanner;

public class PP2021 {

    public static void main(String []srgs)
    {
        Scanner scanner = new Scanner(System.in);
        int c = 0;
        while (c < 1200)
        {
            System.out.println("Admission no of student ?");
            int adNo = scanner.nextInt();

            System.out.println("No of days ?");
            int noDays = scanner.nextInt();

            if(noDays >= 200)
            {
                System.out.println(adNo);
            }
            c = c + 1 ;
        }
    }


}
