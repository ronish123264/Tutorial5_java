package kfa.model;

/**
 * Book — a LibraryItem that also has an author, lends for 14 days,
 * and can be renewed (implements Renewable).
 */
public class Book extends LibraryItem implements Renewable {

    private String author;

    // Static field: shared by ALL Book objects, not tied to any one instance
    private static int totalBooks = 0;

    // How many extra days have been added on top of the base 14-day period via renew()
    private int extraDays = 0;

    public Book(String title, String author, String isbn, double price) {
        super(title, isbn, price); // sets title, isbn, price and available = true
        this.author = author;
        totalBooks++; // one more Book object has been created
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }

    @Override
    public int getLendingPeriodDays() {
        return 14 + extraDays;
    }

    @Override
    public void renew(int extraDays) {
        this.extraDays += extraDays;
    }

    @Override
    public String toString() {
        return "[" + isbn + "] " + title + " by " + author + " — Rs "
                + String.format("%.2f", price) + (available ? " (Available)" : " (Not Available)");
    }
}
