
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookCrud {

    private static final String DRIVER_CLASS =
            "com.mysql.cj.jdbc.Driver";

    private static final String DB_URL =
            System.getenv("DB_URL");

    private static final String DB_USER =
            System.getenv("DB_USER");

    private static final String DB_PASSWORD =
            System.getenv("DB_PASSWORD");


    public static void main(String[] args) {

       if (DB_URL == null || DB_USER == null
                || DB_PASSWORD == null) {

            System.out.println("Database configuration is missing.");
            return;
        }
        try {
            Class.forName(DRIVER_CLASS);

            try (Connection connection =
                         DriverManager.getConnection(
                                 DB_URL, DB_USER, DB_PASSWORD)) {

                System.out.println("Database connected successfully");

                // CREATE: Insert books and capture their generated IDs
                int javaBookId = insertBook(
                        connection, "Java Programming",
                        "James Gosling", 650.00);

                insertBook(connection,
                        "Effective Java", "Joshua Bloch", 850.00);

                int cleanCodeId = insertBook(
                        connection, "Clean Code",
                        "Robert C. Martin", 750.00);

                // READ: Display all books
                System.out.println("\nAll Book Records:");
                displayBooks(connection);

                // UPDATE: Update Java Programming price
                updateBookPrice(connection, javaBookId, 700.00);

                System.out.println("\nAfter Updating Book Price:");
                displayBooks(connection);

                // DELETE: Delete Clean Code
                deleteBook(connection, cleanCodeId);

                System.out.println("\nAfter Deleting Book:");
                displayBooks(connection);
            }

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("Database operation failed.");
            e.printStackTrace();
        }
    }

    // CREATE: Insert a book and return its generated ID
    private static int insertBook(
            Connection connection,
            String title,
            String author,
            double price) throws SQLException {

        String sql = "INSERT INTO books (title, author, price) "
                + "VALUES (?, ?, ?)";

        try (PreparedStatement statement =
                     connection.prepareStatement(
                             sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, title);
            statement.setString(2, author);
            statement.setDouble(3, price);

            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {

                if (keys.next()) {
                    int bookId = keys.getInt(1);

                    System.out.println(
                            "Book inserted successfully. ID: " + bookId
                    );

                    return bookId;
                }
            }
        }

        throw new SQLException("Unable to retrieve generated book ID.");
    }


    // READ: Retrieve and display all book records
    private static void displayBooks(
            Connection connection) throws SQLException {

        String sql = "SELECT id, title, author, price FROM books";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql);

             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                System.out.println(
                        "ID: " + resultSet.getInt("id")
                                + ", Title: " + resultSet.getString("title")
                                + ", Author: " + resultSet.getString("author")
                                + ", Price: " + resultSet.getBigDecimal("price")
                );
            }
        }
    }

    // UPDATE: Change the price of an existing book
    private static void updateBookPrice(
            Connection connection,
            int bookId,
            double newPrice) throws SQLException {

        String sql = "UPDATE books SET price = ? WHERE id = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setDouble(1, newPrice);
            statement.setInt(2, bookId);

            int rowsUpdated = statement.executeUpdate();

            System.out.println(
                    rowsUpdated + " book record updated."
            );
        }
    }

    // DELETE: Remove a book using its ID
    private static void deleteBook(
            Connection connection,
            int bookId) throws SQLException {

        String sql = "DELETE FROM books WHERE id = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, bookId);

            int rowsDeleted = statement.executeUpdate();

            System.out.println(
                    rowsDeleted + " book record deleted."
            );
        }
    }
}
