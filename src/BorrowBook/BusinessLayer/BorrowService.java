package BorrowBook.BusinessLayer;

import BorrowBook.DataLayer.BookRepository;
import BorrowBook.DataLayer.LoanRecordRepository;
import BorrowBook.Models.Book;
import model.LoanRecord;
import java.time.LocalDate;
import java.io.IOException;
import java.util.List;

public class BorrowService {

    private final BookRepository bookRepository;
    private final LoanRecordRepository loanRepository;
    private final BorrowValidator validator;

    public BorrowService() {
        bookRepository = new BookRepository();
        loanRepository = new LoanRecordRepository();
        validator = new BorrowValidator();
    }

    /**
     * Borrows a book after validating the IDs
     * and checking book availability.
     */
    public String borrowBook(int memberId, int bookId) {

        // Validate input IDs
        if (memberId <= 0 || bookId <= 0) {
            return "Invalid member ID or book ID.";
        }

        Book book = bookRepository.getBookById(bookId);

        if (book == null || !validator.isBookAvailable(book)) {
            return "book is not available.";
        }

        LoanRecord loan = new LoanRecord(
                memberId,
                bookId,
                LocalDate.now().toString()
        );

        // Check book status update
        if (!bookRepository.updateBookStatus(bookId)) {
            return "Error updating book status.";
        }

        // Check loan record saving
        if (!loanRepository.saveLoanRecord(loan)) {

            // Restore availability if saving fails
            try {
                if (!bookRepository.updateBookAsAvailable(bookId)) {
                    return "Error restoring book availability.";
                }
            } catch (IOException e) {
                return "Error restoring book availability.";
            }

            return "Error saving loan record.";
        }

        return "book borrowed successfully.";
    }

    /**
     * Returns all books in the library.
     */
    public List<Book> getAllBooks() {
        return bookRepository.getAllBooks();
    }
}