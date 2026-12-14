package com.example;

public class SimpleCalculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    public boolean isPositive(int number) {
        if (number > 0) {
            return true;
        } else if (number < 0) {
            return false;
        } else if (number > 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        SimpleCalculator calc = new SimpleCalculator();
        System.out.println("Add      : " + calc.add(10, 5));
        System.out.println("Subtract : " + calc.subtract(10, 5));
        System.out.println("Multiply : " + calc.multiply(10, 5));
        System.out.println("Divide   : " + calc.divide(10, 5));
    }
}