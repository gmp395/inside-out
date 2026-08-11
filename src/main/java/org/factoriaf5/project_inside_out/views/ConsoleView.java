package org.factoriaf5.project_inside_out.views;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import org.factoriaf5.project_inside_out.controllers.DiaryController;
import org.factoriaf5.project_inside_out.models.Emotion;
import org.factoriaf5.project_inside_out.models.Moment;

public class ConsoleView {

    private final DiaryController controller;
    private final ConsoleInputReader input = new ConsoleInputReader();
    private final MomentEditor momentEditor;

    public ConsoleView(DiaryController controller) {
        this.controller = controller;
        this.momentEditor = new MomentEditor(input, controller);
    }

    public void start() {
        boolean running = true;
        while (running) {
            showMenu();
            int option = input.readInt("Seleccione una opción: ");
            switch (option) {
                case 1 -> addMoment();
                case 2 -> listAllMoments();
                case 3 -> deleteMoment();
                case 4 -> filterMoments();
                case 5 -> momentEditor.edit();
                case 6 -> running = false;
                default -> System.out.println("Opción no válida.");
            }
        }
        System.out.println("Hasta la próxima!!!");
    }

    private void showMenu() {
        System.out.println("\nMy diario:");
        System.out.println("1. Añadir momento");
        System.out.println("2. Ver todos los momentos disponibles");
        System.out.println("3. Eliminar un momento");
        System.out.println("4. Filtrar los momentos");
        System.out.println("5. Modificar un momento");
        System.out.println("6. Salir");
    }

    private void addMoment() {
        String title = input.readLine("Ingrese el título: ");
        LocalDate momentDate = input.readDate("Ingresa la fecha (dd/mm/yyyy): ");
        String description = input.readLine("Ingrese la descripción: ");
        Emotion emotion = input.readEmotion();

        controller.addMoment(title, description, emotion, momentDate);
        System.out.println("Momento vivído añadido correctamente.");
    }

    private void listAllMoments() {
        printMoments(controller.listAllMoments());
    }

    private void deleteMoment() {
        int id = input.readInt("Ingresa el identificador del momento: ");
        boolean deleted = controller.deleteMoment(id);
        System.out.println(deleted
                ? "Momento vivído eliminado correctamente."
                : "No existe ningún momento con ese identificador.");
    }

    private void filterMoments() {
        System.out.println("\nFiltrar por ...:");
        System.out.println("1. Emoción");
        System.out.println("2. Fecha");
        int option = input.readInt("Ingrese una opción: ");

        if (option == 1) {
            printMoments(controller.filterByEmotion(input.readEmotion()));
        } else if (option == 2) {
            filterByDateOrMonth();
        } else {
            System.out.println("Opción no válida.");
        }
    }

    private void filterByDateOrMonth() {
        System.out.println("\nFiltrar por fecha ...:");
        System.out.println("1. Fecha exacta");
        System.out.println("2. Mes");
        int option = input.readInt("Ingrese una opción: ");

        if (option == 1) {
            LocalDate date = input.readDate("Ingresa la fecha (dd/mm/yyyy): ");
            printMoments(controller.filterByExactDate(date));
        } else if (option == 2) {
            int month = input.readInt("Ingrese el mes (1-12): ");
            int year = input.readInt("Ingrese el año: ");
            printMoments(controller.filterByMonth(YearMonth.of(year, month)));
        } else {
            System.out.println("Opción no válida.");
        }
    }

    private void printMoments(List<Moment> moments) {
        if (moments.isEmpty()) {
            System.out.println("No hay momentos para mostrar.");
            return;
        }
        System.out.println("\nLista de momentos vividos:");
        for (Moment moment : moments) {
            System.out.printf("%d. Ocurrio el: %s. Título: %s. Descripción: %s. Emoción: %s%n",
                    moment.getId(),
                    moment.getMomentDate().format(ConsoleInputReader.getDateFormatter()),
                    moment.getTitle(),
                    moment.getDescription(),
                    moment.getEmotion());
        }
    }
}