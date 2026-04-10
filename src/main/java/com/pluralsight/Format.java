package com.pluralsight;

public class Format {
    public static void main(String[] args) {
        System.out.println(formatName("Bob", "Smith"));
        String name = formatName("Jimmy", "John");
        System.out.println(name);
    }
    static String formatName(String first, String last) {
        return String.format("%s, %s", last, first);
    }
}
