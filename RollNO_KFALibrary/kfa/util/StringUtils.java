package kfa.util;

import kfa.model.LibraryItem;

/**
 * StringUtils — Level 2, Section A.
 * A1: sanitizeTitle() cleans up messy title input from members/staff.
 * A2: generateReceiptText() and the classic == vs .equals() trap for ISBNs.
 */
public class StringUtils {

    /**
     * Trims, collapses any run of internal spaces into a single space, and
     * converts the result to Title Case — using only split(), trim(),
     * substring(), toUpperCase()/toLowerCase() and a loop/StringBuilder.
     * Deliberately avoids regex metacharacters anywhere in this method.
     */
    public static String sanitizeTitle(String raw) {
        String trimmed = raw.trim();

        // Manually collapse runs of spaces into a single space before splitting.
        StringBuilder collapsed = new StringBuilder();
        boolean lastWasSpace = false;
        for (int i = 0; i < trimmed.length(); i++) {
            char c = trimmed.charAt(i);
            if (c == ' ') {
                if (!lastWasSpace) {
                    collapsed.append(' ');
                }
                lastWasSpace = true;
            } else {
                collapsed.append(c);
                lastWasSpace = false;
            }
        }

        // split(" ") here is a literal single-space split, not a regex pattern.
        String[] words = collapsed.toString().split(" ");

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (word.isEmpty()) continue;
            String lower = word.toLowerCase();
            String capitalized = lower.substring(0, 1).toUpperCase() + lower.substring(1);
            result.append(capitalized);
            if (i < words.length - 1) result.append(' ');
        }
        return result.toString();
    }

    /**
     * Builds a multi-line formatted receipt using StringBuilder: member name,
     * item title, a due-date placeholder, and a dashed separator line.
     */
    public static String generateReceiptText(String memberName, LibraryItem item) {
        StringBuilder sb = new StringBuilder();
        sb.append("========== KFA LIBRARY RECEIPT ==========\n");
        sb.append("Member Name : ").append(memberName).append("\n");
        sb.append("Item Title  : ").append(item.getTitle()).append("\n");
        sb.append("ISBN        : ").append(item.getIsbn()).append("\n");
        sb.append("Lending Days: ").append(item.getLendingPeriodDays()).append("\n");
        sb.append("Due Date    : __ / __ / ____  (to be stamped)\n");
        sb.append("------------------------------------------\n");
        sb.append("Thank you for visiting KFA Public Library!\n");
        sb.append("==========================================\n");
        return sb.toString();
    }

    /**
     * Demonstrates == vs .equals() on two ISBN strings that agree in content
     * but are forced to be distinct objects (via new String(...)).
     */
    public static void demoStringEquality() {
        String isbn1 = "B001";
        String isbn2 = new String("B001"); // forces a separate heap object

        System.out.println("isbn1 == isbn2       : " + (isbn1 == isbn2));
        System.out.println("isbn1.equals(isbn2)  : " + isbn1.equals(isbn2));
    }
}
