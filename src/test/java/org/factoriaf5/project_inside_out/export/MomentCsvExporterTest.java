package org.factoriaf5.project_inside_out.export;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import org.factoriaf5.project_inside_out.models.Emotion;
import org.factoriaf5.project_inside_out.models.Moment;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class MomentCsvExporterTest {

    private final MomentCsvExporter exporter = new MomentCsvExporter();

    @Test
    void shouldExportMomentsToCsv(@TempDir Path tempDir) throws IOException {
        Moment moment = new Moment(1, "título", "descripción", Emotion.JOY, LocalDate.of(2024, 5, 1));
        Path csvFile = tempDir.resolve("momentos.csv");

        exporter.export(List.of(moment), csvFile.toString());

        List<String> lines = Files.readAllLines(csvFile);
        assertEquals(2, lines.size());
        assertTrue(lines.get(0).contains("id,title,description"));
        assertTrue(lines.get(1).contains("título"));
        assertTrue(lines.get(1).contains("JOY"));
    }

    @Test
    void shouldEscapeCommasInDescription(@TempDir Path tempDir) throws IOException {
        Moment moment = new Moment(1, "título", "descripción, con comas", Emotion.JOY, LocalDate.of(2024, 5, 1));
        Path csvFile = tempDir.resolve("momentos.csv");

        exporter.export(List.of(moment), csvFile.toString());

        List<String> lines = Files.readAllLines(csvFile);
        assertTrue(lines.get(1).contains("\"descripción, con comas\""));
    }

    @Test
    void shouldExportEmptyListWithOnlyHeader(@TempDir Path tempDir) throws IOException {
        Path csvFile = tempDir.resolve("momentos.csv");

        exporter.export(List.of(), csvFile.toString());

        List<String> lines = Files.readAllLines(csvFile);
        assertEquals(1, lines.size());
    }
}