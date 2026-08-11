package org.factoriaf5.project_inside_out.views;

public class PasswordGate {

    private static final String CORRECT_PASSWORD = "diario2024";
    private static final int MAX_ATTEMPTS = 3;

    private final ConsoleInputReader input;

    public PasswordGate(ConsoleInputReader input) {
        this.input = input;
    }

    public boolean authenticate() {
        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            String password = input.readLine("Introduce la contraseña: ");
            if (CORRECT_PASSWORD.equals(password)) {
                return true;
            }
            System.out.println("Contraseña incorrecta. Intento " + attempt + " de " + MAX_ATTEMPTS + ".");
        }
        return false;
    }
}
