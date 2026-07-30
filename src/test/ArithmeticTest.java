package test;

import Arithmetic;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class ArithmeticTest {
    @Test
    public void add() {
        assertEquals(7, Arithmetic.add(3, 4));
    }

    @Test
    public void subtract() {
        assertEquals(5, Arithmetic.subtract(10, 5));
    }

    @Test
    public void multiply() {
        assertEquals(20, Arithmetic.multiply(4, 5));
    }

    @Test
    public void divide() {
        assertEquals(2.0, Arithmetic.divide(10, 5));
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void divideByZero() {
        Arithmetic.divide(1, 0);
    }
}
