package LectureNote.Methods;

import java.util.Scanner;

public class Example04 {

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        String studentName= "";
        int admitionNo = 0 ;

        for(int i = 1; i <= 20; i++ )
        {
            System.out.println("Enter user Name : ");
            studentName = scanner.nextLine();

            System.out.println("Enter admission Number : ");
            admitionNo = scanner.nextInt();
            scanner.nextLine();

            int value = admitionNo % 4;
            String house ="";

            switch (value){
                case 0 :
                    house = "ASOKA";
                    break;
                case 1 :
                    house = "PARAKRAMA";
                    break;
                case 2 :
                    house = "GAJABA";
                    break;
                case 3:
                    house = "MAHASEN";
                    break;
            }
            System.out.println("Student name : " + studentName);
            System.out.println("House Name   : " + house);
        }
    }
}
