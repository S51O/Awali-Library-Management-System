
package SearchBook.Presentation;

import java.util.List;
import java.util.Scanner;
import SearchBook.Business.SearchBookService;
import SearchBook.Data.Book;


/**
 * Presentation layer for searching books.
 */
public class SearchOp {


    private final SearchBookService searchBookService;
    private final Scanner scanner;


    public SearchOp() {
        searchBookService = new SearchBookService();
        scanner = new Scanner(System.in);
    }

    /**
     * Gets the search keyword and displays matching books.
     */
    public void searchBook() {

        System.out.println("===== Search Book =====");
        System.out.print("Enter book ID, title, author, or ISBN: ");

        String keyword = scanner.nextLine();
        if (keyword.trim().isEmpty()) {
            System.out.println("Please enter a search keyword.");
            return;
        }

        List<Book> results =
                searchBookService.searchBook(keyword);

        if (results.isEmpty()) {
            System.out.println("No books found.");
        } else {

            System.out.println("\nSearch Results:");

            for (Book book : results) {

                System.out.println("-------------------------");
                System.out.println("Book ID: " + book.getBookId());
                System.out.println("Title: " + book.getTitle());
                System.out.println("Author: " + book.getAuthor());
                System.out.println("ISBN: " + book.getIsbn());

                System.out.println(
                        "Availability: " +
                        (book.isAvailable() ? "Available" : "Borrowed")
                );
            }
        }
    }
}
