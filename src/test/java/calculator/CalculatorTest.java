package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Example "happy path" test: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

    // Example "happy path" test: subtracting two positive numbers.
    @ParameterizedTest
    @CsvSource({"-1, -1, -2.0", "0, 10, -10", "1, 1, 0"})
    void subtractReturnsDifferenceOfTwoPositiveNumbers() {
        assertEquals(2.0, calculator.subtract(5.0, 3.0), DELTA);
    }

    // Example "happy path" test: multiplying two positive numbers.
    @Test
    void multiplyReturnsProductOfTwoPositiveNumbers() {
        assertEquals(12.0, calculator.multiply(3.0, 4.0), DELTA);
    }

    // Example "happy path" test: dividing two positive numbers.
    @Test
    void divideReturnsQuotientOfTwoPositiveNumbers() {
        assertEquals(3.5, calculator.divide(7.0, 2.0), DELTA);
    }

    // Division by zero is not allowed.
    @Test
    void divideByZeroThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(1.0, 0.0));
    }

    // Example "happy path" test: power of a number raised to another number.
    @Test
    void powerReturnsFirstNumberRaisedToThePowerOfTheSecond() {
        assertEquals(8.0, calculator.power(2.0, 3), DELTA);
    }

    // Example "happy path" test: square root of positive number.
    @Test
    void sqrtReturnsSquareRootOfPositiveNumber() {
        assertEquals(4.0, calculator.sqrt(16.0), DELTA);
    }

    // Taking a square root of a negative number is not allowed.
    @Test
    void sqrtOfNegativeNumberThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-1.0));
    }

    // Example "happy path" test: factorial of a positive number.
    @Test
    void factorialReturnsFactorialOfPositiveNumber() {
        assertEquals(120, calculator.factorial(5), DELTA);
    }

    // Taking a factorial of a negative number is not allowed.
    @Test
    void factorialOfNegativeNumberThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
    }

    // Factorial of 21 is too big to fit in long.
    @Test
    void factorialOverflowThrowsException() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
    }
}
