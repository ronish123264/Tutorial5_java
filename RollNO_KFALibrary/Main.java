import kfa.model.*;
import kfa.exception.BookNotAvailableException;
import kfa.exception.ItemOverdueException;
import kfa.service.LibrarySystem;

import java.util.Random;

/**
 * Main — drives all four sections of the KFA Public Library project.
 * Kept in the default package as required by Section C3.
 */
public class Main {

    public static void main(String[] args) {
        sectionA();
        sectionB();
        LibraryItem[] catalogue = sectionC(); // C also builds the mixed catalogue used by D
        sectionD(catalogue);
    }

    // ---------------------------------------------------------------
    // SECTION A — Book blueprint
    // ---------------------------------------------------------------
    private static void sectionA() {
        System.out.println("\n===== SECTION A: Book Blueprint =====");

        Book b1 = new Book("Kaley ko katha", "Robert Hello", "B001", 855.00);
        Book b2 = new Book("The Pragmatic Programmer", "Andrew Hunt", "B002", 399.00);
        Book b3 = new Book(" Non-Effective Java", "Joshua Bloch", "B003", 450.50);
        Book b4 = new Book("Design Patterns", "Erich Gamma", "B004",  100.00);

        Book[] books = { b1, b2, b3, b4 };
        for (Book b : books) {
            System.out.println(b);
        }
        System.out.println("Total books created: " + Book.getTotalBooks());
    }

    // ---------------------------------------------------------------
    // SECTION B — Inheritance, interfaces, polymorphism
    // ---------------------------------------------------------------
    private static void sectionB() {
        System.out.println("\n===== SECTION B: Inheritance & Polymorphism =====");

        LibraryItem[] items = {
                new Book("1984", "George Orwell", "B005", 400.00),
                new Magazine("National Geographic", "M001", 250.00, "07-2026"),
                new DVD("Inception", "D001", 500.00, 148)
        };

        // Polymorphism: we call toString() and getLendingPeriodDays() on the
        // LibraryItem reference without ever checking or casting to the real
        // subclass — the JVM picks the correct overridden method at runtime.
        for (LibraryItem item : items) {
            System.out.println(item + " | Lending period: " + item.getLendingPeriodDays() + " days");
        }
        // This works because Java resolves overridden instance methods dynamically
        // (dynamic method dispatch), based on the object's real class, not the
        // reference type — so no instanceof/casting is ever needed here.

        // Demonstrate Renewable on the items that support it
        Renewable rBook = (Renewable) items[0]; // Book implements Renewable
        rBook.renew(7);
        System.out.println("After renewing the book by 7 days -> "
                + ((Book) items[0]).getLendingPeriodDays() + " days");
    }

    // ---------------------------------------------------------------
    // SECTION C — Exceptions & packages
    // ---------------------------------------------------------------
    private static LibraryItem[] sectionC() {
        System.out.println("\n===== SECTION C: Exceptions & Packages =====");

        LibrarySystem system = new LibrarySystem();

        Book book = new Book("Java Fundamentals", "Anish Rai", "B006", 650.00);
        Magazine magazine = new Magazine("Time Magazine", "M002", 150.00, "08-2026");
        DVD dvd = new DVD("Interstellar", "D002", 550.00, 169);

        LibraryItem[] catalogue = { book, magazine, dvd };

        // --- Successful transaction ---
        transact(system, book, 0, true);

        // --- Triggers BookNotAvailableException: borrow the same book twice ---
        transact(system, book, 0, true);

        // --- Triggers ItemOverdueException: return the magazine 3 days late ---
        try {
            system.borrowItem(magazine); // borrow first so it can be "returned"
        } catch (BookNotAvailableException ignored) {
            // won't happen here, magazine starts available
        }
        transact(system, magazine, 3, false);

        return catalogue;
    }

    /**
     * Helper that borrows (or returns) an item inside try-catch-finally,
     * printing a friendly message instead of a raw stack trace either way.
     */
    private static void transact(LibrarySystem system, LibraryItem item, int daysLate, boolean isBorrow) {
        try {
            if (isBorrow) {
                system.borrowItem(item);
                System.out.println("Borrowed successfully: " + item.getTitle());
            } else {
                system.returnItem(item, daysLate);
                System.out.println("Returned on time: " + item.getTitle());
            }
        } catch (BookNotAvailableException e) {
            System.out.println("Sorry, could not borrow — " + e.getMessage());
        } catch (ItemOverdueException e) {
            System.out.println("Returned late — " + e.getMessage()
                    + " (" + e.getDaysOverdue() + " day(s) overdue)");
        } finally {
            System.out.println("Transaction processed for: " + item.getTitle());
        }
    }

