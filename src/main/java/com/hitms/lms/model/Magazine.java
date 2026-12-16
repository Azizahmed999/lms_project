package com.hitms.lms.model;

/**
 * A magazine in the library catalogue.
 *
 * <p>A magazine is a {@link LibraryItem} with the shortest loan period,
 * 3 days, because new issues arrive frequently. Added in Lab 07.
 */
public class Magazine extends LibraryItem {

    /**
     * Creates a magazine.
     *
     * @param title magazine title
     * @param itemId unique id of the magazine, for example "M-102"
     */
    public Magazine(String title, String itemId) {
        super(title, itemId);
    }

    /**
     * Magazines may be borrowed for three days.
     *
     * @return loan period of a magazine: 3 days
     */
    @Override
    public int getLoanPeriodDays() {
        return 3;
    }
}