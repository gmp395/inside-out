package org.factoriaf5.project_inside_out.views;

import org.factoriaf5.project_inside_out.controllers.DiaryController;

public class MomentEditor {

    private final ConsoleInputReader input;
    private final DiaryController controller;

    public MomentEditor(ConsoleInputReader input, DiaryController controller) {
        this.input = input;
        this.controller = controller;
    }

    public void edit() {
        int id = input.readInt("Ingresa el identificador del momento a modificar: ");

        System.out.println("\n¿Qué dato quieres modificar?");
        System.out.println("1. Título");
        System.out.println("2. Descripción");
        System.out.println("3. Emoción");
        System.out.println("4. Fecha del momento");
        int option = input.readInt("Ingrese una opción: ");

        boolean updated = switch (option) {
            case 1 -> controller.editTitle(id, input.readLine("Nuevo título: "));
            case 2 -> controller.editDescription(id, input.readLine("Nueva descripción: "));
            case 3 -> controller.editEmotion(id, input.readEmotion());
            case 4 -> controller.editMomentDate(id, input.readDate("Nueva fecha (dd/mm/yyyy): "));
            default -> {
                System.out.println("Opción no válida.");
                yield false;
            }
        };

        if (option >= 1 && option <= 4) {
            System.out.println(updated
                    ? "Momento vivído modificado correctamente."
                    : "No existe ningún momento con ese identificador.");
        }
    }
}