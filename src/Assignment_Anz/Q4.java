package Assignment_Anz;

import java.util.Scanner;

public class Q4 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String st_name;
        String st_gender;
        int st_ID;
        int house_number;

        System.out.println("Enter Student Name");
        st_name = sc.nextLine();

        System.out.println("Enter Student ID");
        st_ID = sc.nextInt();

        System.out.println("Enter Student Gender");
        st_gender = sc.nextLine();
        sc.nextLine();

        house_number = st_ID % 4;

        if(house_number == 0){
            System.out.println("House is ----->>>> Grey" );
        }
        else if(house_number == 1){
            System.out.println("House is ----->>>> Sly" );
        }
        else if(house_number == 2){
            System.out.println("House is ----->>>> Reven" );
        }
        else{
            System.out.println("House is ----->>>> Huff" );
        }

        if(st_gender.equals("Male")){
            System.out.println("Student Floor ----->>> Floor1 ");
        }
        else {
            System.out.println("Student Floor ----->>> Floor2 ");
        }


    }
}
