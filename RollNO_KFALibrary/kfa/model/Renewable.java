package kfa.model;

/**
 * Anything that implements Renewable can have its borrowing period extended
 * by a member before it's due back, instead of having to return and re-borrow.
 */
public interface Renewable {
    void renew(int extraDays);
}
