
import java.time.LocalDate;
import java.time.Period;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// Product class using encapsulation
class Product {

    private int id;
    private String name;
    private double price;
    private String category;
    private LocalDate launchDate;

    // Constructor
    public Product(int id, String name, double price,
                   String category, LocalDate launchDate) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.launchDate = launchDate;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public LocalDate getLaunchDate() {
        return launchDate;
    }

    // Calculate product age using Java Date and Time API
    public Period getProductAge() {
        return Period.between(launchDate, LocalDate.now());
    }

    // Display product details
    @Override
    public String toString() {
        return "ID: " + id
                + ", Name: " + name
                + ", Price: Rs. " + price
                + ", Category: " + category
                + ", Launch Date: " + launchDate;
    }
}

public class ProductSalesProcessor {

    // Find product by ID and return Optional<Product>
    public static Optional<Product> findProductById(
            List<Product> products, int id) {

        // filter() finds products matching the given ID.
        // findFirst() returns Optional.empty() if no product exists.
        return products.stream()
                .filter(product -> product.getId() == id)
                .findFirst();
    }

    public static void main(String[] args) {

        // Create a list of products
        List<Product> products = Arrays.asList(
                new Product(101, "Laptop", 50000,
                        "Electronics", LocalDate.of(2024, 1, 15)),

                new Product(102, "Mobile", 20000,
                        "Electronics", LocalDate.of(2025, 3, 10)),

                new Product(103, "Headphones", 3000,
                        "Electronics", LocalDate.of(2023, 6, 1)),

                new Product(104, "Monitor", 12000,
                        "Electronics", LocalDate.of(2024, 11, 20)),

                new Product(105, "Office Chair", 8000,
                        "Furniture", LocalDate.of(2025, 1, 5))
        );

        System.out.println("===== All Products =====");

        // Method reference to print all products
        products.forEach(System.out::println);

        // Define category to filter
        String category = "Electronics";

        // Java 8 Stream API
        // filter() - Intermediate operation
        // Select products belonging to Electronics category.
        //
        // map() - Intermediate operation
        // Create new Product objects with a 10% price increase.
        //
        // collect() - Terminal operation
        // Store updated products in a new List.
        List<Product> updatedProducts = products.stream()
                .filter(product ->
                        product.getCategory().equalsIgnoreCase(category))
                .map(product -> new Product(
                        product.getId(),
                        product.getName(),
                        product.getPrice() * 1.10,
                        product.getCategory(),
                        product.getLaunchDate()
                ))
                .collect(Collectors.toList());

        System.out.println("\n===== Products After 10% Price Increase =====");

        // Method reference
        updatedProducts.forEach(System.out::println);

        // Calculate total price using reduce()
        // reduce() is a terminal operation.
        double totalPrice = updatedProducts.stream()
                .map(Product::getPrice)
                .reduce(0.0, (price1, price2) -> price1 + price2);

        // Calculate average price using reduce()
        double averagePrice = updatedProducts.isEmpty()
                ? 0.0
                : totalPrice / updatedProducts.size();

        System.out.println("\nTotal Updated Price: Rs. " + totalPrice);
        System.out.println("Average Updated Price: Rs. " + averagePrice);

        // Optional example: Find an existing product
        System.out.println("\n===== Find Product =====");

        Optional<Product> foundProduct =
                findProductById(updatedProducts, 101);

        // ifPresent() executes only when product exists.
        foundProduct.ifPresent(product ->
                System.out.println("Found Product: " + product.getName())
        );

        // Optional example: Handle missing product
        Optional<Product> missingProduct =
                findProductById(updatedProducts, 999);

        // orElse() provides a default message when product is missing.
        String missingMessage = missingProduct
                .map(Product::getName)
                .orElse("Product not found");

        System.out.println("Search Result for ID 999: " + missingMessage);

        // Calculate product age using LocalDate and Period
        System.out.println("\n===== Product Age =====");

        LocalDate currentDate = LocalDate.now();

        updatedProducts.forEach(product -> {

            // Period.between() calculates difference between dates.
            Period age = Period.between(
                    product.getLaunchDate(), currentDate);

            System.out.println(
                    product.getName()
                            + " - "
                            + age.getYears() + " years, "
                            + age.getMonths() + " months, "
                            + age.getDays() + " days old"
            );
        });
    }
}
