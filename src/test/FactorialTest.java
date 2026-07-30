package test;

import Factorial;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FactorialTest {
    @Test void factorialOfZero() { assertEquals(1, Factorial.factorial(0)); }
    @Test void factorialOfPositive() { assertEquals(120, Factorial.factorial(5)); }
    @Test void factorialOfNegative() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(-1));
    }
}
