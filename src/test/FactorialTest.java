package test;

import Factorial;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class FactorialTest {
    @Test
    public void factorialOfZero() {
        assertEquals(1, Factorial.factorial(0));
    }

    @Test
    public void factorialOfPositive() {
        assertEquals(120, Factorial.factorial(5));
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void factorialOfNegative() {
        Factorial.factorial(-1);
    }
}
