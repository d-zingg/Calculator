package model;

public class BitwiseModel {

    // Convert input string to decimal int according to selected data type
    public int parseInput(String input, String dataType) throws NumberFormatException {
        return switch (dataType) {
            case "Binary" -> Integer.parseInt(input, 2);
            case "Hex" -> Integer.parseInt(input, 16);
            case "Decimal" -> Integer.parseInt(input, 10);
            default -> throw new NumberFormatException("Invalid data type: " + dataType);
        };
    }

    // Convert decimal int result back to string in the selected data type format
    public String formatOutput(int value, String dataType) {
        return switch (dataType) {
            case "Binary" -> Integer.toBinaryString(value);
            case "Hex" -> Integer.toHexString(value).toUpperCase();
            case "Decimal" -> Integer.toString(value);
            default -> throw new IllegalArgumentException("Invalid data type: " + dataType);
        };
    }

    // Perform AND operation
    public String and(String num1, String num2, String dataType) {
        int a = parseInput(num1, dataType);
        int b = parseInput(num2, dataType);
        int result = a & b;
        return formatOutput(result, dataType);
    }

    // Perform OR operation
    public String or(String num1, String num2, String dataType) {
        int a = parseInput(num1, dataType);
        int b = parseInput(num2, dataType);
        int result = a | b;
        return formatOutput(result, dataType);
    }

    // Perform XOR operation
    public String xor(String num1, String num2, String dataType) {
        int a = parseInput(num1, dataType);
        int b = parseInput(num2, dataType);
        int result = a ^ b;
        return formatOutput(result, dataType);
    }
}
