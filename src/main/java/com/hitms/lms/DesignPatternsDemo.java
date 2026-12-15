package com.hitms.lms;

import com.hitms.lms.factory.LibraryItemFactory;
import com.hitms.lms.model.LibraryItem;
import com.hitms.lms.observer.Loan;
import com.hitms.lms.service.LibraryDatabase;

/**
 * Lab 08 - wires the Singleton, Factory and Observer patterns together
 * in a single driver run, as required by Task 3.
 */
public class DesignPatternsDemo {

    /**
     * Runs the design patterns demonstration.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Task 1: Singleton - two references, one shared object.
        LibraryDatabase db1 = LibraryDatabase.getInstance();
        LibraryDatabase db2 = LibraryDatabase.getInstance();
        System.out.println("Same instance: " + (db1 == db2));

        // Task 2: Factory - create items without naming concrete classes.
        LibraryItem book = LibraryItemFactory.createLibraryItem("book", "Clean Code", "B-001");
        LibraryItem dvd = LibraryItemFactory.createLibraryItem("dvd", "The Matrix", "D-014");
        LibraryItem magazine =
                LibraryItemFactory.createLibraryItem("magazine", "National Geographic", "M-102");
        for (LibraryItem item : new LibraryItem[] {book, dvd, magazine}) {
            db1.addItem(item);
            System.out.println(item.getClass().getSimpleName() + " -> "
                    + item.getLoanPeriodDays() + " days");
        }
        System.out.println("Records in shared database: " + db2.recordCount());
        System.out.println("Found via db2: " + db2.findItem("D-014"));

        try {
            LibraryItemFactory.createLibraryItem("audiobook", "Dune", "A-001");
        } catch (IllegalArgumentException e) {
            System.out.println("Factory rejected unknown type: " + e.getMessage());
        }

        // Task 3: Observer - email and SMS observers on one overdue loan.
        Loan loan = new Loan(dvd, "Aziz Ahmed");
        loan.addObserver((item, memberName) -> System.out.println(
                "[EMAIL] " + memberName + ", please return '" + item + "' -- it is overdue."));
        loan.addObserver((item, memberName) -> System.out.println(
                "[SMS] Reminder: '" + item.getTitle() + "' is overdue, " + memberName + "."));
        loan.notifyOverdue();
    }
}