package model;

public class CalculatorModel {
    public double calculate(double a, double b, String operator) {
        return switch (operator) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> b != 0 ? a / b : Double.NaN;
            case "%" -> b != 0 ? a % b : Double.NaN;
            default -> 0;
        };
    }
}
