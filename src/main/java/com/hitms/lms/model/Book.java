package com.hitms.lms.model;

/**
 * Lab 03 LMS model, extended in Lab 07 - one book in the library.
 *
 * <p>Since Lab 07 a Book is a {@link LibraryItem}: it inherits the title and
 * item id from the abstract base class and provides its own loan period.
 */
public class Book extends LibraryItem {
    private int availableCopies;

    /**
     * Creates a book with its title, item id and copy count.
     *
     * @param title book title
     * @param itemId unique id of the book, for example "B-001"
     * @param availableCopies copies available to issue
     */
    public Book(String title, String itemId, int availableCopies) {
        super(title, itemId);
        this.availableCopies = availableCopies;
    }

    /**
     * Creates a book with its title and copy count (Lab 03 constructor,
     * kept so earlier code keeps working unchanged).
     *
     * @param title book title
     * @param availableCopies copies available to issue
     */
    public Book(String title, int availableCopies) {
        this(title, "B-000", availableCopies);
    }

    /**
     * Creates a book with its title and item id, with one copy available.
     * Used by the Lab 08 factory, which creates items by type name.
     *
     * @param title book title
     * @param itemId unique id of the book, for example "B-001"
     */
    public Book(String title, String itemId) {
        this(title, itemId, 1);
    }

    /**
     * Books may be borrowed for two weeks.
     *
     * @return loan period of a book, in days
     */
    @Override
    public int getLoanPeriodDays() {
        return 14;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }
}