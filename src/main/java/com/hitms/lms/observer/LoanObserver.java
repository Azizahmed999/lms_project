package com.hitms.lms.observer;

import com.hitms.lms.model.LibraryItem;

/**
 * Lab 08 Task 3 - Observer pattern (observer side).
 *
 * <p>Anything that wants to be told about an overdue loan implements this
 * interface. It is a functional interface, so a lambda expression can act
 * as an observer without writing a whole class.
 */
@FunctionalInterface
public interface LoanObserver {

    /**
     * Called when a loan becomes overdue.
     *
     * @param item the overdue item
     * @param memberName name of the member who borrowed it
     */
    void onOverdue(LibraryItem item, String memberName);
}