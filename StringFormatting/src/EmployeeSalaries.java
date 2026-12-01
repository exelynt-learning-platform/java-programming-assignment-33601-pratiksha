
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.Random;

// Custom exception class for invalid salary values.
class InvalidSalaryException extends Exception {

    public InvalidSalaryException(String message) {
        super(message);
    }
}

public class EmployeeSalaries {

    public static void main(String[] args) {

        // Scanner reads input from the keyboard.
        Scanner scanner = new Scanner(System.in);

        // Random generates a bonus for each employee.
        Random random = new Random();

        // Variables to calculate total salary and average salary.
        double totalSalary = 0;
        int employeeCount = 0;

        try {

            System.out.print("Enter number of employees: ");

            // Read employee count as a String and convert it to int.
            String countInput = scanner.nextLine();
            int numberOfEmployees = Integer.parseInt(countInput);

            // Loop through each employee.
            for (int i = 1; i <= numberOfEmployees; i++) {

                System.out.println("\nEmployee " + i);

                // Read employee name.
                System.out.print("Enter employee name: ");
                String name = scanner.nextLine();

                // Format employee name using String methods.
                name = name.trim();
                name = name.substring(0, 1).toUpperCase()
                        + name.substring(1).toLowerCase();

                // Read salary as a String.
                System.out.print("Enter employee salary: ");
                String salaryInput = scanner.nextLine();

                // Convert String into double using parseDouble().
                double salary = Double.parseDouble(salaryInput);

                // Demonstrate autoboxing:
                // Primitive double is automatically converted to Double.
                Double boxedSalary = salary;

                // Demonstrate unboxing:
                // Double object is automatically converted to primitive double.
                double actualSalary = boxedSalary;

                // Validate salary using a custom exception.
                if (actualSalary < 0 || actualSalary > 10000000) {
                    throw new InvalidSalaryException(
                            "Salary must be between 0 and 10000000."
                    );
                }

                // Generate a random bonus between 1000 and 5000.
                int bonus = random.nextInt(4001) + 1000;

                // Calculate final salary.
                double finalSalary = actualSalary + bonus;

                // Add salary to total for average calculation.
                totalSalary += actualSalary;
                employeeCount++;

                // Display employee details.
                System.out.println("\nEmployee Details:");
                System.out.println("Name: " + name);
                System.out.println("Original Salary: " + actualSalary);
                System.out.println("Bonus: " + bonus);
                System.out.println("Final Salary: " + finalSalary);
            }

            // Calculate average salary using Math.
            if (employeeCount > 0) {

                double averageSalary = totalSalary / employeeCount;

                // Math.round() rounds the average salary.
                double roundedAverage = Math.round(averageSalary);

                // Math.max() and Math.min() can compare salary values.
                System.out.println("\nTotal Salary: " + totalSalary);
                System.out.println("Average Salary: " + roundedAverage);
            }

        }

        // Handles invalid integer or double input when using Scanner.
        catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid input.");
        }

        // Handles invalid String-to-number conversion.
        catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric value.");
        }

        // Handles our custom salary validation exception.
        catch (InvalidSalaryException e) {
            System.out.println("Invalid Salary: " + e.getMessage());
        }

        // Finally executes whether an exception occurs or not.
        finally {

            System.out.println("\nEmployee salary processing completed.");

            // Close Scanner to release resources.
            scanner.close();
        }
    }
}
