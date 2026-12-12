
package ReturnBook.data;

import BorrowBook.DataLayer.BookRepository;
import BorrowBook.DataLayer.LoanRecordRepository;
import BorrowBook.Models.Book;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Handles data operations for the Return Book use case.
 * Uses the shared book and loan repositories.
 */
public class ReturnRepository {

    private final BookRepository bookRepository;
    private final LoanRecordRepository loanRepository;

    /**
     * Initializes the shared repositories.
     */
    public ReturnRepository() {
        bookRepository = new BookRepository();
        loanRepository = new LoanRecordRepository();
    }

    /**
     * Finds a book using its ID.
     */
    public Book getBookById(int bookId) {
        return bookRepository.getBookById(bookId);
    }

    /**
     * Checks whether the member has an active loan.
     */
    public boolean hasActiveLoan(int memberId, int bookId)
            throws IOException {

        return loanRepository.findActiveLoan(memberId, bookId);
    }

    /**
     * Records the return date of the borrowed book.
     */
    public boolean markLoanReturned(
            int memberId, int bookId, String returnDate)
            throws IOException {

        return loanRepository.markLoanReturned(
                memberId, bookId, returnDate);
    }

    /**
     * Updates the book availability to true.
     */
    public boolean updateBookAvailability(int bookId)
            throws IOException {

        return bookRepository.updateBookAsAvailable(bookId);
    }
    /**
 * Updates the loan record and book availability.
 * Restores the original files if either update fails.
 */
public boolean completeReturn(
        int memberId, int bookId, String returnDate)
        throws IOException {

    Path loansPath =
            Path.of("src/BorrowBook/DataLayer/loans");

    Path booksPath =
            Path.of("src/BorrowBook/DataLayer/book");

    // Back up the original records.
    byte[] originalLoans = Files.readAllBytes(loansPath);
    byte[] originalBooks = Files.readAllBytes(booksPath);

    try {
        if (markLoanReturned(memberId, bookId, returnDate)
                && updateBookAvailability(bookId)) {
            return true;
        }
    } catch (IOException | RuntimeException e) {
        try {
            restoreRecords(loansPath, booksPath,
                    originalLoans, originalBooks);
        } catch (IOException rollbackError) {
            e.addSuppressed(rollbackError);
            throw new IOException(
                    "Return failed and rollback was incomplete.", e);
        }

        throw e;
    }

    restoreRecords(loansPath, booksPath,
            originalLoans, originalBooks);

    return false;
}

/**
 * Restores both files to their original state.
 */
private void restoreRecords(
        Path loansPath, Path booksPath,
        byte[] originalLoans, byte[] originalBooks)
        throws IOException {

    IOException failure = null;

    try {
        Files.write(loansPath, originalLoans);
    } catch (IOException e) {
        failure = e;
    }

    try {
        Files.write(booksPath, originalBooks);
    } catch (IOException e) {
        if (failure == null) {
            failure = e;
        } else {
            failure.addSuppressed(e);
        }
    }

    if (failure != null) {
        throw new IOException(
                "Unable to restore all original records.", failure);
    }
}
}

