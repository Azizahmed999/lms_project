package com.hitms.lms;

import com.hitms.lms.model.Book;
import com.hitms.lms.model.DVD;
import com.hitms.lms.model.LibraryItem;
import com.hitms.lms.model.Magazine;
import java.util.List;

/**
 * Lab 07 Task 2 - demonstrates runtime polymorphism.
 *
 * <p>One {@code List<LibraryItem>} holds a Book, a DVD and a Magazine.
 * Calling {@code getLoanPeriodDays()} on each element runs the correct
 * subclass implementation, decided at runtime by the actual object type.
 */
public class PolymorphismDemo {

    /**
     * Runs the polymorphism demonstration.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        List<LibraryItem> catalogue = List.of(
                new Book("Clean Code", "B-001", 3),
                new DVD("The Matrix", "D-014"),
                new Magazine("National Geographic", "M-102")
        );

        for (LibraryItem item : catalogue) {
            System.out.println(item + ": loan period = " + item.getLoanPeriodDays() + " days");
        }

        // The next line is left commented out on purpose:
        // LibraryItem untyped = new LibraryItem("Untyped Item", "X-000");
        // Compiler error: "LibraryItem is abstract; cannot be instantiated"
    }
}