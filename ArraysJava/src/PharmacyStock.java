
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PharmacyStock {

    public static void main(String[] args) {

        // Scanner reads input from the keyboard.
        Scanner scanner = new Scanner(System.in);

        // HashMap stores medicine ID as Integer and medicine name as String.
        // Generics ensure that only Integer keys and String values are allowed.
        HashMap<Integer, String> medicines = new HashMap<>();

        // HashMap stores medicine ID as Integer and quantity as Integer.
        // Medicine ID connects both HashMaps.
        HashMap<Integer, Integer> quantities = new HashMap<>();

        int choice;

        // Display menu until the user chooses Exit.
        do {

            System.out.println("\n===== PHARMACY STOCK MANAGEMENT =====");
            System.out.println("1. Add Medicine");
            System.out.println("2. Update Medicine Quantity");
            System.out.println("3. Display Medicines");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    // Add a new medicine.
                    System.out.print("Enter medicine ID: ");
                    int id = scanner.nextInt();

                    // Consume the leftover newline.
                    scanner.nextLine();

                    // Check whether medicine ID already exists.
                    if (medicines.containsKey(id)) {

                        System.out.println("Medicine ID already exists!");

                    } else {

                        System.out.print("Enter medicine name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter quantity: ");
                        int quantity = scanner.nextInt();

                        // Validate medicine quantity.
                        if (quantity < 0) {
                            System.out.println("Quantity cannot be negative!");
                            break;
                        }

                        // Add medicine ID and name to the first HashMap.
                        medicines.put(id, name);

                        // Add medicine ID and quantity to the second HashMap.
                        quantities.put(id, quantity);

                        System.out.println("Medicine added successfully!");
                    }

                    break;

                case 2:

                    // Update the quantity of an existing medicine.
                    System.out.print("Enter medicine ID to update: ");
                    int updateId = scanner.nextInt();

                    // Check whether medicine exists.
                    if (medicines.containsKey(updateId)) {

                        System.out.print("Enter new quantity: ");
                        int newQuantity = scanner.nextInt();

                        if (newQuantity < 0) {

                            System.out.println("Quantity cannot be negative!");

                        } else {

                            // Update quantity using the medicine ID.
                            quantities.put(updateId, newQuantity);

                            System.out.println("Quantity updated successfully!");
                        }

                    } else {

                        System.out.println("Medicine not found!");
                    }

                    break;

                case 3:

                    // Display all medicines and their quantities.
                    System.out.println("\n===== PHARMACY STOCK DETAILS =====");

                    if (medicines.isEmpty()) {

                        System.out.println("No medicines available.");

                    } else {

                        // Iterate through the medicine HashMap using for-each.
                        for (Map.Entry<Integer, String> entry
                                : medicines.entrySet()) {

                            // Retrieve medicine ID.
                            Integer medicineId = entry.getKey();

                            // Retrieve medicine name.
                            String medicineName = entry.getValue();

                            // Retrieve quantity using the same medicine ID.
                            Integer medicineQuantity = quantities.get(medicineId);

                            // Display medicine details.
                            System.out.println(
                                    "Medicine ID: " + medicineId
                                            + ", Name: " + medicineName
                                            + ", Quantity: " + medicineQuantity
                            );
                        }
                    }

                    break;

                case 4:

                    System.out.println("Exiting Pharmacy Stock Management.");

                    break;

                default:

                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 4);

        // Close Scanner to release resources.
        scanner.close();
    }
}

/*
 GENERICS AND HASHMAP CONCEPTS:

 1. HashMap<Integer, String>:
    - Stores medicine ID as key and medicine name as value.
    - Integer and String are specified using Generics.
    - Prevents incorrect data types at compile time.

 2. HashMap<Integer, Integer>:
    - Stores medicine ID as key and quantity as value.
    - Uses the same medicine ID to connect medicine details.

 3. put():
    - Adds a new key-value pair.
    - Updates the value if the key already exists.

 4. containsKey():
    - Checks whether a medicine ID already exists.

 5. entrySet():
    - Returns all key-value pairs from a HashMap.

 6. Enhanced for-each:
    - Iterates through each medicine record.

 7. Generics:
    - Provide compile-time type safety.
    - Reduce the need for explicit type casting.
    - Make code reusable and easier to maintain.

 WHY HASHMAP?
 HashMap stores data in key-value pairs and provides
 efficient lookup using unique medicine IDs.
*/
