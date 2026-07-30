package test;

import TriangleArea;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TriangleAreaTest {
    @Test void areaWithValidData() { assertEquals(10.0, TriangleArea.triangleArea(5, 4)); }
    @Test void areaWithZero() {
        assertThrows(IllegalArgumentException.class, () -> TriangleArea.triangleArea(0, 5));
    }
}
