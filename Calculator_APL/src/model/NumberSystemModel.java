package model;

public class NumberSystemModel {

    public String toBinary(int decimal) {
        return Integer.toBinaryString(decimal);
    }

    public String toOctal(int decimal) {
        return Integer.toOctalString(decimal);
    }

    public String toHex(int decimal) {
        return Integer.toHexString(decimal).toUpperCase();
    }
}
