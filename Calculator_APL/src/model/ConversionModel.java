package model;

public class ConversionModel {

    public double convert(double value, String fromUnit, String toUnit) {
        double valueInBytes = toBytes(value, fromUnit);
        return fromBytes(valueInBytes, toUnit);
    }


    private double fromBytes(double bytes, String unit) {
        return switch (unit) {
            case "Kilobyte" -> bytes / 1024;
            case "Megabyte" -> bytes / Math.pow(1024, 2);
            case "Gigabyte" -> bytes / Math.pow(1024, 3);
            case "Byte" -> bytes;
            default -> throw new IllegalArgumentException("Unknown unit: " + unit);
        };
    }

    private double toBytes(double value, String unit) {
        return switch (unit) {
            case "Kilobyte" -> value * 1024;
            case "Megabyte" -> value * Math.pow(1024, 2);
            case "Gigabyte" -> value * Math.pow(1024, 3);
            case "Byte" -> value;
            default -> throw new IllegalArgumentException("Unknown unit: " + unit);
        };
    }
}
