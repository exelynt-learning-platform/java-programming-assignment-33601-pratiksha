
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class BookRecordManager {

    // File names used to store book records.
    private static final String TEXT_FILE = "books.txt";
    private static final String OBJECT_FILE = "books.dat";

    // ArrayList stores multiple Book objects.
    private static ArrayList<Book> books = new ArrayList<>();

    // Static nested Book class implementing Serializable.
    static class Book implements Serializable {

        private static final long serialVersionUID = 1L;

        private int bookId;
        private String title;
        private String author;

        // Constructor initializes book details.
        public Book(int bookId, String title, String author) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
        }

        // Getter methods access private fields.
        public int getBookId() {
            return bookId;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }

        // Displays book information.
        @Override
        public String toString() {
            return "Book ID: " + bookId
                    + " | Title: " + title
                    + " | Author: " + author;
        }
    }

    public static void main(String[] args) {

        // Scanner reads user input from the keyboard.
        try (Scanner scanner = new Scanner(System.in)) {

            // Load previously saved books when the program starts.
            loadBooks();

            int choice;

            do {
                System.out.println("\n===== BOOK RECORD MANAGER =====");
                System.out.println("1. Add Book");
                System.out.println("2. View Books");
                System.out.println("3. Save Books");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");

                choice = readInteger(scanner);

                switch (choice) {

                    case 1:
                        addBook(scanner);
                        break;

                    case 2:
                        viewBooks();
                        break;

                    case 3:
                        saveBooks();
                        break;

                    case 4:
                        // Save records automatically before exiting.
                        saveBooks();
                        System.out.println("Thank you! Exiting Book Record Manager.");
                        break;

                    default:
                        System.out.println("Invalid choice. Please select 1 to 4.");
                }

            } while (choice != 4);

        }
    }

    // Reads an integer safely from user input.
    private static int readInteger(Scanner scanner) {

        while (true) {
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    // Adds a new book record to the ArrayList.
    private static void addBook(Scanner scanner) {

        System.out.print("Enter Book ID: ");
        int id = readInteger(scanner);

        // Check for duplicate book IDs.
        for (Book book : books) {
            if (book.getBookId() == id) {
                System.out.println("Book ID already exists.");
                return;
            }
        }

        System.out.print("Enter Book Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Author Name: ");
        String author = scanner.nextLine();

        // Create a new Book object and add it to the collection.
        Book book = new Book(id, title, author);
        books.add(book);

        System.out.println("Book added successfully.");
    }

    // Displays all books stored in the ArrayList.
    private static void viewBooks() {

        System.out.println("\n===== BOOK RECORDS =====");

        if (books.isEmpty()) {
            System.out.println("No book records available.");
            return;
        }

        for (Book book : books) {
            System.out.println(book);
        }

        System.out.println("Total books: " + books.size());
    }

    // Saves records into a text file and a serialized file.
    private static void saveBooks() {

        saveAsText();
        saveAsObjects();
    }

    // Writes book details into books.txt using BufferedWriter.
    private static void saveAsText() {

        // try-with-resources automatically closes the writer.
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(TEXT_FILE))) {

            for (Book book : books) {

                writer.write("Book ID: " + book.getBookId());
                writer.newLine();

                writer.write("Title: " + book.getTitle());
                writer.newLine();

                writer.write("Author: " + book.getAuthor());
                writer.newLine();

                writer.newLine();
            }

            System.out.println("Books saved successfully to " + TEXT_FILE);

        } catch (IOException e) {
            System.err.println("Error saving text file: " + e.getMessage());
        }
    }

    // Serializes the complete ArrayList into books.dat.
    private static void saveAsObjects() {

        // FileOutputStream writes bytes into the file.
        // ObjectOutputStream serializes Java objects.
        try (ObjectOutputStream output =
                     new ObjectOutputStream(new FileOutputStream(OBJECT_FILE))) {

            output.writeObject(books);

            System.out.println("Books serialized successfully to " + OBJECT_FILE);

        } catch (IOException e) {
            System.err.println("Error serializing books: " + e.getMessage());
        }
    }

    // Loads previously serialized book records.
    private static void loadBooks() {

        File file = new File(OBJECT_FILE);

        // Check whether the serialized file exists.
        if (!file.exists()) {
            System.out.println("No previous book records found. Starting fresh.");
            return;
        }

        // ObjectInputStream reads serialized Java objects.
        try (ObjectInputStream input =
                     new ObjectInputStream(new FileInputStream(file))) {

            // Convert the stored object back into an ArrayList of Book objects.
            @SuppressWarnings("unchecked")
            ArrayList<Book> savedBooks =
                    (ArrayList<Book>) input.readObject();

            books = savedBooks;

            System.out.println("Previous book records loaded successfully.");

        } catch (IOException e) {
            System.err.println("Error loading book records: " + e.getMessage());

        } catch (ClassNotFoundException e) {
            System.err.println("Book class not found: " + e.getMessage());
        }
    }
}

/*
 * Concepts Used:
 *
 * 1. ArrayList:
 *    Stores multiple Book objects dynamically.
 *
 * 2. Encapsulation:
 *    Book fields are private and accessed using getters.
 *
 * 3. Serializable:
 *    Allows Book objects to be converted into byte streams.
 *
 * 4. BufferedWriter:
 *    Writes book records into a text file.
 *
 * 5. ObjectOutputStream:
 *    Serializes book objects into books.dat.
 *
 * 6. ObjectInputStream:
 *    Deserializes book objects from books.dat.
 *
 * 7. File:
 *    Checks whether the serialized file exists.
 *
 * 8. IOException:
 *    Handles file reading and writing errors.
 *
 * 9. ClassNotFoundException:
 *    Handles errors when a serialized object's class is unavailable.
 *
 * 10. try-with-resources:
 *     Automatically closes file streams and Scanner.
 *
 * 11. Modular programming:
 *     Separate methods handle adding, viewing, saving and loading records.
 */
