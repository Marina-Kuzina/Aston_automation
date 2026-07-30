package test;

import TriangleArea;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class TriangleAreaTest {
    @Test
    public void areaWithValidData() {
        assertEquals(10.0, TriangleArea.triangleArea(5, 4));
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void areaWithZero() {
        TriangleArea.triangleArea(0, 5);
    }
}
