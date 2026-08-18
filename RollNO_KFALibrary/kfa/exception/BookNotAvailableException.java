package kfa.exception;

/**
 * Checked exception thrown when a member tries to borrow an item that
 * is already out on loan (available == false).
 */
public class BookNotAvailableException extends Exception {

    public BookNotAvailableException(String message) {
        super(message); // stores the message inside the parent Exception object
    }
}
