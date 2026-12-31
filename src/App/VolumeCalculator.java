package App;

/**
 * Reusable volume calculations.
 * All dimensions must be finite and greater than zero, in the same unit.
 */
public final class VolumeCalculator {

    private VolumeCalculator() { }

    public static double cube(double side) {
        check(side);
        return side * side * side;
    }

    public static double cuboid(double length, double width, double height) {
        check(length, width, height);
        return length * width * height;
    }

    public static double sphere(double radius) {
        check(radius);
        return 4.0 / 3.0 * Math.PI * radius * radius * radius;
    }

    public static double cylinder(double radius, double height) {
        check(radius, height);
        return Math.PI * radius * radius * height;
    }

    public static double cone(double radius, double height) {
        check(radius, height);
        return Math.PI * radius * radius * height / 3.0;
    }

    public static double squarePyramid(double baseSide, double height) {
        check(baseSide, height);
        return baseSide * baseSide * height / 3.0;
    }

    /** Prism with a triangular cross-section. */
    public static double triangularPrism(double base, double triangleHeight, double length) {
        check(base, triangleHeight, length);
        return 0.5 * base * triangleHeight * length;
    }

    private static void check(double... values) {
        for (double v : values) {
            if (!Double.isFinite(v) || v <= 0) {
                throw new IllegalArgumentException("Dimensions must be positive numbers: " + v);
            }
        }
    }
}
