
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class LoanDateTime {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Define date format as dd-MM-yyyy
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // Read loan start date from user
        System.out.print("Enter loan start date (dd-MM-yyyy): ");
        String inputDate = scanner.nextLine();

        // Convert String into LocalDate
        LocalDate startDate = LocalDate.parse(inputDate, formatter);

        // Read loan duration in months
        System.out.print("Enter loan duration in months: ");
        int loanMonths = scanner.nextInt();

        // Get current date
        LocalDate currentDate = LocalDate.now();

        // Calculate elapsed time between start date and current date
        Period elapsedPeriod = Period.between(startDate, currentDate);

        // Calculate loan end date by adding months
        LocalDate endDate = startDate.plusMonths(loanMonths);

        // Display formatted dates
        System.out.println("\n----- Loan Details -----");

        System.out.println("Loan Start Date: "
                + startDate.format(formatter));

        System.out.println("Current Date: "
                + currentDate.format(formatter));

        System.out.println("Elapsed Time: "
                + elapsedPeriod.getYears() + " years, "
                + elapsedPeriod.getMonths() + " months, "
                + elapsedPeriod.getDays() + " days");

        System.out.println("Loan Duration: " + loanMonths + " months");

        System.out.println("Loan End Date: "
                + endDate.format(formatter));

        scanner.close();
    }
}
