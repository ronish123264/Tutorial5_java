package kfa.model;

/**
 * DVD — lends for 5 days, and CAN be renewed (implements Renewable),
 * e.g. if a member needs a couple more days to finish a boxed set.
 */
public class DVD extends LibraryItem implements Renewable {

    private int durationMinutes;
    private int extraDays = 0;

    public DVD(String title, String isbn, double price, int durationMinutes) {
        super(title, isbn, price);
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    @Override
    public int getLendingPeriodDays() {
        return 5 + extraDays;
    }

    @Override
    public void renew(int extraDays) {
        this.extraDays += extraDays;
    }

    @Override
    public String toString() {
        return "[" + isbn + "] " + title + " (" + durationMinutes + " min) — Rs "
                + String.format("%.2f", price) + (available ? " (Available)" : " (Not Available)");
    }
}
