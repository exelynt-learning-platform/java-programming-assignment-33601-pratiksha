
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SalaryStream {

    public static void main(String[] args) {

        // Create a list of employee salaries
        List<Double> salaries = Arrays.asList(
                25000.0, 35000.0, 45000.0,
                55000.0, 65000.0, 75000.0
        );

        // Display original salaries
        System.out.println("Original Salaries: " + salaries);

        // Set salary threshold
        double threshold = 40000.0;

        // filter() is an intermediate operation.
        // It selects salaries greater than the threshold.
        // map() is also an intermediate operation.
        // It increases each selected salary by 10%.
        List<Double> increasedSalaries = salaries.stream()
                .filter(salary -> salary > threshold)
                .map(salary -> salary * 1.10)
                .collect(Collectors.toList());

//        // collect() is a terminal operation.
//        // It collects the processed salaries into a new List.
      System.out.println("\nSalaries after 10% increment: "
              + increasedSalaries);

        // reduce() is a terminal operation.
        // It calculates the total of all increased salaries.
        double totalSalary = increasedSalaries.stream()
                .reduce(0.0, (salary1, salary2) -> salary1 + salary2);

        // Calculate average salary
        double averageSalary = increasedSalaries.isEmpty()
                ? 0.0
                : totalSalary / increasedSalaries.size();

        // Display total and average
        System.out.println("Total Salary: " + totalSalary);
        System.out.println("Average Salary: " + averageSalary);
    }
}
