package PassPapers.Paper2021.Practical.Q3;

import java.util.Scanner;

public class CricketScoreCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] players = new String[11];
        int[] playerScore = new int[11];
        int fullMarks = 0;
        double avgMarks;
        for (int i = 0; i < 11; i++) {
            System.out.println("Enter Player Name : ");
            players[i] = scanner.nextLine();
            System.out.println("Enter Player Score : ");
            playerScore[i] = scanner.nextInt();
            scanner.nextLine();
        }
        for(int y = 0; y < 11; y++){
            System.out.println("Player Name : " + players[y]);
            System.out.println("Player Score : " + playerScore[y]);
            System.out.println("");
            fullMarks = fullMarks + playerScore[y];
        }
        System.out.println("--------------------------------");
        System.out.println("Total Scare : " + fullMarks);
        avgMarks = (double) fullMarks /11;
        System.out.println("AVG Score   : " + avgMarks);
    }

}
