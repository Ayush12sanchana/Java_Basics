package PassPapers.Paper2021.Theory.Q3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter any no : ");
        int number = scanner.nextInt();
        if(number % 2 == 0)
        {
            System.out.println("Entered number is ----> EVEN");
        }
        else if (number % 2 == 1) {
            System.out.println("Entered number is ----> ODD");
        }
        else{
            System.out.println("Entered number is ----> !!!! INVALID");
        }
    }
}
