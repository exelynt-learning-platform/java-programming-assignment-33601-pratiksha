
import java.util.ArrayList;
import java.util.Scanner;

public class ExpenseWrapper {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // ArrayList stores Double wrapper objects.
        ArrayList<Double> expenses = new ArrayList<>();

        System.out.print("Enter number of expenses: ");
        int count = Integer.parseInt(scanner.nextLine());

        // Read expenses as Strings and convert them into Double.
        for (int i = 0; i < count; i++) {

            System.out.print("Enter expense " + (i + 1) + ": ");

            // Read expense as a String.
            String input = scanner.nextLine();

            // Double.parseDouble() converts String into primitive double.
            double expense = Double.parseDouble(input);

            // AUTOBOXING:
            // Primitive double is automatically converted into Double
            // when adding it to ArrayList<Double>.
            expenses.add(expense);
        }

        // UNBOXING:
        // Double objects are automatically converted into primitive
        // double values during addition.
        double total = 0.0;

        for (Double expense : expenses) {
            total = total + expense;
        }

        // Calculate average expense.
        double average = total / count;

        // Display total and average.
        System.out.println("\n--- Expense Summary ---");
        System.out.println("Total Expenses: " + total);
        System.out.println("Average Expense: " + average);

        scanner.close();
    }
}
