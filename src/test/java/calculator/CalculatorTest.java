package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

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



    // Verify positive, negative, zero and fractional operands.
    @ParameterizedTest
    @CsvSource({
        "2, 3, 5",
        "-2, -3, -5",
        "-2, 3, 1",
        "0, 7, 7",
        "7, 0, 7",
        "0, 0, 0",
        "0.1, 0.2, 0.3",
        "4, -4, 0"
    })
    void addReturnsExpected(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    // Verify operand order, negative results, zero and fractions.
    @ParameterizedTest
    @CsvSource({
        "5, 3, 2",
        "3, 5, -2",
        "-5, -3, -2",
        "5, -3, 8",
        "-5, 3, -8",
        "0, 5, -5",
        "5, 0, 5",
        "5, 5, 0",
        "2.5, 1.2, 1.3"
    })
    void subtractReturnsExpected(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    // Verify sign combinations, zero, identity and fractions.
    @ParameterizedTest
    @CsvSource({
        "3, 4, 12",
        "-3, 4, -12",
        "3, -4, -12",
        "-3, -4, 12",
        "0, 5, 0",
        "5, 0, 0",
        "5, 1, 5",
        "1.5, 2.5, 3.75"
    })
    void multiplyReturnsExpected(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    // Verify operand order, fractional quotients, signs and zero numerator.
    @ParameterizedTest
    @CsvSource({
        "7, 2, 3.5",
        "2, 7, 0.2857142857142857",
        "-7, 2, -3.5",
        "7, -2, -3.5",
        "-7, -2, 3.5",
        "0, 5, 0",
        "5, 1, 5",
        "5, 5, 1",
        "1, 0.5, 2"
    })
    void divideReturnsExpected(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    // Verify positive, negative and zero exponents, parity and fractional bases.
    @ParameterizedTest
    @CsvSource({
        "2, 3, 8",
        "2, -3, 0.125",
        "-2, 3, -8",
        "-2, 4, 16",
        "-2, -3, -0.125",
        "-2, -2, 0.25",
        "5, 0, 1",
        "-5, 0, 1",
        "0, 3, 0",
        "0.5, 3, 0.125",
        "0.5, -2, 4",
        "1, -2147483648, 1",
        "-1, 2147483647, -1"
    })
    void powerReturnsExpected(double a, int b, double expected) {
        assertEquals(expected, calculator.power(a, b), DELTA);
    }

    // Both signs of zero are invalid divisors, even for a zero numerator.
    @ParameterizedTest
    @CsvSource({"5, 0.0", "5, -0.0", "0, 0", "-5, 0"})
    void divideRejectsZero(double a, double b) {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(a, b));
    }

    // Zero cannot be raised to a negative exponent or the undefined zero exponent.
    @ParameterizedTest
    @CsvSource({"0, -1", "0, -3", "-0.0, -2", "0, 0", "-0.0, 0"})
    void powerRejectsUndefinedCases(double base, int exponent) {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(base, exponent));
    }

    // Square roots include zero, fractions and non-perfect squares.
    @ParameterizedTest
    @CsvSource({"16, 4", "0, 0", "-0.0, 0", "1, 1", "0.25, 0.5", "2, 1.4142135623730951", "9, 3"})
    void sqrtReturnsExpected(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    // Negative inputs have no real square root.
    @ParameterizedTest
    @ValueSource(doubles = {-1, -0.25, -100})
    void sqrtRejectsNegative(double x) {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(x));
    }

    // Check the empty product, ordinary values and the largest factorial fitting in long.
    @ParameterizedTest
    @CsvSource({"0, 1", "1, 1", "2, 2", "5, 120", "10, 3628800", "13, 6227020800", "19, 121645100408832000", "20, 2432902008176640000"})
    void factorialReturnsExpected(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    // Factorials of negative integers are undefined.
    @ParameterizedTest
    @ValueSource(ints = {-1, -5, Integer.MIN_VALUE})
    void factorialRejectsNegative(int n) {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(n));
    }

    // 21! is the first overflowing long factorial; larger inputs must also fail.
    @ParameterizedTest
    @ValueSource(ints = {21, 22, 30, Integer.MAX_VALUE})
    void factorialRejectsOverflow(int n) {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(n));
    }
}
