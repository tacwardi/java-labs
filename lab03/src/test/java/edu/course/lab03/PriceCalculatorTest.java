package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PriceCalculatorTest {
    @Test
    void usesTheSuppliedPolicyForTheSamePrice() {
        PriceCalculator regular = new PriceCalculator(new NoDiscount());
        PriceCalculator discounted = new PriceCalculator(new PercentDiscount(20));

        assertEquals(100.0, regular.calculate(100.0));
        assertEquals(80.0, discounted.calculate(100.0));
    }
}
