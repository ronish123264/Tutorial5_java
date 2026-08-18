package kfa.model;

/**
 * LibraryItem is the abstract parent of every item KFA Public Library lends out.
 * It holds the fields that ALL lendable items share (title, isbn, price, available)
 * and forces every concrete subclass to define its own lending period, since a
 * Book, a Magazine and a DVD are all lent out for a different number of days.
 */
public abstract class LibraryItem {

    // Common fields shared by every kind of library item
    protected String title;
    protected String isbn;
    protected double price;
    protected boolean available;

    // Subclasses call this via super(...) so the shared fields are set in one place
    public LibraryItem(String title, String isbn, double price) {
        this.title = title;
        this.isbn = isbn;
        setPrice(price); // routed through the validated setter
        this.available = true; // every new item starts on the shelf, i.e. available
    }

    // Every subclass MUST say how many days it can be borrowed for
    public abstract int getLendingPeriodDays();

    // ---- Getters & Setters ----
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        // Validation: a book/item can never have a negative price
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        // Fallback representation; subclasses override this with a richer format
        return "[" + isbn + "] " + title + " — Rs " + String.format("%.2f", price)
                + (available ? " (Available)" : " (Not Available)");
    }
}
