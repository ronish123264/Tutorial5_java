package kfa.model;

/**
 * Magazine — lends for 7 days. Deliberately does NOT implement Renewable:
 * KFA's policy is that magazines are short, frequently-requested issues,
 * so extending the loan would keep other members waiting too long for the same issue.
 */
public class Magazine extends LibraryItem {

    private String issueNumber;

    public Magazine(String title, String isbn, double price, String issueNumber) {
        super(title, isbn, price);
        this.issueNumber = issueNumber;
    }

    public String getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(String issueNumber) {
        this.issueNumber = issueNumber;
    }

    @Override
    public int getLendingPeriodDays() {
        return 7;
    }

    @Override
    public String toString() {
        return "[" + isbn + "] " + title + " (Issue #" + issueNumber + ") — Rs "
                + String.format("%.2f", price) + (available ? " (Available)" : " (Not Available)");
    }
}
