package PassPapers.Paper2020.Theory.Q3;

import java.util.Scanner;

public class Answers {

    public static void main(String [] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number : ");
        int num = scanner.nextInt();
        scanner.nextLine();

        if(num%2==0){
            System.out.println("Even No");
        }else{
            System.out.println("Odd No");
        }
    }
}
