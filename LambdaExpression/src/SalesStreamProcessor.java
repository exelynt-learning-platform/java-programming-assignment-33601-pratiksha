
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// Product class to store product details
class Product {

    private int id;
    private String name;
    private int quantitySold;
    private double price;

    // Constructor
    public Product(int id, String name, int quantitySold, double price) {
        this.id = id;
        this.name = name;
        this.quantitySold = quantitySold;
        this.price = price;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantitySold() {
        return quantitySold;
    }

    public double getPrice() {
        return price;
    }

    // Calculate product revenue
    public double getRevenue() {
        return quantitySold * price;
    }

    // Display product information
    @Override
    public String toString() {
        return "Product: " + name
                + ", Quantity Sold: " + quantitySold
                + ", Revenue: Rs. " + getRevenue();
    }
}

public class SalesStreamProcessor {

    public static void main(String[] args) {

        // Create a list of products
        List<Product> products = Arrays.asList(
                new Product(101, "Laptop", 15, 50000),
                new Product(102, "Mobile", 30, 20000),
                new Product(103, "Headphones", 50, 1500),
                new Product(104, "Keyboard", 20, 1000),
                new Product(105, "Monitor", 10, 12000)
        );

        // Define minimum quantity for top-selling products
        int minimumSales = 15;

        System.out.println("----- All Products -----");

        // Method reference to display products
        products.forEach(System.out::println);

        // Filter top-selling products and sort by revenue descending.
        // filter() and sorted() are intermediate operations.
        // collect() is a terminal operation.
        List<Product> topSellingProducts = products.stream()
                .filter(product -> product.getQuantitySold() >= minimumSales)
                .sorted(Comparator.comparingDouble(Product::getRevenue)
                        .reversed())
                .collect(Collectors.toList());

        System.out.println("\n----- Top Selling Products -----");

        // Method reference to print filtered products
        topSellingProducts.forEach(System.out::println);

        // Calculate average revenue using mapToDouble() and average().
        // average() returns OptionalDouble because the list may be empty.
        Optional<Double> averageRevenue = topSellingProducts.stream()
                .map(Product::getRevenue)
                .mapToDouble(Double::doubleValue)
                .average()
                .stream()
                .boxed()
                .findFirst();

        // Alternative simple approach using OptionalDouble
        double average = topSellingProducts.stream()
                .mapToDouble(Product::getRevenue)
                .average()
                .orElse(0.0);

        System.out.println("\nAverage Revenue: Rs. " + average);

        // Find highest revenue product.
        // max() returns Optional<Product>.
        Optional<Product> highestRevenueProduct =
                topSellingProducts.stream()
                        .max(Comparator.comparingDouble(Product::getRevenue));

        // Handle empty list using Optional
        highestRevenueProduct.ifPresentOrElse(
                product -> System.out.println(
                        "Highest Revenue Product: " + product.getName()
                                + " - Rs. " + product.getRevenue()
                ),
                () -> System.out.println("No products available")
        );

        // Handle empty list using Optional
        if (topSellingProducts.isEmpty()) {
            System.out.println("No top-selling products found.");
        }
    }
}
