
package view;

import model.Book;

// View class displays the book details.
public class BookView {

    public void displayBookDetails(Book book) {

        System.out.println("----- Book Details -----");
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("------------------------");
    }
}
