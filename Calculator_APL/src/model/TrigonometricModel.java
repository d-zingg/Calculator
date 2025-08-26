package model;

public class TrigonometricModel {

    public double calculate(String function, double angle, boolean isDegrees) {
        // Convert to radians if in degrees mode
        if (isDegrees) {
            angle = Math.toRadians(angle);
        }

        return switch (function) {
            case "sin" -> Math.sin(angle);
            case "cos" -> Math.cos(angle);
            case "tan" -> Math.tan(angle);
            default -> throw new IllegalArgumentException("Unknown function: " + function);
        };
    }
}
