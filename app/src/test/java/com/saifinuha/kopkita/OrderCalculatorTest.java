package com.saifinuha.kopkita;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class OrderCalculatorTest {

    @Test
    public void testCalculateTotal_Success() {
        OrderCalculator calculator = new OrderCalculator();
        // Base Price: 18000, Size Extra: 4000, Espresso: true (+5000), Boba: false
        int expectedTotal = 18000 + 4000 + 5000;
        int actualTotal = calculator.calculateTotal(18000, 4000, true, false);

        assertEquals(expectedTotal, actualTotal);
    }

    @Test
    public void testCalculateTotal_AllToppings() {
        OrderCalculator calculator = new OrderCalculator();
        // Base Price: 15000, Size Large Extra: 8000, Espresso: true (+5000), Boba: true (+4000)
        int expectedTotal = 15000 + 8000 + 5000 + 4000;
        int actualTotal = calculator.calculateTotal(15000, 8000, true, true);

        assertEquals(expectedTotal, actualTotal);
    }

    @Test
    public void testCalculateTotal_NoExtra() {
        OrderCalculator calculator = new OrderCalculator();
        // Base Price: 24000, Size Small Extra: 0, No toppings
        int expectedTotal = 24000;
        int actualTotal = calculator.calculateTotal(24000, 0, false, false);

        assertEquals(expectedTotal, actualTotal);
    }
}

