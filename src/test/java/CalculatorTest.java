


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    public void testAddition() {
        assertEquals(10, calculator.add(5, 5));
    }

    @Test
    public void testSubtraction() {
        assertEquals(5, calculator.subtract(10, 5));
    }

    @Test
    public void testMultiplication() {
        assertEquals(20, calculator.multiply(4, 5));
    }

    @Test
    public void testDivision() {
        assertEquals(5.0, calculator.divide(10, 2));
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> calculator.divide(10, 0));
    }

    @Test
    public void testPositiveNumber() {
        assertTrue(calculator.isPositive(10));
    }

    @Test
    public void testNegativeNumber() {
        assertFalse(calculator.isPositive(-5));
    }

    @Test
    public void testZero() {
        assertFalse(calculator.isPositive(0));
    }
}

