package App;

/**
 * Reusable area (and surface area) calculations.
 * All dimensions must be finite and greater than zero, in the same unit.
 */
public final class AreaCalculator {

    private AreaCalculator() { }

    // ---- 2D shapes ----

    public static double square(double side) {
        check(side);
        return side * side;
    }

    public static double rectangle(double length, double width) {
        check(length, width);
        return length * width;
    }

    public static double circle(double radius) {
        check(radius);
        return Math.PI * radius * radius;
    }

    public static double triangle(double base, double height) {
        check(base, height);
        return 0.5 * base * height;
    }

    /** Heron's formula, for when the three sides are known. */
    public static double triangleFromSides(double a, double b, double c) {
        check(a, b, c);
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Sides do not form a triangle");
        }
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public static double parallelogram(double base, double height) {
        check(base, height);
        return base * height;
    }

    public static double trapezium(double sideA, double sideB, double height) {
        check(sideA, sideB, height);
        return 0.5 * (sideA + sideB) * height;
    }

    public static double rhombus(double diagonal1, double diagonal2) {
        check(diagonal1, diagonal2);
        return 0.5 * diagonal1 * diagonal2;
    }

    public static double ellipse(double semiMajor, double semiMinor) {
        check(semiMajor, semiMinor);
        return Math.PI * semiMajor * semiMinor;
    }

    // ---- Surface area of 3D shapes ----

    public static double cubeSurface(double side) {
        return 6 * square(side);
    }

    public static double cuboidSurface(double length, double width, double height) {
        check(length, width, height);
        return 2 * (length * width + length * height + width * height);
    }

    public static double sphereSurface(double radius) {
        return 4 * circle(radius);
    }

    public static double cylinderSurface(double radius, double height) {
        check(radius, height);
        return 2 * Math.PI * radius * (radius + height);
    }

    public static double coneSurface(double radius, double height) {
        check(radius, height);
        return Math.PI * radius * (radius + Math.hypot(radius, height));
    }

    private static void check(double... values) {
        for (double v : values) {
            if (!Double.isFinite(v) || v <= 0) {
                throw new IllegalArgumentException("Dimensions must be positive numbers: " + v);
            }
        }
    }
}