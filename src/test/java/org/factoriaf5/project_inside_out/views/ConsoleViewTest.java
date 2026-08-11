package org.factoriaf5.project_inside_out.views;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.factoriaf5.project_inside_out.controllers.DiaryController;
import org.factoriaf5.project_inside_out.repositories.MomentRepository;
import org.factoriaf5.project_inside_out.repositories.MomentRepositoryImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ConsoleViewTest {

    private final InputStream originalIn = System.in;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outputCapture;
    private DiaryController controller;

    @BeforeEach
    void setUp() {
        outputCapture = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputCapture, true, StandardCharsets.UTF_8));

        MomentRepository repository = new MomentRepositoryImpl();
        controller = new DiaryController(repository);
    }

    @AfterEach
    void tearDown() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    private void runViewWithInput(String simulatedInput) {
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes(StandardCharsets.UTF_8)));
        ConsoleView view = new ConsoleView(controller);
        view.start();
    }

    @Test
    void shouldShowGoodbyeMessageWhenExiting() {
        runViewWithInput("5\n");

        String output = outputCapture.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Hasta la próxima"));
    }

    @Test
    void shouldAddAndListMoment() {
        String simulatedInput = String.join("\n",
                "1",
                "Un día en el parque",
                "01/05/2024",
                "descripción de prueba",
                "1",
                "2",
                "5") + "\n";

        runViewWithInput(simulatedInput);

        String output = outputCapture.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Momento vivído añadido correctamente"));
        assertTrue(output.contains("Un día en el parque"));
    }

    @Test
    void shouldShowMessageWhenNoMomentsToList() {
        runViewWithInput("2\n5\n");

        String output = outputCapture.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("No hay momentos para mostrar"));
    }

    @Test
    void shouldDeleteMoment() {
        String simulatedInput = String.join("\n",
                "1",
                "título",
                "01/05/2024",
                "descripción",
                "1",
                "3",
                "1",
                "5") + "\n";

        runViewWithInput(simulatedInput);

        String output = outputCapture.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Momento vivído eliminado correctamente"));
    }

    @Test
    void shouldShowErrorWhenDeletingNonExistentMoment() {
        runViewWithInput("3\n999\n5\n");

        String output = outputCapture.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("No existe ningún momento con ese identificador"));
    }

    @Test
    void shouldFilterByEmotion() {
        String simulatedInput = String.join("\n",
                "1",
                "título",
                "01/05/2024",
                "descripción",
                "1",
                "4",
                "1",
                "1",
                "5") + "\n";

        runViewWithInput(simulatedInput);

        String output = outputCapture.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Lista de momentos vividos"));
    }

    @Test
    void shouldFilterByExactDate() {
        String simulatedInput = String.join("\n",
                "1",
                "título",
                "01/05/2024",
                "descripción",
                "1",
                "4",
                "2",
                "1",
                "01/05/2024",
                "5") + "\n";

        runViewWithInput(simulatedInput);

        String output = outputCapture.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Lista de momentos vividos"));
    }

    @Test
    void shouldFilterByMonth() {
        String simulatedInput = String.join("\n",
                "1",
                "título",
                "01/05/2024",
                "descripción",
                "1",
                "4",
                "2",
                "2",
                "5",
                "2024",
                "5") + "\n";

        runViewWithInput(simulatedInput);

        String output = outputCapture.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Lista de momentos vividos"));
    }

    @Test
    void shouldShowInvalidOptionMessage() {
        runViewWithInput("9\n5\n");

        String output = outputCapture.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Opción no válida"));
    }
}