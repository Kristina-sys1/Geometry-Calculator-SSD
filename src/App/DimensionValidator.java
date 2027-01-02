package App;

/**
 * Validates dimensions before any calculation is performed.
 * A valid dimension is a number greater than 0 and no more than 20.
 */
public final class DimensionValidator {

    public static final double MAX_DIMENSION = 20;

    private DimensionValidator() { }

    /** Throws IllegalArgumentException if any value is invalid. */
    public static void validate(double... values) {
        for (double v : values) {
            // NaN fails the first test, infinity fails one of the two
            if (!(v > 0) || v > MAX_DIMENSION) {
                throw new IllegalArgumentException(
                        "Dimensions must be greater than 0 and at most 20: " + v);
            }
        }
    }

    /** Converts user text to a valid dimension, rejecting anything else. */
    public static double parse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Dimension is missing");
        }
        double value;
        try {
            value = Double.parseDouble(text.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Dimension is not a number: " + text);
        }
        validate(value);
        return value;
    }
}
