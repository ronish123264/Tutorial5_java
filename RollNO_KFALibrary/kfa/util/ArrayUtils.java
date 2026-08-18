package kfa.util;

import kfa.model.Book;

/**
 * ArrayUtils — Level 2, Section B2.
 * Plain-array scan and in-place reversal, reusing last week's Book class.
 */
public class ArrayUtils {

    /** Linear scan for the priciest book — no Arrays.sort, no Collections. */
    public static Book findMostExpensive(Book[] books) {
        if (books.length == 0) return null;
        Book most = books[0];
        for (int i = 1; i < books.length; i++) {
            if (books[i].getPrice() > most.getPrice()) {
                most = books[i];
            }
        }
        return most;
    }

    /** Reverses the array's element order in place (temp-variable swap, no second array). */
    public static void reverseInPlace(Book[] books) {
        int left = 0;
        int right = books.length - 1;
        while (left < right) {
            Book temp = books[left];
            books[left] = books[right];
            books[right] = temp;
            left++;
            right--;
        }
    }
}
