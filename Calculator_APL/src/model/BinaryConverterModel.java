package model;

public class BinaryConverterModel {

    public String convert(String from, String to, String value) throws NumberFormatException {
        int decimalValue = switch (from) {
            case "Binary" -> Integer.parseInt(value, 2);
            case "Decimal" -> Integer.parseInt(value, 10);
            case "Hex" -> Integer.parseInt(value, 16);
            default -> throw new NumberFormatException("Invalid source base: " + from);
        };

        // Convert input to decimal

        // Convert decimal to target base
        return switch (to) {
            case "Binary" -> Integer.toBinaryString(decimalValue);
            case "Decimal" -> Integer.toString(decimalValue);
            case "Hex" -> Integer.toHexString(decimalValue).toUpperCase();
            default -> throw new NumberFormatException("Invalid target base: " + to);
        };
    }
}
