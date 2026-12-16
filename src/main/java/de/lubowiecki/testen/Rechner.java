package de.lubowiecki.testen;

public class Rechner {

    private Rechner() {
    }

    public static double plus(double a, double b) {
        return a + b;
    }

    public static double minus(double a, double b) {
        return a - b;
    }

    public static double multi(double a, double b) {
        return a * b;
    }

    public static double div(double a, double b) {
        double result = a / b;
        if(Double.isInfinite(result)) throw new ArithmeticException();
        return result;
    }

    public static int rand() {
        return (int)(Math.random() * 100) + 1;
    }
}