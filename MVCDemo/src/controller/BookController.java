
package controller;

import model.Book;
import view.BookView;

// Controller manages communication between Model and View.
public class BookController {

    private Book model;
    private BookView view;

    public BookController(Book model, BookView view) {
        this.model = model;
        this.view = view;
    }

    // Update the book information in the Model.
    public void updateBookDetails(String title, String author) {
        model.setTitle(title);
        model.setAuthor(author);
    }

    // Refresh the View with the latest Model data.
    public void displayBook() {
        view.displayBookDetails(model);
    }

    public static void main(String[] args) {

        // Step 1: Create Model object.
        Book book = new Book("Java Basics", "James Gosling");

        // Step 2: Create View object.
        BookView view = new BookView();

        // Step 3: Create Controller object.
        BookController controller = new BookController(book, view);

        // Step 4: Display original book details.
        System.out.println("Before Update:");
        controller.displayBook();

        // Step 5: Controller updates Model data.
        controller.updateBookDetails(
                "Advanced Java Programming",
                "Herbert Schildt"
        );

        // Step 6: Controller refreshes View.
        System.out.println("\nAfter Update:");
        controller.displayBook();
    }
}
