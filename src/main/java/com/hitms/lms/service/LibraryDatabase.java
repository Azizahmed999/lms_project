package com.hitms.lms.service;

import com.hitms.lms.model.LibraryItem;
import java.util.HashMap;
import java.util.Map;

/**
 * Lab 08 Task 1 - Singleton pattern.
 *
 * <p>The whole application shares one in-memory catalogue. The constructor
 * is private, so the only way to get the database is {@link #getInstance()},
 * which creates it lazily on first use and returns the same object forever
 * after. The method is synchronized so two threads cannot create two
 * instances at the same moment.
 */
public class LibraryDatabase {
    private static LibraryDatabase instance;
    private final Map<String, LibraryItem> records = new HashMap<>();

    private LibraryDatabase() {
    }

    /**
     * Returns the single shared database instance, creating it if needed.
     *
     * @return the one and only LibraryDatabase
     */
    public static synchronized LibraryDatabase getInstance() {
        if (instance == null) {
            instance = new LibraryDatabase();
        }
        return instance;
    }

    /**
     * Stores an item in the catalogue under its item id.
     *
     * @param item item to store
     */
    public void addItem(LibraryItem item) {
        records.put(item.getItemId(), item);
    }

    /**
     * Looks up an item by its id.
     *
     * @param itemId id to search for
     * @return the item, or null when the id is unknown
     */
    public LibraryItem findItem(String itemId) {
        return records.get(itemId);
    }

    /**
     * Returns how many items are stored in the catalogue.
     *
     * @return number of stored items
     */
    public int recordCount() {
        return records.size();
    }
}