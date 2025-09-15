package PassPapers.Paper2020.Theory.Q4;

import java.util.Scanner;

public class Answer {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[100];;
        int count = 0;
        int sum = 0;

        System.out.println("Enter numbers (enter a negative number to stop):");
        int num = scanner.nextInt();

        while (num >= 0) {
            numbers[count] = num;
            sum += num;
            count++;
            num = scanner.nextInt();
        }
        double average = (double) sum / count;
        System.out.println("Average of stored values: " + average);
    }
}
