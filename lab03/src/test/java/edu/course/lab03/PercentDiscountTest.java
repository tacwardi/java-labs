package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PercentDiscountTest {
    @Test
    void appliesTwentyPercentDiscount() {
        DiscountPolicy policy = new PercentDiscount(20);

        assertEquals(80.0, policy.apply(100.0));
    }

    @Test
    void acceptsZeroAndOneHundredPercent() {
        assertEquals(100.0, new PercentDiscount(0).apply(100.0));
        assertEquals(0.0, new PercentDiscount(100).apply(100.0));
    }

    @Test
    void rejectsPercentagesOutsideRangeAndNaN() {
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(-1));
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(101));
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(Double.NaN));
    }

    @Test
    void rejectsNegativeAndNonFinitePrices() {
        DiscountPolicy policy = new PercentDiscount(20);

        assertThrows(IllegalArgumentException.class, () -> policy.apply(-1.0));
        assertThrows(IllegalArgumentException.class, () -> policy.apply(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> policy.apply(Double.POSITIVE_INFINITY));
    }
}
