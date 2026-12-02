
import java.util.ArrayList;
import java.util.List;

public class ProductGenerics {

    // Generic method:
    // <T> means this method can work with different data types.
    // List<T> accepts a List containing elements of type T.
    public static <T> void printAll(List<T> items) {

        // Enhanced for-each loop to display all elements.
        for (T item : items) {

            System.out.println(item);
        }
    }

    public static void main(String[] args) {

        // Create an ArrayList that stores only String product codes.
        ArrayList<String> productCodes = new ArrayList<>();

        // Add product codes to the ArrayList.
        productCodes.add("PROD101");
        productCodes.add("PROD102");
        productCodes.add("PROD103");
        productCodes.add("PROD104");

        /*
         COMPILE-TIME TYPE SAFETY:

         The following statement is intentionally commented out.

         productCodes.add(100);

         ERROR:
         Integer cannot be converted to String.

         Because ArrayList<String> accepts only String values,
         Java detects this error during compilation.

         This prevents incorrect data from entering the collection.
        */

        // Display all product codes using the generic method.
        System.out.println("===== PRODUCT CODES =====");

        printAll(productCodes);

        // Demonstrate that the generic method works with Integer too.
        List<Integer> productIds = new ArrayList<>();

        productIds.add(101);
        productIds.add(102);
        productIds.add(103);

        System.out.println("\n===== PRODUCT IDS =====");

        printAll(productIds);

        // Demonstrate that the generic method works with Double too.
        List<Double> productPrices = new ArrayList<>();

        productPrices.add(499.99);
        productPrices.add(799.50);
        productPrices.add(999.00);

        System.out.println("\n===== PRODUCT PRICES =====");

        printAll(productPrices);
    }
}

/*
 BENEFITS OF GENERICS:

 1. Type Safety:
    Generics ensure that only the specified data type
    can be stored in a collection.

 2. Compile-Time Checking:
    Invalid data types are detected during compilation.

 3. Code Reusability:
    A single generic method can work with different
    data types.

 4. No Explicit Type Casting:
    Generics allow us to retrieve values without
    manually converting their types.

 5. Better Readability:
    Generic types make code easier to understand
    and maintain.

 CONCLUSION:
 Generics make Java collections safer, reusable,
 and easier to maintain.
*/
