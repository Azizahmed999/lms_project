package com.hitms.lms.service;

import com.hitms.lms.exception.BookUnavailableException;
import com.hitms.lms.model.Member;
import java.util.HashMap;
import java.util.Map;

/**
 * Lab 03/04/05 - member lookup and book issuing service for the LMS.
 *
 * <p>Lab 09 adds a small in-memory catalogue (title to copies available)
 * with addBook / issueBook / returnBook, so the service logic can be
 * unit-tested with JUnit 5. The earlier methods are kept unchanged.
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
     * Issues one copy of a book if a copy is available (Lab 03/04 version).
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
     * Finds a member by id (Lab 05 branch demo - sample data only).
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
     * Finds a member by name (added on feature/add-member-lookup).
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