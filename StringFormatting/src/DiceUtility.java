
import java.util.Scanner;
import java.util.Random;

public class DiceUtility {

    public static void main(String[] args) {

        // Scanner class: reads input from the user
        Scanner scanner = new Scanner(System.in);

        // Random class: generates random dice numbers
        Random random = new Random();

        System.out.print("Enter number of players: ");
        int numberOfPlayers = scanner.nextInt();

        if (numberOfPlayers <= 0) {
            System.out.println("Number of players must be greater than zero.");
            scanner.close();
            return;
        }

        int highestScore = Integer.MIN_VALUE;
        int lowestScore = Integer.MAX_VALUE;
        int totalScore = 0;

        for (int i = 1; i <= numberOfPlayers; i++) {

            System.out.print("Enter original score for Player " + i + ": ");
            int originalScore = scanner.nextInt();

            // Generate dice bonus between 1 and 6
            int bonus = random.nextInt(6) + 1;

            // Calculate final score
            int finalScore = originalScore + bonus;

            // Math.max(): finds the highest score
            highestScore = Math.max(highestScore, finalScore);

            // Math.min(): finds the lowest score
            lowestScore = Math.min(lowestScore, finalScore);

            // Add final score to total
            totalScore += finalScore;

            System.out.println("Player " + i + " Original Score: " + originalScore);
            System.out.println("Player " + i + " Dice Bonus: " + bonus);
            System.out.println("Player " + i + " Final Score: " + finalScore);
            System.out.println("----------------------------");
        }

        // Calculate average score
        double averageScore = (double) totalScore / numberOfPlayers;

        // Math.round(): rounds average to nearest whole number
        long roundedAverage = Math.round(averageScore);

        System.out.println("Highest Score: " + highestScore);
        System.out.println("Lowest Score: " + lowestScore);
        System.out.println("Average Score: " + averageScore);
        System.out.println("Rounded Average Score: " + roundedAverage);

        scanner.close();
    }
}
