
import java.util.Scanner;
import java.util.InputMismatchException;

public class SeatBookingCatch {

    // Named constant to avoid using a magic number.
    private static final int TOTAL_SEATS = 5;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create an integer array to store seat numbers.
        int[] seats = new int[TOTAL_SEATS];

        System.out.println("Enter " + TOTAL_SEATS + " seat numbers:");

        // Read and validate seat numbers.
        for (int i = 0; i < TOTAL_SEATS; i++) {

            try {
                System.out.print("Enter seat number " + i + ": ");
                seats[i] = scanner.nextInt();

                // Validate that the seat number is positive.
                if (seats[i] <= 0) {
                    System.out.println(
                            "Invalid seat number. Enter a positive number."
                    );
                    i--;
                    continue;
                }

            } catch (InputMismatchException e) {

                // Handle invalid input such as text instead of an integer.
                System.out.println(
                        "Error: Please enter a valid integer. "
                                + e.getMessage()
                );

                // Remove invalid input from Scanner.
                scanner.next();
                i--;
            }
        }

        // Ask the user for a seat index to view.
        try {
            System.out.print("Enter seat index to view (0-4): ");
            int index = scanner.nextInt();

            // Display the seat number at the selected index.
            System.out.println(
                    "Selected seat number: " + seats[index]
            );

        } catch (InputMismatchException e) {

            // Handle non-integer index input.
            System.out.println(
                    "Input error: Please enter an integer. "
                            + e.getMessage()
            );

        } catch (ArrayIndexOutOfBoundsException e) {

            // Handle an index outside the array boundaries.
            System.out.println(
                    "Index error: Invalid seat index. "
                            + e.getMessage()
            );
        }

        // Nested try-catch to demonstrate NullPointerException.
        try {

            // Passenger name is intentionally left unassigned.
            String passengerName = null;

            try {

                // Calling a method on null causes NullPointerException.
                System.out.println(
                        "Passenger Name: " + passengerName.toUpperCase()
                );

            } catch (NullPointerException e) {

                // Inner catch handles the null passenger name.
                System.out.println(
                        "Null error: Passenger name is not assigned. "
                                + e.getMessage()
                );
            }

        } catch (IllegalArgumentException e) {

            // Outer catch handles an unexpected IllegalArgumentException.
            System.out.println(
                    "Unexpected error: " + e.getMessage()
            );
        }

        // Program continues after handling exceptions.
        System.out.println("Seat booking process completed.");

        // Close Scanner.
        scanner.close();
    }
}
