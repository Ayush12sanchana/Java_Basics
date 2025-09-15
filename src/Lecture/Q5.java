package Lecture;

import java.util.Scanner;

public class Q5 {

    public static void main(String [] args)
    {

        try {
            int num1,num2,result;

            num1 = 5;

            num2 = 0;

            result = num1/num2;
            System.out.println(result);

        }
        catch (ArithmeticException ex)
        {
            System.out.println("Arithmetic Error occurs : " + ex.getMessage());
        }
        catch (Exception ex)
        {
            System.out.println("Error occurs : " + ex.getMessage());
        }
    }

}
