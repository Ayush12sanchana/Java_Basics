package firstsession;

import java.util.Scanner;
public class Students {

    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter your Gender");
        String gender = sc.nextLine();
        if(gender.equals("Male")){
            System.out.println("Gender is --->>> Male" );
        } else if (gender.equals("Female")) {
            System.out.println("Gender is --->>> Female" );
        }else{
            System.out.println("Gender is --->>> Other" );
        }
    }
}
