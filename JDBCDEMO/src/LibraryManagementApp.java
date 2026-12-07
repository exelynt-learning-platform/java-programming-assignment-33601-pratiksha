
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class LibraryManagementApp {

    private static final String URL =
            System.getenv("DB_URL") != null
                    ? System.getenv("DB_URL")
                    : "jdbc:mysql://localhost:3306/jdbc_demo";

    private static final String USER = System.getenv("DB_USER");
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    public static void main(String[] args) {

        // Check database credentials before connecting.
        if (USER == null || PASSWORD == null) {
            System.out.println(
                    "Database credentials missing. "
                            + "Please configure DB_USER and DB_PASSWORD."
            );
            return;
        }

        // Try-with-resources automatically closes the connection
        // and scanner when the application finishes.
        try (Connection connection =
                     DriverManager.getConnection(URL, USER, PASSWORD);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connected to Library Database!");

            boolean running = true;

            while (running) {

                displayMenu();

                System.out.print("Enter your choice: ");
                String choice = scanner.nextLine().trim();

                try {
                    switch (choice) {

                        case "1":
                            addBook(connection, scanner);
                            break;

                        case "2":
                            viewAllBooks(connection);
                            break;

                        case "3":
                            updateBook(connection, scanner);
                            break;

                        case "4":
                            deleteBook(connection, scanner);
                            break;

                        case "5":
                            running = false;
                            System.out.println(
                                    "Thank you for using Library Management System!"
                            );
                            break;

                        default:
                            System.out.println(
                                    "Invalid choice. Please select 1 to 5."
                            );
                    }

                } catch (SQLException e) {
                    System.out.println("Database operation failed.");
                    System.out.println("SQL State: " + e.getSQLState());
                    System.out.println("Error: " + e.getMessage());

                } catch (NumberFormatException e) {
                    System.out.println(
                            "Invalid input. Please enter a valid number."
                    );

                } catch (IllegalArgumentException e) {
                    System.out.println("Input Error: " + e.getMessage());
                }
            }

        } catch (SQLException e) {
            System.out.println("Unable to connect to the database.");
            System.out.println("SQL State: " + e.getSQLState());
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Displays the available library management operations.
    private static void displayMenu() {

        System.out.println("\n=================================");
        System.out.println("     LIBRARY MANAGEMENT SYSTEM");
        System.out.println("=================================");
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Update Book");
        System.out.println("4. Delete Book");
        System.out.println("5. Exit");
        System.out.println("=================================");
    }

    // Inserts a new book using PreparedStatement.
    private static void addBook(
            Connection connection, Scanner scanner)
            throws SQLException {

        System.out.println("\n--- Add New Book ---");

        System.out.print("Enter book title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Enter author name: ");
        String author = scanner.nextLine().trim();

        System.out.print("Enter book price: ");
        double price = Double.parseDouble(scanner.nextLine().trim());

        validateBookDetails(title, author, price);

        // Parameterized INSERT query prevents SQL injection.
        String sql =
                "INSERT INTO books (title, author, price) VALUES (?, ?, ?)";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, title);
            statement.setString(2, author);
            statement.setDouble(3, price);

            int rowsInserted = statement.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Book added successfully!");
            }
        }
    }

    // Retrieves and displays all books from the database.
    private static void viewAllBooks(Connection connection)
            throws SQLException {

        System.out.println("\n--- All Books ---");

        // SELECT retrieves all available book records.
        String sql =
                "SELECT id, title, author, price FROM books ORDER BY id";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            printHeader();

            boolean found = false;

            while (resultSet.next()) {
                found = true;

                System.out.printf(
                        "%-5d | %-25s | %-20s | %.2f%n",
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("author"),
                        resultSet.getDouble("price")
                );
            }

            if (!found) {
                System.out.println("No books found in the library.");
            }
        }
    }

    // Updates an existing book based on its ID.
    private static void updateBook(
            Connection connection, Scanner scanner)
            throws SQLException {

        System.out.println("\n--- Update Book ---");

        System.out.print("Enter book ID to update: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Book ID must be greater than zero."
            );
        }

        System.out.print("Enter new title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Enter new author: ");
        String author = scanner.nextLine().trim();

        System.out.print("Enter new price: ");
        double price = Double.parseDouble(scanner.nextLine().trim());

        validateBookDetails(title, author, price);

        // UPDATE modifies the selected book using its ID.
        String sql =
                "UPDATE books SET title = ?, author = ?, price = ? "
                        + "WHERE id = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, title);
            statement.setString(2, author);
            statement.setDouble(3, price);
            statement.setInt(4, id);

            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Book updated successfully!");
            } else {
                System.out.println("Book ID not found.");
            }
        }
    }

    // Deletes a book using its ID.
    private static void deleteBook(
            Connection connection, Scanner scanner)
            throws SQLException {

        System.out.println("\n--- Delete Book ---");

        System.out.print("Enter book ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Book ID must be greater than zero."
            );
        }

        // DELETE removes only the record matching the supplied ID.
        String sql = "DELETE FROM books WHERE id = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            int rowsDeleted = statement.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Book deleted successfully!");
            } else {
                System.out.println("Book ID not found.");
            }
        }
    }

    // Validates book details before inserting or updating.
    private static void validateBookDetails(
            String title, String author, double price) {

        if (title.isEmpty()) {
            throw new IllegalArgumentException(
                    "Book title cannot be empty."
            );
        }

        if (author.isEmpty()) {
            throw new IllegalArgumentException(
                    "Author name cannot be empty."
            );
        }

        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException(
                    "Price must be a valid non-negative number."
            );
        }
    }

    // Prints the column headings for the book list.
    private static void printHeader() {

        System.out.printf(
                "%-5s | %-25s | %-20s | %s%n",
                "ID", "Title", "Author", "Price"
        );

        System.out.println(
                "-----------------------------------------------------------------------"
        );
    }
}