    // ---------------------------------------------------------------
    // SECTION D — Strings
    // ---------------------------------------------------------------
    private static void sectionD(LibraryItem[] catalogue) {
        System.out.println("\n===== SECTION D: Strings =====");

        // --- D1: Member ID generator ---
        System.out.println("-- D1: Member IDs --");
        System.out.println("Aarav Shrestha -> " + generateMemberId("Aarav Shrestha"));
        System.out.println("Sita Gurung    -> " + generateMemberId("Sita Gurung"));
        System.out.println("Madonna        -> " + generateMemberId("Madonna")); // single-word name

        // --- D2: ISBN sanity check ---
        System.out.println("\n-- D2: ISBN Validation --");
        String[] sampleIsbns = {
                "9789351775158", // valid: 13 digits, doesn't start with 0
                "978935177515",  // fails length rule (only 12 chars)
                "9789351712", // fails digits-only rule (contains a letter)
                "0789351775158"  // fails starts-with-0 rule
        };
        for (String isbn : sampleIsbns) {
            System.out.println(isbn + " -> " + (isValidIsbn(isbn) ? "VALID" : "INVALID"));
        }

        // --- D3: Catalogue report with StringBuilder ---
        System.out.println("\n-- D3: Catalogue Report --");
        System.out.println(buildCatalogueReport(catalogue));

        System.out.println("-- D3: Search for \"time\" --");
        System.out.println(buildCatalogueReport(catalogue, "time"));
    }

    /**
     * D1: Builds a member ID like "AARSH482" from a full name.
     * Rule: first 3 letters of first name + first 2 letters of last name + random 3-digit number.
     * Edge case: if there is no last name (single-word name), we reuse letters from the
     * SAME word instead (first 3 letters, then the next 2 letters if they exist, otherwise
     * pad with 'X') so the ID still has a consistent 5-letter prefix.
     */
    public static String generateMemberId(String fullName) {
        fullName = fullName.trim();
        String[] parts = fullName.split(" ");

        String first = parts[0];
        String firstPart = first.length() >= 3
                ? first.substring(0, 3).toUpperCase()
                : (first.toUpperCase() + "XXX").substring(0, 3); // pad short names

        String secondPart;
        if (parts.length >= 2 && !parts[1].isEmpty()) {
            String last = parts[1];
            secondPart = last.length() >= 2
                    ? last.substring(0, 2).toUpperCase()
                    : (last.toUpperCase() + "XX").substring(0, 2);
        } else {
            // Single-word name: pull the NEXT 2 letters of the first word if available,
            // otherwise just pad with 'X' so the format stays consistent.
            if (first.length() >= 5) {
                secondPart = first.substring(3, 5).toUpperCase();
            } else if (first.length() > 3) {
                secondPart = (first.substring(3).toUpperCase() + "X").substring(0, 2);
            } else {
                secondPart = "XX";
            }
        }

        int randomNum = new Random().nextInt(900) + 100; // random 3-digit number, 100-999
        return firstPart + secondPart + randomNum;
    }

    /**
     * D2: Valid ISBN = exactly 13 chars, all digits, doesn't start with '0'.
     * No regex — plain length()/charAt() loop.
     */
    public static boolean isValidIsbn(String isbn) {
        if (isbn == null || isbn.length() != 13) {
            return false;
        }
        if (isbn.charAt(0) == '0') {
            return false;
        }
        for (int i = 0; i < isbn.length(); i++) {
            char c = isbn.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    // D3: full catalogue report (no keyword filter)
    public static String buildCatalogueReport(LibraryItem[] items) {
        return buildCatalogueReport(items, null);
    }

    /**
     * D3: Builds a multi-line catalogue report using StringBuilder.
     * If keyword is non-null, only titles containing it (case-insensitive) are listed,
     * and the filtered text is appended straight into the StringBuilder —
     * no intermediate array is created.
     */
    public static String buildCatalogueReport(LibraryItem[] items, String keyword) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== KFA Catalogue Report ===\n");

        String lowerKeyword = (keyword != null) ? keyword.toLowerCase() : null;

        for (LibraryItem item : items) {
            if (lowerKeyword == null || item.getTitle().toLowerCase().contains(lowerKeyword)) {
                sb.append("- ")
                  .append(item.getTitle())
                  .append(" : ")
                  .append(item.isAvailable() ? "Available" : "On Loan")
                  .append("\n");
            }
        }
        return sb.toString();
        // StringBuilder is preferred here over String += in a loop because String is
        // immutable: every "+=" would create a brand-new String object on the heap and
        // throw the old one away, costing O(n^2) time/memory over many appends.
        // StringBuilder mutates one internal char buffer in place, so appending is O(1)
        // amortised per call, which matters once the catalogue has many items.
    }
}
