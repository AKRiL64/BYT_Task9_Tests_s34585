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
    //In comments: p1: means that number argument position and p2: - on the second. E.g. p1:positive and p2:negative
    //in addition means add(a, b) where a > 0 and b < 0


    /* Checks the addition of:
    - two positives
    - two negatives
    - p1:positive and p2:negative
    - p1:negative and p2:positive
    - two zeroes
    - p1:non-zero and p2:zero
    - p1:zero and p2:non-zero

    to be correctly calculated
     */
    @ParameterizedTest
    @CsvSource({
            "2.0, 3.0, 5.0",
            "-2.0, -3.0, -5.0",
            "5.0, -3.0, 2.0",
            "-5.0, 3.0, -2.0",
            "0.0, 0.0, 0.0",
            "5.0, 0.0, 5.0",
            "0.0, 5.0, 5.0"
    })
    void addReturnsCorrect(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    /* Checks the subtraction of:
    - two positives (p1 > p2)
    - two positives (p1 < p2)
    - two negatives
    - p1:positive and p2:negative
    - two equal numbers
    - p1:non-zero and p2:zero
    - p1:zero and p2:non-zero

    to be correctly calculated
     */
    @ParameterizedTest
    @CsvSource({
            "5.0, 3.0, 2.0",
            "3.0, 5.0, -2.0",
            "-5.0, -3.0, -2.0",
            "5.0, -3.0, 8.0",
            "5.0, 5.0, 0.0",
            "5.0, 0.0, 5.0",
            "0.0, 5.0, -5.0"
    })
    void subtractReturnsCorrect(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    /* Checks the multiplication of:
    - two positives
    - p1:negative and p2:positive
    - p1:positive and p2:negative
    - two negatives
    - two decimals
    - p1:non-zero and p2:one
    - p1:positive and p2:zero
    - p1:zero and p2:negative

    to be correctly calculated
     */
    @ParameterizedTest
    @CsvSource({
            "2.0, 5.0, 10.0",
            "-2.0, 5.0, -10.0",
            "2.0, -5.0, -10.0",
            "-5.0, -2.0, 10.0",
            "2.5, 0.4, 1.0",
            "5.0, 1.0, 5.0",
            "5.0, 0.0, 0.0",
            "0.0, -5.0, 0.0"
    })
    void multiplyReturnsCorrect(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    /* Checks the division of:
    - p1:positive and p2:positive (non-integer res)
    - p1:positive and p2:positive (p1 < p2)
    - p1:negative and p2:positive
    - p1:positive and p2:negative
    - two negatives
    - p1:zero and p2:positive
    - p1:zero and p2:negative
    - p1:non-zero and p2:one

    to be correctly calculated
     */
    @ParameterizedTest
    @CsvSource({
            "5.0, 2.0, 2.5",
            "2.0, 4.0, 0.5",
            "-5.0, 2.0, -2.5",
            "5.0, -2.0, -2.5",
            "-5.0, -2.0, 2.5",
            "0.0, 5.0, 0.0",
            "0.0, -5.0, 0.0",
            "5.0, 1.0, 5.0"
    })
    void divideReturnsCorrect(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    /* Checks division by zero to throw IllegalArgumentException for:
    - p1:positive and p2:zero
    - p1:negative and p2:zero
    - two zeroes
     */
    @ParameterizedTest
    @CsvSource({
            "5.0, 0.0",
            "-5.0, 0.0",
            "0.0, 0.0"
    })
    void divideByZeroThrowsIllegalArgumentException(double a, double b) {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(a, b));
    }

    /* Checks power calculation for:
    - positive base and positive exponent
    - positive base and exponent:zero
    - negative base and exponent:zero
    - positive base and exponent:one
    - negative base and even positive exponent
    - negative base and odd positive exponent
    - positive base and negative exponent
    - negative base and even negative exponent
    - negative base and odd negative exponent
    - fractional base and positive exponent
    - base:zero and positive exponent
    - base:zero and exponent:zero

    to be correctly calculated
     */
    @ParameterizedTest
    @CsvSource({
            "2.0, 3, 8.0",
            "2.0, 0, 1.0",
            "-5.0, 0, 1.0",
            "5.0, 1, 5.0",
            "-2.0, 2, 4.0",
            "-2.0, 3, -8.0",
            "2.0, -3, 0.125",
            "-2.0, -2, 0.25",
            "-2.0, -3, -0.125",
            "0.5, 2, 0.25",
            "0.0, 3, 0.0",
            "0.0, 0, 1.0"
    })
    void powerReturnsCorrect(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // Checks base:zero with negative exponents to throw IllegalArgumentException

    @Test
    void powerZeroToNegativeNumThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0.0, -1));
    }

    /* Checks square root for:
    - perfect square
    - zero
    - one
    - fractional number
    - non-perfect square

    to be correctly calculated
     */
    @ParameterizedTest
    @CsvSource({
            "16.0, 4.0",
            "0.0, 0.0",
            "1.0, 1.0",
            "0.25, 0.5",
            "2.0, 1.414213562"
    })
    void sqrtReturnsCorrect(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    // Checks square root of negative numbers to throw IllegalArgumentException
    @Test
    void sqrtOfNegativeNumThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-1.0));
    }

    /* Checks factorial for:
    - n = 0 (special case 0! = 1)
    - n = 1
    - typical positive integer (5! = 120)
    - int overflow boundary (13!)
    - max long boundary (20!)
     */
    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 1",
            "5, 120",
            "12, 479001600",
            "13, 6227020800",
            "20, 2432902008176640000"
    })
    void factorialReturnsCorrectValue(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    /* Checks factorial of negative numbers to throw IllegalArgumentException for:
    - n = -1 (just negative number)
    - n = -22 (negative number, module of which in factorial would go out of long bounds)
     */
    @ParameterizedTest
    @ValueSource(ints = {-1, -100})
    void factorialOfNegativeNumberThrowsIllegalArgumentException(int n) {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(n));
    }

    /* Checks overflow to throw ArithmeticException for:
    - n = 21 (first value exceeding Long.MAX_VALUE)
    - n = 30
     */
    @ParameterizedTest
    @ValueSource(ints = {21, 30})
    void factorialOverflowThrowsArithmeticException(int n) {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(n));
    }
}
