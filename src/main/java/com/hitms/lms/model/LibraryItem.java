package com.hitms.lms.model;

/**
 * Abstract base class for every item the library lends.
 *
 * <p>Book, DVD and Magazine all share a title and an item id, but each type
 * has its own loan period. That difference is expressed with the abstract
 * method {@link #getLoanPeriodDays()}, which every subclass must implement
 * (Book 14 days, DVD 7 days, Magazine 3 days). Because this class is
 * abstract, it cannot be instantiated directly. Added in Lab 07.
 */
public abstract class LibraryItem {
    protected final String title;
    protected final String itemId;

    /**
     * Creates a library item.
     *
     * @param title title of the item
     * @param itemId unique id of the item, for example "B-001"
     */
    protected LibraryItem(String title, String itemId) {
        this.title = title;
        this.itemId = itemId;
    }

    /**
     * Returns how many days this item type may be borrowed for.
     *
     * @return loan period in days for this item type
     */
    public abstract int getLoanPeriodDays();

    /**
     * Returns the title of this item.
     *
     * @return item title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the unique id of this item.
     *
     * @return item id
     */
    public String getItemId() {
        return itemId;
    }

    @Override
    public String toString() {
        return title + " (" + itemId + ")";
    }
}