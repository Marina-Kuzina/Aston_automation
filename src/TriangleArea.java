public class TriangleArea {
    public static double triangleArea(double base, double height) {
        if (base <= 0 || height <= 0) throw new IllegalArgumentException("> 0");
        return 0.5 * base * height;
    }
}
