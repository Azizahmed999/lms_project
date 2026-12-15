package com.hitms.lms.factory;

import com.hitms.lms.model.Book;
import com.hitms.lms.model.DVD;
import com.hitms.lms.model.LibraryItem;
import com.hitms.lms.model.Magazine;

/**
 * Lab 08 Task 2 - Factory pattern.
 *
 * <p>Calling code asks for an item by type name and receives a
 * {@link LibraryItem}. It never needs to know which concrete subclass was
 * created, so adding a new item type later means changing only this class.
 */
public class LibraryItemFactory {

    private LibraryItemFactory() {
    }

    /**
     * Creates the correct LibraryItem subclass for the given type name.
     *
     * @param itemType "book", "dvd" or "magazine" (case-insensitive)
     * @param title title of the new item
     * @param itemId unique id of the new item
     * @return the created item, as a LibraryItem
     * @throws IllegalArgumentException when itemType is not a known type
     */
    public static LibraryItem createLibraryItem(String itemType, String title, String itemId) {
        return switch (itemType.toLowerCase()) {
            case "book" -> new Book(title, itemId);
            case "dvd" -> new DVD(title, itemId);
            case "magazine" -> new Magazine(title, itemId);
            default -> throw new IllegalArgumentException("Unknown item type: " + itemType);
        };
    }
}