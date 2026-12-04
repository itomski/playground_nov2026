package de.lubowiecki.lang;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class MultilingualTest {

    public static void main(String[] args) {

        double preis = 10.99;

        Locale.setDefault(Locale.GERMANY); // Änderung der Sprach/Land-Einstellung

        System.out.printf("%.2f \n", preis); // Wird lokalisiert

        String str = LocalDate.now().format(DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG));
        System.out.println(str);

        ResourceBundle bundle = ResourceBundle.getBundle("messages");

        System.out.println(bundle.getString("welcome"));
        System.out.println(bundle.getString("question"));

        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        System.out.println(bundle.getString("greeting") + " " + name);
    }
}
