package org.factoriaf5.project_inside_out.views;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import org.factoriaf5.project_inside_out.models.Emotion;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ConsoleInputReaderTest {

    private final InputStream originalIn = System.in;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outputCapture;

    @BeforeEach
    void setUp() {
        outputCapture = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputCapture, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void tearDown() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    private ConsoleInputReader givenInput(String simulatedInput) {
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes(StandardCharsets.UTF_8)));
        return new ConsoleInputReader();
    }

    @Test
    void shouldReadLine() {
        ConsoleInputReader reader = givenInput("Un día en el parque\n");

        String result = reader.readLine("Ingrese el título: ");

        assertEquals("Un día en el parque", result);
    }

    @Test
    void shouldReadValidInt() {
        ConsoleInputReader reader = givenInput("3\n");

        int result = reader.readInt("Ingrese un número: ");

        assertEquals(3, result);
    }

    @Test
    void shouldRetryReadIntWhenInputIsNotANumber() {
        ConsoleInputReader reader = givenInput("abc\n5\n");

        int result = reader.readInt("Ingrese un número: ");

        assertEquals(5, result);
        assertTrue(outputCapture.toString(StandardCharsets.UTF_8).contains("Introduce un número válido"));
    }

    @Test
    void shouldReadValidDate() {
        ConsoleInputReader reader = givenInput("01/05/2024\n");

        LocalDate result = reader.readDate("Ingresa la fecha: ");

        assertEquals(LocalDate.of(2024, 5, 1), result);
    }

    @Test
    void shouldRetryReadDateWhenFormatIsInvalid() {
        ConsoleInputReader reader = givenInput("2/8/25\n01/05/2024\n");

        LocalDate result = reader.readDate("Ingresa la fecha: ");

        assertEquals(LocalDate.of(2024, 5, 1), result);
        assertTrue(outputCapture.toString(StandardCharsets.UTF_8).contains("Formato de fecha no válido"));
    }

    @Test
    void shouldReadEmotionByOption() {
        ConsoleInputReader reader = givenInput("3\n");

        Emotion result = reader.readEmotion();

        assertEquals(Emotion.ANGER, result);
    }
}