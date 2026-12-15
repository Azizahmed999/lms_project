package com.hitms.lms.observer;

import com.hitms.lms.model.LibraryItem;
import java.util.ArrayList;
import java.util.List;

/**
 * Lab 08 Task 3 - Observer pattern (subject side).
 *
 * <p>A Loan keeps a list of registered {@link LoanObserver}s. When the due
 * date passes, {@link #notifyOverdue()} alerts every observer. The Loan
 * does not know or care whether an observer sends an email, an SMS, or
 * writes a log entry.
 */
public class Loan {
    private final LibraryItem item;
    private final String memberName;
    private final List<LoanObserver> observers = new ArrayList<>();

    /**
     * Creates a loan of an item to a member.
     *
     * @param item borrowed item
     * @param memberName name of the borrowing member
     */
    public Loan(LibraryItem item, String memberName) {
        this.item = item;
        this.memberName = memberName;
    }

    /**
     * Registers an observer to be notified when this loan is overdue.
     *
     * @param observer observer to add
     */
    public void addObserver(LoanObserver observer) {
        observers.add(observer);
    }

    /** Alerts every registered observer that this loan is overdue. */
    public void notifyOverdue() {
        for (LoanObserver observer : observers) {
            observer.onOverdue(item, memberName);
        }
    }
}