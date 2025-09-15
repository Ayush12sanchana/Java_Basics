package PassPapers.Paper2018.Theory.Q1;

import java.util.Scanner;

public class MaxMarks {

    public static void main(String[] args) {
        Scanner acanner = new Scanner(System.in);

        System.out.println("Enter number of student: ");
        int N = acanner.nextInt();
        int I = 0,sum = 0,max = 0;

        while (I  < N){

            System.out.println("Enter marks for student : ");
            int marks = acanner.nextInt();
            sum += marks;

            if(marks > max)
            {
                max = marks;
            }
            I++;
        }
        double average =(double) sum /N;
        System.out.println("Average : " + average);
        System.out.println("Max : " + max);
    }
}
