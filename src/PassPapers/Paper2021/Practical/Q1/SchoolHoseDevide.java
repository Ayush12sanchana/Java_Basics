package PassPapers.Paper2021.Practical.Q1;

import java.util.Scanner;

public class SchoolHoseDevide {
    public static void main(String[] args){
        Scanner scanner =new Scanner(System.in);
        int reminder;
        System.out.println("Enter Student Name");
        String username = scanner.nextLine();
        System.out.println("Enter Student Admission Number");
        int addNo = scanner.nextInt();
        scanner.nextLine();
        reminder = addNo % 4;
        if(reminder==0){
            System.out.println("House name is : Asoka");
        } else if (reminder==1) {
            System.out.println("House name is : Parakrama");
        }else if (reminder==2) {
            System.out.println("House name is : Gajaba");
        } else if (reminder==3) {
            System.out.println("House name is : Mahasen");
        }else{
            System.out.println("Invalid Input");
        }
    }
}
