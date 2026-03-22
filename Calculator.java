public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }
    


    
    // Method that throws ArithmeticException
    public int divide(int a, int b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }
        return a / b;
    }
    
    // Method that throws IllegalArgumentException
    public int square(int a) throws IllegalArgumentException {
        if (a < 0) {
            throw new IllegalArgumentException("Number cannot be negative!");
        }
        return a * a;
    }
    
    // Method that throws NullPointerException
    public int multiply(Integer a, Integer b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException("Parameters cannot be null!");
        }
        return a * b;
    }
}
