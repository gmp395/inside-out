package org.factoriaf5.project_inside_out.views;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import org.factoriaf5.project_inside_out.controllers.DiaryController;
import org.factoriaf5.project_inside_out.models.Emotion;
import org.factoriaf5.project_inside_out.models.Moment;
import org.factoriaf5.project_inside_out.repositories.MomentRepository;
import org.factoriaf5.project_inside_out.repositories.MomentRepositoryImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MomentEditorTest {

    private final InputStream originalIn = System.in;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outputCapture;
    private DiaryController controller;
    private Moment existingMoment;

    @BeforeEach
    void setUp() {
        outputCapture = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputCapture, true, StandardCharsets.UTF_8));

        MomentRepository repository = new MomentRepositoryImpl();
        controller = new DiaryController(repository);
        existingMoment = controller.addMoment("título original", "desc original", Emotion.JOY,
                LocalDate.of(2024, 5, 1));
    }

    @AfterEach
    void tearDown() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    private void runEditorWithInput(String simulatedInput) {
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes(StandardCharsets.UTF_8)));
        ConsoleInputReader input = new ConsoleInputReader();
        MomentEditor editor = new MomentEditor(input, controller);
        editor.edit();
    }

    @Test
    void shouldEditTitle() {
        String simulatedInput = existingMoment.getId() + "\n1\nnuevo título\n";

        runEditorWithInput(simulatedInput);

        String output = outputCapture.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Momento vivído modificado correctamente"));
        assertEquals("nuevo título", existingMoment.getTitle());
    }

    @Test
    void shouldEditDescription() {
        String simulatedInput = existingMoment.getId() + "\n2\nnueva descripción\n";

        runEditorWithInput(simulatedInput);

        String output = outputCapture.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Momento vivído modificado correctamente"));
        assertEquals("nueva descripción", existingMoment.getDescription());
    }

    @Test
    void shouldEditEmotion() {
        String simulatedInput = existingMoment.getId() + "\n3\n2\n";

        runEditorWithInput(simulatedInput);

        String output = outputCapture.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Momento vivído modificado correctamente"));
        assertEquals(Emotion.SADNESS, existingMoment.getEmotion());
    }

    @Test
    void shouldEditMomentDate() {
        String simulatedInput = existingMoment.getId() + "\n4\n20/06/2024\n";

        runEditorWithInput(simulatedInput);

        String output = outputCapture.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Momento vivído modificado correctamente"));
        assertEquals(LocalDate.of(2024, 6, 20), existingMoment.getMomentDate());
    }

    @Test
    void shouldShowErrorWhenEditingNonExistentMoment() {
        String simulatedInput = "999\n1\nnuevo título\n";

        runEditorWithInput(simulatedInput);

        String output = outputCapture.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("No existe ningún momento con ese identificador"));
    }

    @Test
    void shouldShowInvalidOptionMessage() {
        String simulatedInput = existingMoment.getId() + "\n9\n";

        runEditorWithInput(simulatedInput);

        String output = outputCapture.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Opción no válida"));
    }
}