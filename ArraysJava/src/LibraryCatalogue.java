
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.Map;

public class LibraryCatalogue {

    public static void main(String[] args) {

        // 1D array: stores the price of each book.
        // The position of each price matches the position of its title.
        double[] bookPrices = {450.00, 350.00, 600.00, 250.00};

        // 2D array: stores copies available at each branch.
        // Each row represents a branch; each column represents a book.
        int[][] branchCopies = {
                {5, 3, 4, 6},  // Branch 1
                {2, 4, 3, 5}   // Branch 2
        };

        // ArrayList<String>: stores book titles.
        // Generics ensure that only String values can be added.
        ArrayList<String> bookTitles = new ArrayList<>();

        bookTitles.add("Java Programming");
        bookTitles.add("Clean Code");
        bookTitles.add("Database Systems");
        bookTitles.add("Web Development");

        // HashSet<String>: stores unique genres.
        // Duplicate genre values are automatically ignored.
        HashSet<String> genres = new HashSet<>();

        genres.add("Programming");
        genres.add("Software Engineering");
        genres.add("Database");
        genres.add("Programming"); // Duplicate is not added.

        // HashMap<Integer, String>: maps book ID to book title.
        // Integer is the key type and String is the value type.
        HashMap<Integer, String> bookMap = new HashMap<>();

        bookMap.put(101, "Java Programming");
        bookMap.put(102, "Clean Code");
        bookMap.put(103, "Database Systems");
        bookMap.put(104, "Web Development");

        // Queue<String>: stores reservation requests in FIFO order.
        // LinkedList is used as the Queue implementation.
        Queue<String> reservations = new LinkedList<>();

        reservations.add("Reservation for Java Programming");
        reservations.add("Reservation for Clean Code");
        reservations.add("Reservation for Web Development");

        // Display book titles using an Iterator.
        System.out.println("===== BOOK TITLES =====");

        Iterator<String> titleIterator = bookTitles.iterator();

        while (titleIterator.hasNext()) {
            String title = titleIterator.next();
            System.out.println(title);
        }

        // Display unique genres using an enhanced for-each loop.
        System.out.println("\n===== UNIQUE GENRES =====");

        for (String genre : genres) {
            System.out.println(genre);
        }

        // Display book ID and title mapping using for-each.
        // Map.Entry<Integer, String> keeps key and value types safe.
        System.out.println("\n===== BOOK ID MAPPING =====");

        for (Map.Entry<Integer, String> entry : bookMap.entrySet()) {
            System.out.println(
                    "Book ID: " + entry.getKey()
                            + " | Title: " + entry.getValue()
            );
        }

        // Display book prices using an indexed loop.
        System.out.println("\n===== BOOK PRICES =====");

        for (int i = 0; i < bookPrices.length; i++) {
            System.out.println(
                    bookTitles.get(i) + " : Rs. " + bookPrices[i]
            );
        }

        // Display copies available at each branch.
        System.out.println("\n===== BRANCH-WISE COPIES =====");

        int totalCopies = 0;

        for (int branch = 0; branch < branchCopies.length; branch++) {
            System.out.println("Branch " + (branch + 1) + ":");

            for (int book = 0; book < branchCopies[branch].length; book++) {
                int copies = branchCopies[branch][book];
                totalCopies += copies;

                System.out.println(
                        "  " + bookTitles.get(book) + " : " + copies + " copies"
                );
            }
        }

        // Display reservations using an Iterator.
        System.out.println("\n===== RESERVATION REQUESTS =====");

        Iterator<String> reservationIterator = reservations.iterator();

        while (reservationIterator.hasNext()) {
            System.out.println(reservationIterator.next());
        }

        // Summary of the library catalogue.
        double totalPrice = 0;

        for (double price : bookPrices) {
            totalPrice += price;
        }

        double averagePrice = totalPrice / bookPrices.length;

        System.out.println("\n===== LIBRARY SUMMARY =====");
        System.out.println("Total books listed: " + bookTitles.size());
        System.out.println("Number of unique genres: " + genres.size());
        System.out.println("Total book ID records: " + bookMap.size());
        System.out.println("Total copies across branches: " + totalCopies);
        System.out.printf("Average book price: Rs. %.2f%n", averagePrice);
        System.out.println("Pending reservations: " + reservations.size());
    }
}
