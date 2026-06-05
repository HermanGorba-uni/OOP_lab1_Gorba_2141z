package main;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Printer {

    public void printDouble(String description, double value) {
        System.out.printf("%s = %.6f%n", description, value);
    }

    public void printDate(String format) {
        LocalDateTime now = LocalDateTime.now();
        Locale ukrainianLocale = Locale.forLanguageTag("uk-UA");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format, ukrainianLocale);
        System.out.println("Поточна дата: " + now.format(formatter));
    }
}