package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NoDiscountTest {
    private final DiscountPolicy policy = new NoDiscount();

    @Test
    void returnsOriginalPrice() {
        assertEquals(100.0, policy.apply(100.0));
        assertEquals(0.0, policy.apply(0.0));
    }

    @Test
    void rejectsNegativeAndNonFinitePrices() {
        assertThrows(IllegalArgumentException.class, () -> policy.apply(-1.0));
        assertThrows(IllegalArgumentException.class, () -> policy.apply(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> policy.apply(Double.POSITIVE_INFINITY));
    }
}
