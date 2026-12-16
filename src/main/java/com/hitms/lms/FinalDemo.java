package com.hitms.lms;

import com.hitms.lms.exception.BookUnavailableException;
import com.hitms.lms.factory.LibraryItemFactory;
import com.hitms.lms.model.LibraryItem;
import com.hitms.lms.observer.Loan;
import com.hitms.lms.service.FineCalculator;
import com.hitms.lms.service.LibraryDatabase;
import com.hitms.lms.service.LibraryService;

/**
 * Lab 14 - final integration demonstration of the complete Library
 * Management System built across Labs 01-13.
 *
 * <p>One end-to-end run: an item is created through the factory, stored
 * in the shared singleton database, added to the catalogue, issued,
 * returned, and finally an overdue loan triggers the observer
 * notifications and a fine calculation.
 *
 * @author Aziz Ahmed (24BSSW044)
 * @version 1.0
 */
public class FinalDemo {

    /**
     * Runs the final end-to-end demonstration.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("=== LMS Final Integration Demo (Lab 14) ===");

        LibraryItem book =
                LibraryItemFactory.createLibraryItem("book", "Clean Code", "B-001");
        LibraryDatabase database = LibraryDatabase.getInstance();
        database.addItem(book);
        System.out.println("Added to library: " + book
                + " (loan period " + book.getLoanPeriodDays() + " days)");
        System.out.println("Records in shared database: " + database.recordCount());

        LibraryService service = new LibraryService();
        System.out.println("Catalogue copies of 'Clean Code': "
                + service.addBook("Clean Code", 2));
        try {
            System.out.println("Issued to Aziz Ahmed, copies left: "
                    + service.issueBook("Clean Code"));
            System.out.println("Returned by Aziz Ahmed, copies now: "
                    + service.returnBook("Clean Code"));
            service.issueBook("Unknown Title");
        } catch (BookUnavailableException e) {
            System.out.println("Handled correctly: " + e.getMessage());
        }

        Loan loan = new Loan(book, "Aziz Ahmed");
        loan.addObserver((item, memberName) -> System.out.println(
                "[EMAIL] " + memberName + ", please return '" + item + "' -- it is overdue."));
        loan.addObserver((item, memberName) -> System.out.println(
                "[SMS] Reminder: '" + item.getTitle() + "' is overdue, " + memberName + "."));
        loan.notifyOverdue();

        FineCalculator fineCalculator = new FineCalculator();
        System.out.println("Fine for 15 days overdue: Rs "
                + fineCalculator.calculateFine(15));
        System.out.println("=== Demo complete ===");
    }
}