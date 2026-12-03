
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.util.ArrayList;

public class ProductSerialization {

    public static void main(String[] args) {

        // Create an ArrayList to store product objects.
        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(101, "Laptop", 55000.00));
        products.add(new Product(102, "Mobile", 25000.00));
        products.add(new Product(103, "Headphones", 2500.00));

        // ObjectOutputStream writes Java objects into a file.
        // FileOutputStream creates or opens products.dat.
        // try-with-resources automatically closes the streams.
        try (ObjectOutputStream output =
                     new ObjectOutputStream(new FileOutputStream("products.dat"))) {

            // writeObject() serializes and writes the product list.
            output.writeObject(products);

            System.out.println("Products serialized successfully.");

        } catch (IOException e) {
            System.err.println("Error writing products: " + e.getMessage());
            return;
        }

        // ObjectInputStream reads serialized objects from a file.
        // FileInputStream reads the bytes from products.dat.
        try (ObjectInputStream input =
                     new ObjectInputStream(new FileInputStream("products.dat"))) {

            // readObject() deserializes the stored object.
            // Type casting converts the returned Object into ArrayList<Product>.
            @SuppressWarnings("unchecked")
            ArrayList<Product> retrievedProducts =
                    (ArrayList<Product>) input.readObject();

            System.out.println("\n===== DESERIALIZED PRODUCTS =====");

            // Display all retrieved products.
            for (Product product : retrievedProducts) {
                System.out.println(product);
            }

            System.out.println("\nTotal products retrieved: "
                    + retrievedProducts.size());

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error reading products: " + e.getMessage());
        }
    }
}

/*
 * Classes Used:
 *
 * 1. FileOutputStream:
 *    Writes bytes into products.dat.
 *
 * 2. ObjectOutputStream:
 *    Converts Java objects into byte streams (serialization).
 *
 * 3. FileInputStream:
 *    Reads bytes from products.dat.
 *
 * 4. ObjectInputStream:
 *    Converts stored bytes back into Java objects (deserialization).
 *
 * 5. ArrayList:
 *    Stores multiple Product objects.
 *
 * 6. Serializable:
 *    Marker interface that allows Product objects to be serialized.
 *
 * 7. IOException:
 *    Handles file reading and writing errors.
 *
 * 8. ClassNotFoundException:
 *    Handles cases where the class of a serialized object cannot be found.
 *
 * Serialization: Converting an object into a byte stream.
 * Deserialization: Reconstructing an object from a byte stream.
 */
