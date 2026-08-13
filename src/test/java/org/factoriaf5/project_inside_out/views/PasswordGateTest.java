package org.factoriaf5.project_inside_out.views;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PasswordGateTest {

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

    private PasswordGate gateWithInput(String simulatedInput) {
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes(StandardCharsets.UTF_8)));
        return new PasswordGate(new ConsoleInputReader());
    }

    @Test
    void shouldAuthenticateOnFirstCorrectAttempt() {
        PasswordGate gate = gateWithInput("diario2026\n");

        assertTrue(gate.authenticate());
    }

    @Test
    void shouldAuthenticateAfterRetry() {
        PasswordGate gate = gateWithInput("contraseñaMala\ndiario2026\n");

        assertTrue(gate.authenticate());
    }

    @Test
    void shouldDenyAccessAfterMaxAttempts() {
        PasswordGate gate = gateWithInput("mala1\nmala2\nmala3\n");

        assertFalse(gate.authenticate());
    }
}