package com.hitms.lms.model;

/**
 * Lab 07 - a DVD in the library catalogue.
 *
 * <p>A DVD is a {@link LibraryItem} with a shorter loan period than a book.
 */
public class DVD extends LibraryItem {

    /**
     * Creates a DVD.
     *
     * @param title DVD title
     * @param itemId unique id of the DVD, for example "D-014"
     */
    public DVD(String title, String itemId) {
        super(title, itemId);
    }

    /**
     * DVDs may be borrowed for one week.
     *
     * @return loan period of a DVD, in days
     */
    @Override
    public int getLoanPeriodDays() {
        return 7;
    }
}