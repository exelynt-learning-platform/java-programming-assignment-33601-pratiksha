
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class ProductLambda {

    public static void main(String[] args) {

        // Sample product price.
        double price = 750.0;

        // 1. Predicate: Checks a condition and returns true or false.
        // Lambda syntax: (parameter) -> condition
        Predicate<Double> isAbove500 =
                amount -> amount > 500;

        System.out.println("Product Price: Rs. " + price);

        if (isAbove500.test(price)) {
            System.out.println("Price is above Rs. 500");
        } else {
            System.out.println("Price is Rs. 500 or below");
        }

        // 2. Function: Accepts one input and returns a result.
        // Lambda calculates 18% GST and adds it to the price.
        // Lambda syntax: (parameter) -> expression
        Function<Double, Double> addGST =
                amount -> amount + (amount * 0.18);

        double finalPrice = addGST.apply(price);

        System.out.println("Price after 18% GST: Rs. "
                + finalPrice);

        // 3. Consumer: Accepts input but does not return a value.
        // Lambda syntax: (parameter) -> action
        Consumer<Double> displayPrice =
                amount -> System.out.println(
                        "Final Product Price: Rs. " + amount
                );

        displayPrice.accept(finalPrice);

        // 4. Supplier: Supplies a value without accepting input.
        // Lambda syntax: () -> returnValue
        Supplier<String> productName =
                () -> "Laptop";

        System.out.println("Product Name: "
                + productName.get());

        System.out.println("Lambda expression examples completed!");
    }
}
