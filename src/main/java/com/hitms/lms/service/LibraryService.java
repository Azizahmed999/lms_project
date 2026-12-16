package com.hitms.lms.service;

import com.hitms.lms.exception.BookUnavailableException;
import com.hitms.lms.model.Member;
import java.util.HashMap;
import java.util.Map;

/**
 * Member lookup and book issuing service for the Library Management System.
 *
 * <p>The service keeps a small in-memory catalogue that maps each book
 * title to the number of copies currently available. Callers add copies
 * with {@link #addBook(String, int)}, issue one copy with
 * {@link #issueBook(String)} and return one copy with
 * {@link #returnBook(String)}. Issuing a title that is unknown or has no
 * copies left fails with a {@link BookUnavailableException}, so callers
 * must handle that case.
 *
 * <p>History: the member lookup methods come from Labs 03-05, the
 * catalogue methods were added in Lab 09 for JUnit 5 testing, and the
 * Javadoc was completed in Lab 12 for the generated API documentation.
 *
 * @author Aziz Ahmed (24BSSW044)
 * @version 1.0
 */
public class LibraryService {
    private final Map<String, Integer> catalogue = new HashMap<>();

    /**
     * Adds copies of a book to the catalogue.
     *
     * @param title title of the book
     * @param copies number of copies to add
     * @return total copies of this title now available
     */
    public int addBook(String title, int copies) {
        catalogue.merge(title, copies, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Issues one copy of a book from the catalogue.
     *
     * @param title title of the book to issue
     * @return copies of this title left after issuing
     * @throws BookUnavailableException when the title is unknown or has
     *         no copies available
     */
    public int issueBook(String title) throws BookUnavailableException {
        if (catalogue.getOrDefault(title, 0) <= 0) {
            throw new BookUnavailableException("'" + title + "' has no copies available.");
        }
        catalogue.merge(title, -1, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Returns one copy of a book to the catalogue.
     *
     * @param title title of the returned book
     * @return copies of this title now available
     */
    public int returnBook(String title) {
        catalogue.merge(title, 1, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Legacy overload kept for the Lab 03/04 demos: issues one copy from a
     * caller-supplied copy count instead of the catalogue. New code should
     * use {@link #issueBook(String)}, which updates the catalogue itself.
     *
     * @param availableCopies copies currently available
     * @param title title of the book
     * @return copies left after issuing
     * @throws BookUnavailableException when no copy is available
     */
    public int issueBook(int availableCopies, String title) throws BookUnavailableException {
        if (availableCopies <= 0) {
            throw new BookUnavailableException("Book '" + title + "' is not available.");
        }
        return availableCopies - 1;
    }

    /**
     * Finds a member by id. Sample data only: id 1 is Aziz Ahmed and every
     * other id returns null; there is no member database yet.
     *
     * @param id member id to find
     * @return the member, or null when the id is unknown
     */
    public Member findMemberById(int id) {
        if (id == 1) {
            return new Member(1, "Aziz Ahmed");
        }
        return null;
    }

    /**
     * Finds a member by name. Sample data only: "Aziz Ahmed" is the only
     * known member and every other name returns null.
     *
     * @param name member name to find
     * @return the member, or null when the name is unknown
     */
    public Member findMemberByName(String name) {
        if ("Aziz Ahmed".equals(name)) {
            return new Member(1, "Aziz Ahmed");
        }
        return null;
    }
}