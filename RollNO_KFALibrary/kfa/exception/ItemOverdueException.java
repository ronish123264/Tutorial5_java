package kfa.exception;

/**
 * Checked exception thrown when an item is returned after its due date.
 * Carries the number of days it was overdue so the caller can, e.g., charge a fine.
 */
public class ItemOverdueException extends Exception {

    private final int daysOverdue;

    public ItemOverdueException(int daysOverdue) {
        super("Item returned " + daysOverdue + " day(s) late.");
        this.daysOverdue = daysOverdue;
    }

    public int getDaysOverdue() {
        return daysOverdue;
    }
}
