
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ConfigIOExceptions {

    public static void main(String[] args) {

        String fileName = "config.txt";

        // BufferedWriter writes configuration details into the file.
        // FileWriter creates the file if it does not exist.
        // try-with-resources automatically closes the writer.
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(fileName))) {

            writer.write("Application Name: Library Management System");
            writer.newLine();

            writer.write("Database: MySQL");
            writer.newLine();

            writer.write("Port: 3306");
            writer.newLine();

            System.out.println("Configuration file created successfully.");

        } catch (IOException e) {

            // Handles errors that occur while writing the file.
            System.err.println("Error writing configuration file: "
                    + e.getMessage());
        }

        // BufferedReader reads the configuration file line by line.
        // FileReader reads character data from the file.
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

            System.out.println("\n===== CONFIGURATION DETAILS =====");

            String line;

            // readLine() reads one line at a time.
            // It returns null when the end of the file is reached.
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (FileNotFoundException e) {

            // Handles the situation where config.txt cannot be found.
            System.err.println("Configuration file not found: " + fileName);

        } catch (IOException e) {

            // Handles other file reading errors.
            System.err.println("Error reading configuration file: "
                    + e.getMessage());
        }
    }
}

/*
 * Classes Used:
 *
 * 1. FileWriter:
 *    Writes character data into a file.
 *
 * 2. BufferedWriter:
 *    Writes text efficiently using an internal buffer.
 *
 * 3. FileReader:
 *    Reads character data from a file.
 *
 * 4. BufferedReader:
 *    Reads text efficiently, line by line.
 *
 * 5. FileNotFoundException:
 *    Handles errors when the requested file cannot be found or opened.
 *
 * 6. IOException:
 *    Handles general input/output errors.
 *
 * 7. try-with-resources:
 *    Automatically closes readers and writers after execution.
 */
