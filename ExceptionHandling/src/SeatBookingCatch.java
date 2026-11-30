
import java.util.Scanner;
import java.util.InputMismatchException;

public class SeatBookingCatch {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create an integer array to store seat numbers.
        int[] seats = new int[5];

        try {

            // Read seat numbers from the user.
            System.out.println("Enter 5 seat numbers:");

            for (int i = 0; i < seats.length; i++) {
                System.out.print("Seat " + i + ": ");
                seats[i] = scanner.nextInt();
            }

            // Ask the user for an index to view.
            System.out.print("Enter seat index to view: ");
            int index = scanner.nextInt();

            // Access the array using the entered index.
            System.out.println("Seat number: " + seats[index]);

        } catch (InputMismatchException e) {

            // Handles invalid input such as entering text
            // instead of an integer.
            System.out.println(
                    "Error: Please enter a valid integer."
            );

        } catch (ArrayIndexOutOfBoundsException e) {

            // Handles an index outside the array boundaries.
            System.out.println(
                    "Error: Invalid seat index. Enter an index between 0 and 4."
            );

        }

        // NESTED TRY-CATCH:
        // Demonstrates handling NullPointerException separately.
        try {

            // Passenger name is not initialized, so it is null.
            String passengerName = null;

            try {

                // Calling a method on null causes NullPointerException.
                System.out.println(
                        "Passenger Name: " + passengerName.toUpperCase()
                );

            } catch (NullPointerException e) {

                // Inner catch handles the null passenger name.
                System.out.println(
                        "Error: Passenger name is not assigned."
                );
            }

        } catch (Exception e) {

            // Outer catch handles any other unexpected exception
            // occurring in the nested try block.
            System.out.println("Unexpected error occurred.");
        }

        // Program continues after handling exceptions.
        System.out.println("Seat booking process completed.");

        scanner.close();
    }
}
