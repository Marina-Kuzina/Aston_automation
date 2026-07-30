package test;

import Arithmetic;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ArithmeticTest {
    @Test void add() { assertEquals(7, Arithmetic.add(3, 4)); }
    @Test void subtract() { assertEquals(5, Arithmetic.subtract(10, 5)); }
    @Test void multiply() { assertEquals(20, Arithmetic.multiply(4, 5)); }
    @Test void divide() {
        assertEquals(2.0, Arithmetic.divide(10, 5));
        assertThrows(IllegalArgumentException.class, () -> Arithmetic.divide(1, 0));
    }
}
