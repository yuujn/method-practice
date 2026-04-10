package com.pluralsight;

public class CompareNumbers {
    public static void main(String[] args) {
        System.out.println(isEven(5));
        System.out.println(isEven(4));
        System.out.println(isPositive(0.));
        System.out.println(isPositive(0.00001));
        System.out.println(isPositive(10));
        System.out.println(isPositive(-0.5));
    }
    static boolean isEven(int number) {
        return number % 2 == 0;
    }
    static boolean isPositive(double number) {
        return number > 0;
    }
}
