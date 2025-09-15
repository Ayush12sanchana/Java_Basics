package PRACTICAL;

import java.util.Scanner;

public class HarryPotter {


    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
        String[] houseNames = {"Gryffindor", "Ravenclaw", "Hufflepuff", "Slytherin"};
            int[] houseScor = new int[4];
            String[] questions = {
                    "1. What quality do you value most?\nA) Bravery\nB) Intelligence\nC) Loyalty\nD) Ambition",
                    "2. Pick a magical creature:\nA) Lion\nB) Eagle\nC) Badger\nD) Snake",
                    "3. Choose your ideal subject:\nA) Defense Against the Dark Arts\nB) Astronomy\nC) Herbology\nD) Potions",
                    "4. What's your approach to problems?\nA) Face them head-on\nB) Think it through logically\nC) Work as a team\nD) Find a clever shortcut",
                    "5. What motivates you most?\nA) Honor\nB) Knowledge\nC) Friendship\nD) Power"
            };

            char[] answers = new char[5];
            for (int i = 0; i < questions.length; i++) {
                System.out.println(questions[i]);
                System.out.print("Your answer (A/B/C/D): ");
                answers[i] = scanner.next().toUpperCase().charAt(0);

                if (answers[i] == 'A') {
                    houseScor[0]++;
                } else if (answers[i] == 'B') {
                    houseScor[1]++;
                } else if (answers[i] == 'C') {
                    houseScor[2]++;
                } else if (answers[i] == 'D') {
                    houseScor[3]++;
                } else {
                    System.out.println("Invalid input.");
                }
                System.out.println();
            }

            int maxRes = 0;
            for (int i = 1; i < houseScor.length; i++) {
                if (houseScor[i] > houseScor[maxRes]) {
                    maxRes = i;
                }
            }
            System.out.println("You are in >>>>> " + houseNames[maxRes]);

    }
}