package org.factoriaf5.project_inside_out;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.factoriaf5.project_inside_out.controllers.DiaryController;
import org.factoriaf5.project_inside_out.repositories.MomentRepository;
import org.factoriaf5.project_inside_out.repositories.MomentRepositoryImpl;
import org.factoriaf5.project_inside_out.views.ConsoleInputReader;
import org.factoriaf5.project_inside_out.views.ConsoleView;
import org.factoriaf5.project_inside_out.views.PasswordGate;

public final class App {

    private App() {
    }

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        ConsoleInputReader input = new ConsoleInputReader();
        PasswordGate passwordGate = new PasswordGate(input);

        if (!passwordGate.authenticate()) {
            System.out.println("Acceso denegado.");
            return;
        }

        MomentRepository repository = new MomentRepositoryImpl();
        DiaryController controller = new DiaryController(repository);
        ConsoleView view = new ConsoleView(controller);
        view.start();
    }
}