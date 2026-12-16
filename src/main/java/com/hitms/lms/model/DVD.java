package com.hitms.lms.model;

/**
 * A DVD in the library catalogue.
 *
 * <p>A DVD is a {@link LibraryItem} with a loan period of 7 days,
 * shorter than a book. Added in Lab 07.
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
     * @return loan period of a DVD: 7 days
     */
    @Override
    public int getLoanPeriodDays() {
        return 7;
    }
}