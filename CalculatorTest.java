import static org.junit.Assert.*;

import org.junit.Test;

public class CalculatorTest {
    
    // ============ assertEquals ============
    @Test
    public void testAddEquals() {
        Calculator calculator = new Calculator();
        int result = calculator.add(3, 3);
        assertEquals(6, result);
    }
    
    // ============ assertNotEquals ============
    @Test
    public void testAddNotEquals() {
        Calculator calculator = new Calculator();
        int result = calculator.add(5, 5);
        assertNotEquals(9, result);  // 5+5=10, not 9
    }
    
    // ============ assertTrue ============
    @Test
    public void testAddResultIsPositive() {
        Calculator calculator = new Calculator();
        int result = calculator.add(3, 5);
        assertTrue(result > 0);  // 8 is greater than 0
    }
    
    @Test
    public void testAddResultGreaterThan() {
        Calculator calculator = new Calculator();
        int result = calculator.add(10, 20);
        assertTrue(result > 15);  // 30 is greater than 15
    }
    
    // ============ assertFalse ============
    @Test
    public void testAddResultIsNotNegative() {
        Calculator calculator = new Calculator();
        int result = calculator.add(4, 6);
        assertFalse(result < 0);  // 10 is not negative
    }
    


    // ============ assertThrows ============
    @Test
    public void testDivideByZeroThrowsException() {
        Calculator calculator = new Calculator();
        // Verify ArithmeticException is thrown when dividing by zero
        assertThrows(ArithmeticException.class, () -> {
            calculator.divide(10, 0);
        });
    }
    
    @Test
    public void testSquareNegativeThrowsException() {
        Calculator calculator = new Calculator();
        // Verify IllegalArgumentException is thrown for negative number
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.square(-5);
        });
    }
    
    @Test
    public void testMultiplyNullThrowsException() {
        Calculator calculator = new Calculator();
        // Verify NullPointerException is thrown when parameter is null
        assertThrows(NullPointerException.class, () -> {
            calculator.multiply(null, 5);
        });
    }
    
    @Test
    public void testDivideValidOperation() {
        Calculator calculator = new Calculator();
        int result = calculator.divide(10, 2);
        assertEquals(5, result);
    }
    
    @Test
    public void testSquareValidOperation() {
        Calculator calculator = new Calculator();
        int result = calculator.square(4);
        assertEquals(16, result);
    }
    
    @Test
    public void testMultiplyValidOperation() {
        Calculator calculator = new Calculator();
        int result = calculator.multiply(3, 4);
        assertEquals(12, result);
    }
}
