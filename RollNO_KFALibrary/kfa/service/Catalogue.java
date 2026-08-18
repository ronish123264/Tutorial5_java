package kfa.service;

import kfa.model.Book;
import kfa.model.LibraryItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/**
 * Catalogue — Level 2, Sections C and D2/D3.
 *
 * C1: catalogue migrated from a fixed-size array to an ArrayList, with
 *     addItem / removeItem / searchByTitle.
 * C2: two Comparator-based sorts (by price, then by title).
 * C3: removalHistory acts as an undo stack for the last removeItem() call.
 * D2: isbnIndex (HashMap) gives O(1) ISBN -> Book lookup.
 * D3: borrowFrequency (HashMap) builds a most-borrowed report from a semester's log.
 */
public class Catalogue {

    private ArrayList<LibraryItem> catalogue = new ArrayList<>();
    private ArrayList<LibraryItem> removalHistory = new ArrayList<>();

    private HashMap<String, Book> isbnIndex = new HashMap<>();
    private HashMap<String, Integer> borrowFrequency = new HashMap<>();

    // ===================== C1: ArrayList catalogue =====================

    public void addItem(LibraryItem item) {
        catalogue.add(item);
        if (item instanceof Book) {
            isbnIndex.put(item.getIsbn(), (Book) item); // keep the fast-lookup index in sync
        }
    }

    /** Removes the item with the given ISBN. Returns true if something was actually removed. */
    public boolean removeItem(String isbn) {
        for (int i = 0; i < catalogue.size(); i++) {
            if (catalogue.get(i).getIsbn().equals(isbn)) {
                LibraryItem removed = catalogue.remove(i);
                removalHistory.add(removed); // push onto the undo stack
                isbnIndex.remove(isbn);
                return true;
            }
        }
        return false;
    }

    /** Case-insensitive substring search over titles. */
    public ArrayList<LibraryItem> searchByTitle(String keyword) {
        ArrayList<LibraryItem> matches = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        for (LibraryItem item : catalogue) {
            if (item.getTitle().toLowerCase().contains(lowerKeyword)) {
                matches.add(item);
            }
        }
        return matches;
    }

    // ===================== C2: sorting with Comparator =====================

    /** Sorts the catalogue by price, ascending. */
    public void sortByPrice() {
        Collections.sort(catalogue, new Comparator<LibraryItem>() {
            @Override
            public int compare(LibraryItem a, LibraryItem b) {
                return Double.compare(a.getPrice(), b.getPrice());
            }
        });
    }

    /** Sorts the catalogue alphabetically by title, using a lambda Comparator. */
    public void sortByTitle() {
        catalogue.sort((a, b) -> a.getTitle().compareToIgnoreCase(b.getTitle()));
    }

    // ===================== C3: undo the last removal =====================

    public void undoRemove() {
        if (removalHistory.isEmpty()) {
            System.out.println("Nothing to undo - removal history is empty.");
            return;
        }
        LibraryItem restored = removalHistory.remove(removalHistory.size() - 1); // pop
        catalogue.add(restored);
        if (restored instanceof Book) {
            isbnIndex.put(restored.getIsbn(), (Book) restored);
        }
        System.out.println("Restored: " + restored.getTitle());
    }

    // ===================== D2: HashMap - instant ISBN lookup =====================

    /**
     * O(1) average-case lookup via HashMap.get(), versus O(n) for scanning the
     * ArrayList one item at a time. A HashMap hashes the ISBN key and jumps
     * almost directly to the bucket holding the value, so lookup time stays
     * roughly constant even as the catalogue grows into the thousands -
     * whereas an ArrayList scan checks, on average, half the list every call.
     */
    public Book findByIsbn(String isbn) {
        return isbnIndex.get(isbn);
    }

    // ===================== D3: HashMap - most-borrowed report =====================

    public void buildBorrowFrequency(String[] borrowLog) {
        for (String title : borrowLog) {
            borrowFrequency.put(title, borrowFrequency.getOrDefault(title, 0) + 1);
        }
    }

    public void printMostBorrowed() {
        String topTitle = null;
        int topCount = 0;
        for (Map.Entry<String, Integer> entry : borrowFrequency.entrySet()) {
            if (entry.getValue() > topCount) {
                topCount = entry.getValue();
                topTitle = entry.getKey();
            }
        }
        if (topTitle == null) {
            System.out.println("No borrow log data yet.");
        } else {
            System.out.println("Most borrowed: \"" + topTitle + "\" (" + topCount + " times)");
        }
    }

    // ---------- helpers ----------

    public ArrayList<LibraryItem> getCatalogue() {
        return catalogue;
    }

    public void printCatalogue() {
        for (LibraryItem item : catalogue) {
            System.out.println("  " + item);
        }
    }
}
