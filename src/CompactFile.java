import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;
void main() {
    Scanner scanner = new Scanner(System.in);

    System.out.println("=== Завдання 1.1, Варіант 5 (Compact File) ===");
    System.out.println("Введіть вхідні дані (Enter — значення за замовчуванням):");

    double a;
    System.out.print("a (за замовчуванням 16.5): ");
    String line = scanner.hasNextLine() ? scanner.nextLine().trim() : "";
    if (line.isEmpty()) {
        a = 16.5;
    } else {
        try {
            a = Double.parseDouble(line.replace(',', '.'));
        } catch (NumberFormatException e) {
            System.out.println("Невірний формат для a, використовується 16.5");
            a = 16.5;
        }
    }

    double b;
    System.out.print("b (за замовчуванням 3.4): ");
    line = scanner.hasNextLine() ? scanner.nextLine().trim() : "";
    if (line.isEmpty()) {
        b = 3.4;
    } else {
        try {
            b = Double.parseDouble(line.replace(',', '.'));
        } catch (NumberFormatException e) {
            System.out.println("Невірний формат для b, використовується 3.4");
            b = 3.4;
        }
    }

    double x;
    System.out.print("x (за замовчуванням 0.61): ");
    line = scanner.hasNextLine() ? scanner.nextLine().trim() : "";
    if (line.isEmpty()) {
        x = 0.61;
    } else {
        try {
            x = Double.parseDouble(line.replace(',', '.'));
        } catch (NumberFormatException e) {
            System.out.println("Невірний формат для x, використовується 0.61");
            x = 0.61;
        }
    }

    scanner.close();

    // Обчислення
    // s = x^3 * tan^2(x+b) * (x+b)^2 + a / sqrt(x+b)
    double tanVal = Math.tan(x + b);
    double s = Math.pow(x, 3) * Math.pow(tanVal, 2) * Math.pow(x + b, 2)
            + a / Math.sqrt(x + b);

    // Q = (b*x^2 - a) / (e^(a*x) - 1)
    double q = (b * Math.pow(x, 2) - a) / (Math.exp(a * x) - 1);

    // Виведення
    System.out.println();
    System.out.println("--- Вхідні дані ---");
    System.out.printf("a = %.6f%n", a);
    System.out.printf("b = %.6f%n", b);
    System.out.printf("x = %.6f%n", x);

    System.out.println();
    System.out.println("--- Результати ---");
    System.out.printf("s = %.6f%n", s);
    System.out.printf("Q = %.6f%n", q);

    // Дата
    System.out.println();
    System.out.println("--- Дата ---");
    Locale ukrainianLocale = Locale.forLanguageTag("uk-UA");
    LocalDateTime now = LocalDateTime.now();
    System.out.println("Поточна дата: " + now.format(DateTimeFormatter.ofPattern("dd MMM yyyy", ukrainianLocale)));
}