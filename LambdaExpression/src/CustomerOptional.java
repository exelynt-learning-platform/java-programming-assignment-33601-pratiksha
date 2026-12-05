
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CustomerOptional {

    // Store customer IDs and email addresses
    private static Map<Integer, String> customers = new HashMap<>();

    // Return Optional<String> instead of returning null.
    public static Optional<String> findCustomerEmail(int id) {

        // ofNullable() safely handles a null value.
        // If email exists, it returns Optional containing email.
        // If email is null or missing, it returns Optional.empty().
        return Optional.ofNullable(customers.get(id));
    }

    public static void main(String[] args) {

        // Add sample customer records
        customers.put(101, "john@gmail.com");
        customers.put(102, "smith@gmail.com");
        customers.put(103, "alex@gmail.com");

        // Example 1: isPresent()
        // Checks whether an email address is available.
        Optional<String> email1 = findCustomerEmail(101);

        if (email1.isPresent()) {
            System.out.println("Customer 101 Email: " + email1.get());
        } else {
            System.out.println("Customer 101 Email Not Found");
        }

        // Example 2: ifPresent()
        // Executes the given action only when email is present.
        findCustomerEmail(102)
                .ifPresent(email ->
                        System.out.println("Customer 102 Email: " + email)
                );

        // Example 3: orElse()
        // Returns the email if available, otherwise default value.
        String email3 = findCustomerEmail(104)
                .orElse("Email Not Available");

        System.out.println("Customer 104 Email: " + email3);

        // Example 4: orElseThrow()
        // Throws an exception when the email is not available.
        try {
            String email4 = findCustomerEmail(105)
                    .orElseThrow(() ->
                            new RuntimeException("Customer email not found!")
                    );

            System.out.println("Customer 105 Email: " + email4);

        } catch (RuntimeException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
