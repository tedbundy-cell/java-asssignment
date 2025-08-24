class InvalidCalculationException extends Exception {
    public InvalidCalculationException(String message) {
        super(message);
    }
}

class Calculator {
    // Add
    public int add(int a, int b) { return a + b; }
    public double add(double a, double b) { return a + b; }

    // Subtract
    public int subtract(int a, int b) { return a - b; }
    public double subtract(double a, double b) { return a - b; }

    // Multiply
    public int multiply(int a, int b) { return a * b; }
    public double multiply(double a, double b) { return a * b; }

    // Divide with Exception Handling
    public double divide(int a, int b) throws InvalidCalculationException {
        if (b == 0) throw new InvalidCalculationException("Division by zero not allowed!");
        return (double) a / b;
    }
    public double divide(double a, double b) throws InvalidCalculationException {
        if (b == 0.0) throw new InvalidCalculationException("Division by zero not allowed!");
        return a / b;
    }
}

public class CalculatorOverloading {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        try {
            System.out.println("Add: " + calc.add(5, 3));
            System.out.println("Divide: " + calc.divide(10, 0)); // Will throw exception
        } catch (InvalidCalculationException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
