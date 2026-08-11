package org.factoriaf5.project_inside_out.views;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import org.factoriaf5.project_inside_out.models.Emotion;

public class ConsoleInputReader {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

    public String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Introduce un número válido: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    public LocalDate readDate(String prompt) {
        while (true) {
            String input = readLine(prompt);
            try {
                return LocalDate.parse(input, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Formato de fecha no válido, usa dd/mm/yyyy.");
            }
        }
    }

    public Emotion readEmotion() {
        System.out.println("\nSelecciona una emoción:");
        Emotion[] emotions = Emotion.values();
        for (int i = 0; i < emotions.length; i++) {
            System.out.println((i + 1) + ". " + emotions[i]);
        }
        int option = readInt("Ingrese su opción: ");
        return emotions[option - 1];
    }

    public static DateTimeFormatter getDateFormatter() {
        return DATE_FORMATTER;
    }
}