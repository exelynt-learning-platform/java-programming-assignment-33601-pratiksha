
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ContactBuffered {

    public static void main(String[] args) {

        // File name where contact details will be stored.
        String fileName = "contacts.txt";

        // Contact details to write into the file.
        String name = "Pratiksha";
        String phone = "9876543210";
        String email = "pratiksha@example.com";

        // BufferedWriter writes text efficiently using an internal buffer.
        // try-with-resources automatically closes the writer.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            // write() writes data into the file.
            writer.write("Contact Details");
            writer.newLine();

            writer.write("Name: " + name);
            writer.newLine();

            writer.write("Phone: " + phone);
            writer.newLine();

            writer.write("Email: " + email);
            writer.newLine();

            System.out.println("Contact details written successfully.");

        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }

        // BufferedReader reads text efficiently using an internal buffer.
        // try-with-resources automatically closes the reader.
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

            System.out.println("\n===== CONTACT DETAILS =====");

            String line;

            // readLine() reads one line at a time.
            // It returns null when the end of the file is reached.
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}

/*
 * Advantages of Buffering:
 *
 * 1. BufferedWriter temporarily stores data in memory before writing.
 * 2. BufferedReader reads larger chunks of data into memory.
 * 3. Reduces direct file access operations.
 * 4. Improves reading and writing performance.
 * 5. readLine() makes it easy to read a text file line by line.
 * 6. try-with-resources automatically closes resources.
 */
