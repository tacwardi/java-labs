package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PriceCalculatorTest {

    @Test
    void noDiscountReturnsOriginalPrice() {
        DiscountPolicy policy = new NoDiscount();

        assertEquals(100.0, policy.apply(100), 1e-9);
    }

    @Test
    void noDiscountRejectsNegativePrice() {
        DiscountPolicy policy = new NoDiscount();

        assertThrows(IllegalArgumentException.class,
                () -> policy.apply(-100));
    }

    @Test
    void percentDiscountCalculatesPrice() {
        DiscountPolicy policy = new PercentDiscount(20);

        assertEquals(80.0, policy.apply(100), 1e-9);
    }

    @Test
    void percentDiscountRejectsInvalidPercent() {
        assertThrows(IllegalArgumentException.class,
                () -> new PercentDiscount(-10));

        assertThrows(IllegalArgumentException.class,
                () -> new PercentDiscount(110));
    }

    @Test
    void percentDiscountRejectsNegativePrice() {
        DiscountPolicy policy = new PercentDiscount(20);

        assertThrows(IllegalArgumentException.class,
                () -> policy.apply(-100));
    }

    @Test
    void discountBoundaryValues() {
        assertEquals(100.0,
                new PercentDiscount(0).apply(100), 1e-9);

        assertEquals(0.0,
                new PercentDiscount(100).apply(100), 1e-9);
    }

    @Test
    void policiesAreReplaceable() {
        PriceCalculator first =
                new PriceCalculator(new NoDiscount());

        PriceCalculator second =
                new PriceCalculator(new PercentDiscount(20));

        assertEquals(100.0, first.calculate(100), 1e-9);
        assertEquals(80.0, second.calculate(100), 1e-9);
    }

    @Test
    void rejectsNullPolicy() {
        assertThrows(IllegalArgumentException.class,
                () -> new PriceCalculator(null));
    }
}