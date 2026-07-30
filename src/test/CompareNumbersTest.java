package test;

import CompareNumbers;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class CompareNumbersTest {
    @Test
    public void max() {
        assertEquals(10, CompareNumbers.max(10, 5));
    }

    @Test
    public void min() {
        assertEquals(5, CompareNumbers.min(10, 5));
    }

    @Test
    public void areEqual() {
        assertTrue(CompareNumbers.areEqual(5, 5));
        assertFalse(CompareNumbers.areEqual(5, 6));
    }
}
