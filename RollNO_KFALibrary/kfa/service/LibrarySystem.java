package kfa.service;

import kfa.model.LibraryItem;
import kfa.exception.BookNotAvailableException;
import kfa.exception.ItemOverdueException;

import java.util.HashSet;

/**
 * LibrarySystem handles the borrow/return workflow for any LibraryItem
 * (Book, Magazine, DVD — polymorphism means this class doesn't need to know which).
 *
 * Level 2, Section D1 extends this class with a HashSet-backed guard
 * (currentlyBorrowed) that stops the same ISBN being "double-borrowed" by
 * mistake — a lighter-weight check than the exception-based borrowItem()
 * above, used wherever the caller just wants a true/false outcome.
 */
public class LibrarySystem {

    public void borrowItem(LibraryItem item) throws BookNotAvailableException {
        if (!item.isAvailable()) {
            throw new BookNotAvailableException(item.getTitle() + " is currently on loan.");
        }
        item.setAvailable(false);
    }

    public void returnItem(LibraryItem item, int daysLate) throws ItemOverdueException {
        item.setAvailable(true); // the item comes back onto the shelf either way
        if (daysLate > 0) {
            throw new ItemOverdueException(daysLate);
        }
    }

    // ===================== D1: HashSet - stop the double-borrow =====================

    private HashSet<String> currentlyBorrowed = new HashSet<>();

    /** Adds isbn to currentlyBorrowed. Returns false (unchanged) if already borrowed. */
    public boolean borrow(String isbn) {
        return currentlyBorrowed.add(isbn); // Set.add() itself returns false on duplicates
    }

    /** Removes isbn from currentlyBorrowed, freeing it up to be borrowed again. */
    public void returnBook(String isbn) {
        currentlyBorrowed.remove(isbn);
    }

    public boolean isCurrentlyBorrowed(String isbn) {
        return currentlyBorrowed.contains(isbn);
    }
}
