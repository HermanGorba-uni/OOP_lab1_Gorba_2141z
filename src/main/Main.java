package main;

import java.util.Scanner;

public class Main {

    public static void main() {
        run();
    }

    static void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Завдання 1.2, Варіант 5 ===");
        System.out.println("Введіть вхідні дані (або натисніть Enter для значень за замовчуванням):");

        double a = readValue(scanner, "a (за замовчуванням 16.5): ", 16.5);
        double b = readValue(scanner, "b (за замовчуванням 3.4):  ", 3.4);
        double x = readValue(scanner, "x (за замовчуванням 0.61): ", 0.61);

        scanner.close();

        Calculator calculator = new Calculator();
        double s = calculator.calcS(a, b, x);
        double Q = calculator.calcQ(a, b, x);

        Printer printer = new Printer();
        System.out.println("\n--- Вхідні дані ---");
        printer.printDouble("a", a);
        printer.printDouble("b", b);
        printer.printDouble("x", x);

        System.out.println("\n--- Результати ---");
        printer.printDouble("s", s);
        printer.printDouble("Q", Q);

        System.out.println("\n--- Дата ---");
        // Format: дд міс рррр  -  dd MMM yyyy
        printer.printDate("dd MMM yyyy");
    }

    private static double readValue(Scanner scanner, String prompt, double defaultValue) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            System.out.println("(використовується значення за замовчуванням " + defaultValue + ")");
            return defaultValue;
        }
        String line = scanner.nextLine().trim();
        if (line.isEmpty()) {
            return defaultValue;
        }
        try {
            return Double.parseDouble(line.replace(',', '.'));
        } catch (NumberFormatException e) {
            System.out.println("Невірний формат, використовується значення за замовчуванням " + defaultValue);
            return defaultValue;
        }
    }
}