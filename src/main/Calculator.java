package main;

public class Calculator {

    // s = x^3 * tg^2(x+b)^2 + a / sqrt(x+b)
    public double calcS(double a, double b, double x) {
        double tanVal = Math.tan(x + b);
        double s = Math.pow(x, 3) * Math.pow(tanVal, 2) * Math.pow(x + b, 2)
                + a / Math.sqrt(x + b);
        return s;
    }

    // Q = (b*x^2 - a) / (e^(a*x) - 1)
    public double calcQ(double a, double b, double x) {
        double numerator = b * Math.pow(x, 2) - a;
        double denominator = Math.exp(a * x) - 1;
        double Q = numerator / denominator;
        return Q;
    }
}