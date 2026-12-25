package edu.course.lab03;

public interface DiscountPolicy {
    /**
     * Returns the discounted price for a finite, nonnegative price.
     *
     * @throws IllegalArgumentException if the price is negative or not finite
     */
    double apply(double price);
}
