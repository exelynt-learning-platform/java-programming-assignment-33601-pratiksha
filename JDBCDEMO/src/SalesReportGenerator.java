
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class SalesReportGenerator {

    private static final String URL =
            System.getenv("DB_URL") != null
                    ? System.getenv("DB_URL")
                    : "jdbc:mysql://localhost:3306/jdbc_demo";

    private static final String USER = System.getenv("DB_USER");
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    public static void main(String[] args) {

        if (USER == null || PASSWORD == null) {
            System.out.println("Please configure DB_USER and DB_PASSWORD.");
            return;
        }

        try (Connection connection =
                     DriverManager.getConnection(URL, USER, PASSWORD);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("========== SALES REPORT ==========");

            // Report 1: Display all products.
            displayAllProducts(connection);

            // Get minimum price from the user.
            System.out.print("\nEnter minimum product price: ");
            double minimumPrice = scanner.nextDouble();

            // Report 2: Display products above the given price.
            displayProductsAbovePrice(connection, minimumPrice);

            // Report 3: Display total product value grouped by category.
            displayCategoryTotals(connection);

        } catch (SQLException e) {
            System.out.println("Database operation failed.");
            System.out.println("SQL State: " + e.getSQLState());
            System.out.println("Error: " + e.getMessage());

        } catch (java.util.InputMismatchException e) {
            System.out.println("Please enter a valid numeric price.");
        }
    }

    // Displays every product from the products table.
    private static void displayAllProducts(Connection connection)
            throws SQLException {

        String sql = "SELECT id, name, category, price FROM products";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            System.out.println("\n--- All Products ---");
            printHeader();

            while (resultSet.next()) {
                printProduct(resultSet);
            }
        }
    }

    // Uses a parameterized query to find products above a given price.
    private static void displayProductsAbovePrice(
            Connection connection, double minimumPrice)
            throws SQLException {

        String sql = "SELECT id, name, category, price "
                + "FROM products WHERE price > ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            // Set the minimum price securely using PreparedStatement.
            statement.setDouble(1, minimumPrice);

            try (ResultSet resultSet = statement.executeQuery()) {

                System.out.println("\n--- Products Above "
                        + minimumPrice + " ---");
                printHeader();

                while (resultSet.next()) {
                    printProduct(resultSet);
                }
            }
        }
    }

    // Groups products by category and calculates total price and count.
    private static void displayCategoryTotals(Connection connection)
            throws SQLException {

        String sql = "SELECT category, COUNT(*) AS total_products, "
                + "SUM(price) AS total_value "
                + "FROM products "
                + "GROUP BY category "
                + "ORDER BY category";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            System.out.println("\n--- Category-wise Totals ---");

            System.out.printf("%-20s | %-15s | %-15s%n",
                    "Category", "Total Products", "Total Value");

            System.out.println(
                    "------------------------------------------------------");

            while (resultSet.next()) {

                System.out.printf("%-20s | %-15d | %-15.2f%n",
                        resultSet.getString("category"),
                        resultSet.getInt("total_products"),
                        resultSet.getDouble("total_value"));
            }
        }
    }

    // Prints the required product report header.
    private static void printHeader() {

        System.out.printf("%-5s | %-20s | %-15s | %-10s%n",
                "ID", "Name", "Category", "Price");

        System.out.println(
                "----------------------------------------------------------");
    }

    // Formats each product as ID | Name | Category | Price.
    private static void printProduct(ResultSet resultSet)
            throws SQLException {

        System.out.printf("%-5d | %-20s | %-15s | %-10.2f%n",
                resultSet.getInt("id"),
                resultSet.getString("name"),
                resultSet.getString("category"),
                resultSet.getDouble("price"));
    }
}
