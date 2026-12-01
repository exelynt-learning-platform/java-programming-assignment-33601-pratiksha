import java.util.Scanner;

public class TemparatureArray {

    public static void main(String[] args) {

        // Create Scanner object to read user input.
        Scanner scanner = new Scanner(System.in);

        // Ask how many days temperatures need to be recorded.
        System.out.print("Enter number of days: ");
        int days = scanner.nextInt();

        // Validate the number of days.
        if (days <= 0) {
            System.out.println("Number of days must be greater than zero.");
            scanner.close();
            return;
        }

        // Array declaration and initialization:
        // Create a single-dimensional double array to store temperatures.
        double[] temperatures = new double[days];

        // Variable to calculate the total temperature.
        double total = 0;

        // Read temperatures for each day.
        for (int i = 0; i < days; i++) {

            System.out.print("Enter temperature for day "
                    + (i + 1) + ": ");

            // Array access: Store temperature at the current index.
            temperatures[i] = scanner.nextDouble();

            // Add the current temperature to the total.
            total += temperatures[i];
        }

        // Display all recorded temperatures.
        System.out.println("\nRecorded Temperatures:");

        // Use a loop to access and display each array element.
        for (int i = 0; i < days; i++) {

            System.out.println("Day " + (i + 1)
                    + ": " + temperatures[i]);
        }

        // Calculate average temperature.
        double average = total / days;

        // Display total and average temperatures.
        System.out.println("\nTotal Temperature: " + total);
        System.out.println("Average Temperature: " + average);

        // Close Scanner.
        scanner.close();
    }
}
