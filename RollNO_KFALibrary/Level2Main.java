import kfa.model.Book;
import kfa.model.DVD;
import kfa.model.LibraryItem;
import kfa.model.Magazine;
import kfa.service.Catalogue;
import kfa.service.LibrarySystem;
import kfa.service.ShelfGrid;
import kfa.util.ArrayUtils;
import kfa.util.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Level2Main — drives today's Collections Framework tutorial (Sections A-D).
 * Kept separate from last week's Main.java (which still runs and is untouched)
 * since today's work is a new set of exercises layered on the same kfa.* model.
 */
public class Level2Main {

    public static void main(String[] args) {
        sectionA();
        sectionB();
        Catalogue catalogue = sectionC();
        sectionD(catalogue);
    }

    // ---------------------------------------------------------------
    // SECTION A — sanitizeTitle, receipts, == vs equals
    // ---------------------------------------------------------------
    private static void sectionA() {
        System.out.println("\n===== LEVEL 2 - SECTION A: Strings & Receipts =====");

        System.out.println("-- A1: sanitizeTitle() --");
        String[] messyTitles = {
                "   the GREAT   gatsby  ",
                "NON-effective   JAVA",
                "  design    patterns   "
        };
        for (String messy : messyTitles) {
            System.out.println("\"" + messy + "\"  ->  \"" + StringUtils.sanitizeTitle(messy) + "\"");
        }

        System.out.println("\n-- A2: generateReceiptText() --");
        Book demoBook = new Book(StringUtils.sanitizeTitle(messyTitles[0]), "F. Scott Fitzgerald", "B001", 855.00);
        System.out.println(StringUtils.generateReceiptText("Aarav Shrestha", demoBook));

        System.out.println("-- A2: == vs .equals() --");
        StringUtils.demoStringEquality();
    }

    // ---------------------------------------------------------------
    // SECTION B — shelf grid, linear scan, in-place reversal
    // ---------------------------------------------------------------
    private static void sectionB() {
        System.out.println("\n===== LEVEL 2 - SECTION B: Shelf Grid & Array Scans =====");

        System.out.println("-- B1: shelf grid --");
        String[][] shelves = new String[5][10];
        for (String[] shelf : shelves) {
            Arrays.fill(shelf, "");
        }
        String[] isbnsToShelve = {"B001", "B002", "M001", "D001"};
        for (String isbn : isbnsToShelve) {
            int[] pos = ShelfGrid.placeOnShelf(shelves, isbn);
            System.out.println("Placed " + isbn + " at shelf " + pos[0] + ", slot " + pos[1]);
        }
        ShelfGrid.printShelves(shelves);

        System.out.println("\n-- B2: findMostExpensive() / reverseInPlace() --");
        Book[] books = {
                new Book("The Pragmatic Programmer", "Andrew Hunt", "B002", 399.00),
                new Book("Non-Effective Java", "Joshua Bloch", "B003", 450.50),
                new Book("Design Patterns", "Erich Gamma", "B004", 100.00),
                new Book("Java Fundamentals", "Anish Rai", "B006", 650.00),
                new Book("Clean Code", "Robert Martin", "B007", 720.00)
        };

        System.out.println("Before reversal:");
        for (Book b : books) System.out.println("  " + b);

        Book pricey = ArrayUtils.findMostExpensive(books);
        System.out.println("Most expensive: " + pricey);

        ArrayUtils.reverseInPlace(books);
        System.out.println("After reversal:");
        for (Book b : books) System.out.println("  " + b);
    }

    // ---------------------------------------------------------------
    // SECTION C — ArrayList catalogue, Comparator sorting, undo removal
    // ---------------------------------------------------------------
    private static Catalogue buildSampleCatalogue() {
        Catalogue catalogue = new Catalogue();
        catalogue.addItem(new Book("The Great Gatsby", "F. Scott Fitzgerald", "B001", 855.00));
        catalogue.addItem(new Book("The Pragmatic Programmer", "Andrew Hunt", "B002", 399.00));
        catalogue.addItem(new Magazine("Time Magazine", "M002", 150.00, "08-2026"));
        catalogue.addItem(new DVD("Interstellar", "D002", 550.00, 169));
        catalogue.addItem(new Book("Design Patterns", "Erich Gamma", "B004", 100.00));
        return catalogue;
    }

    private static Catalogue sectionC() {
        System.out.println("\n===== LEVEL 2 - SECTION C: ArrayList Catalogue =====");
        Catalogue catalogue = buildSampleCatalogue();

        System.out.println("-- C1: addItem / searchByTitle / removeItem --");
        System.out.println("Full catalogue:");
        catalogue.printCatalogue();

        System.out.println("\nSearch for \"the\":");
        for (LibraryItem item : catalogue.searchByTitle("the")) {
            System.out.println("  " + item);
        }

        boolean removed = catalogue.removeItem("M002");
        System.out.println("\nremoveItem(\"M002\") -> " + removed);
        boolean removedAgain = catalogue.removeItem("M002");
        System.out.println("removeItem(\"M002\") again -> " + removedAgain);

        System.out.println("\n-- C2: sorting with Comparator --");
        catalogue.sortByPrice();
        System.out.println("Sorted by price (ascending):");
        catalogue.printCatalogue();

        catalogue.sortByTitle();
        System.out.println("Sorted alphabetically by title:");
        catalogue.printCatalogue();

        System.out.println("\n-- C3: undoRemove() --");
        catalogue.undoRemove();
        System.out.println("Catalogue after undo:");
        catalogue.printCatalogue();
        catalogue.undoRemove(); // nothing left to undo now

        return catalogue;
    }

    // ---------------------------------------------------------------
    // SECTION D — HashSet double-borrow guard, HashMap lookup + report
    // ---------------------------------------------------------------
    private static void sectionD(Catalogue catalogue) {
        System.out.println("\n===== LEVEL 2 - SECTION D: HashSet & HashMap =====");

        System.out.println("-- D1: HashSet borrow / returnBook --");
        LibrarySystem system = new LibrarySystem();
        String isbn = "B001";

        boolean firstBorrow = system.borrow(isbn);
        System.out.println("borrow(\"" + isbn + "\") first time  -> " + firstBorrow);

        boolean doubleBorrow = system.borrow(isbn);
        System.out.println("borrow(\"" + isbn + "\") again (double) -> " + doubleBorrow);

        system.returnBook(isbn);
        System.out.println("returnBook(\"" + isbn + "\") done - it can be borrowed again now");

        boolean borrowAfterReturn = system.borrow(isbn);
        System.out.println("borrow(\"" + isbn + "\") after return -> " + borrowAfterReturn);

        System.out.println("\n-- D2: HashMap instant ISBN lookup --");
        Book found = catalogue.findByIsbn("B002");
        System.out.println("findByIsbn(\"B002\") -> " + found);
        Book notFound = catalogue.findByIsbn("B999");
        System.out.println("findByIsbn(\"B999\") -> " + notFound);

        System.out.println("\n-- D3: HashMap most-borrowed report --");
        String[] borrowLog = {
                "The Great Gatsby", "Design Patterns", "The Great Gatsby", "Interstellar",
                "Design Patterns", "The Great Gatsby", "Time Magazine", "Design Patterns", "Design Patterns"
        };
        catalogue.buildBorrowFrequency(borrowLog);
        catalogue.printMostBorrowed();
    }
}
