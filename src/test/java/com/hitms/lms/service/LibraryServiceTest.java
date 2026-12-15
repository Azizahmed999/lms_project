package com.hitms.lms.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.hitms.lms.exception.BookUnavailableException;
import org.junit.jupiter.api.Test;

/**
 * Lab 09 - JUnit 5 unit tests for {@link LibraryService}.
 *
 * <p>Each test creates a fresh service, so tests are independent and can
 * run in any order. The last three tests are edge cases: issuing with
 * zero copies, issuing a title that was never added, and issuing the
 * very last copy.
 */
class LibraryServiceTest {

    @Test
    void addBookIncreasesCopies() {
        LibraryService service = new LibraryService();
        assertEquals(3, service.addBook("Clean Code", 3));
    }

    @Test
    void addBookAccumulatesCopies() {
        LibraryService service = new LibraryService();
        service.addBook("Clean Code", 2);
        assertEquals(5, service.addBook("Clean Code", 3));
    }

    @Test
    void issueBookDecreasesCopies() throws BookUnavailableException {
        LibraryService service = new LibraryService();
        service.addBook("Clean Code", 2);
        assertEquals(1, service.issueBook("Clean Code"));
    }

    @Test
    void returnBookIncreasesCopies() throws BookUnavailableException {
        LibraryService service = new LibraryService();
        service.addBook("Clean Code", 1);
        service.issueBook("Clean Code");
        assertEquals(1, service.returnBook("Clean Code"));
    }

    @Test
    void issueBookThrowsWhenUnavailable() {
        LibraryService service = new LibraryService();
        service.addBook("Clean Code", 0);
        assertThrows(BookUnavailableException.class, () -> service.issueBook("Clean Code"));
    }

    @Test
    void issueUnknownBookThrows() {
        LibraryService service = new LibraryService();
        assertThrows(BookUnavailableException.class, () -> service.issueBook("Never Added"));
    }

    @Test
    void issueLastCopyThenNextIssueThrows() throws BookUnavailableException {
        LibraryService service = new LibraryService();
        service.addBook("Clean Code", 1);
        assertEquals(0, service.issueBook("Clean Code"));
        assertThrows(BookUnavailableException.class, () -> service.issueBook("Clean Code"));
    }
}