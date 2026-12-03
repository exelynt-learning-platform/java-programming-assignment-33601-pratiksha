
import java.util.Scanner;

public class GreetingIO {

    public static void main(String[] args) {

        // System.out is an output stream used to print normal messages.
        System.out.println("Welcome to Java Input and Output!");

        // System.err is an output stream used to display error messages.
        System.err.println("This is a sample error message.");

        // Scanner reads user input from System.in.
        // System.in is the standard input stream.
        Scanner scanner = new Scanner(System.in);

        // Read the user's name.
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        // Display the entered name.
        System.out.println("Hello, " + name + "! Welcome.");

        scanner.close();
    }
}

/*
 * Input vs Output Streams:
 *
 * 1. System.in  - Standard input stream used to receive data.
 * 2. System.out - Standard output stream used to display normal messages.
 * 3. System.err - Standard error stream used to display error messages.
 *
 * Byte Streams:
 * - Handle data in bytes (8 bits).
 * - Examples: FileInputStream and FileOutputStream.
 *
 * Character Streams:
 * - Handle text data as characters.
 * - Examples: FileReader and FileWriter.
 *
 * Scanner is used here to read text input from System.in.
 */
