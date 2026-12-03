
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.FileReader;
import java.io.IOException;

public class EmployeeWriterReader {

    public static void main(String[] args) {

        String fileName = "employees.txt";

        // Employee details
        int employeeId = 101;
        String employeeName = "Pratiksha";
        String department = "IT";
        double salary = 55000.00;

        // FileWriter writes character data into a file.
        // PrintWriter provides convenient methods to write formatted text.
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {

            // printf() writes formatted employee information.
            writer.printf("Employee ID: %d%n", employeeId);
            writer.printf("Employee Name: %s%n", employeeName);
            writer.printf("Department: %s%n", department);
            writer.printf("Salary: Rs. %.2f%n", salary);

            System.out.println("Employee records written successfully.");

        } catch (IOException e) {
            System.err.println("Error writing employee records: " + e.getMessage());
        }

        // FileReader reads character data from a file.
        try (FileReader reader = new FileReader(fileName)) {

            System.out.println("\n===== EMPLOYEE RECORDS =====");

            int character;

            // read() reads one character at a time.
            // It returns -1 when the end of the file is reached.
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }

        } catch (IOException e) {
            System.err.println("Error reading employee records: " + e.getMessage());
        }
    }
}

/*
 * Classes Used:
 *
 * 1. FileWriter:
 *    Writes character data into a file.
 *
 * 2. PrintWriter:
 *    Provides print(), println(), and printf() methods.
 *    printf() helps write formatted output.
 *
 * 3. FileReader:
 *    Reads character data from a file.
 *
 * 4. IOException:
 *    Handles errors that may occur during file operations.
 *
 * 5. try-with-resources:
 *    Automatically closes the file resources after use.
 */
