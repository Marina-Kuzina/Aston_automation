package test;

import CompareNumbers;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CompareNumbersTest {
    @Test void max() { assertEquals(10, CompareNumbers.max(10, 5)); }
    @Test void min() { assertEquals(5, CompareNumbers.min(10, 5)); }
    @Test void areEqual() {
        assertTrue(CompareNumbers.areEqual(5, 5));
        assertFalse(CompareNumbers.areEqual(5, 6));
    }
}
