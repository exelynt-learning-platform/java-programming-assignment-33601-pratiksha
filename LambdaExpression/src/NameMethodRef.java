import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class NameMethodRef {

    // Customer class for demonstrating constructor reference
    static class Customer {
        private String name;

        // Constructor
        public Customer(String name) {
            this.name = name;
        }

        public void display() {
            System.out.println("Customer Name: " + name);
        }
    }

    // Utility method for demonstrating static method reference
    public static String convertToString(Integer number) {
        return String.valueOf(number);
    }

    public static void main(String[] args) {

        // 1. Print names using System.out::println
        List<String> names = Arrays.asList(
                "Pratiksha",
                "Rahul",
                "Amit",
                "Sneha"
        );

        System.out.println("List of Names:");

        // Method reference instead of lambda: name -> System.out.println(name)
        names.forEach(System.out::println);


        // 2. Static method reference
        // Lambda equivalent: number -> NameMethodRef.convertToString(number)
        Function<Integer, String> staticReference =
                NameMethodRef::convertToString;

        String numberResult = staticReference.apply(100);

        System.out.println("\nStatic Method Reference:");
        System.out.println(numberResult);


        // 3. Instance method reference
        // Lambda equivalent: name -> name.toUpperCase()
        Function<String, String> instanceReference =
                String::toUpperCase;

        System.out.println("\nInstance Method Reference:");

        for (String name : names) {
            System.out.println(instanceReference.apply(name));
        }


        // 4. Constructor reference
        // Lambda equivalent: name -> new Customer(name)
        Function<String, Customer> constructorReference =
                Customer::new;

        Customer customer = constructorReference.apply("Pratiksha");

        System.out.println("\nConstructor Method Reference:");
        customer.display();
    }
}