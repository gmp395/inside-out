package org.factoriaf5.project_inside_out.controllers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import org.factoriaf5.project_inside_out.models.Emotion;
import org.factoriaf5.project_inside_out.models.Moment;
import org.factoriaf5.project_inside_out.repositories.MomentRepository;
import org.factoriaf5.project_inside_out.repositories.MomentRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class DiaryControllerTest {

    private DiaryController controller;

    @BeforeEach
    void setUp() {
        MomentRepository repository = new MomentRepositoryImpl();
        controller = new DiaryController(repository);
    }

    @Test
    void shouldAddMoment() {
        Moment moment = controller.addMoment("título", "desc", Emotion.JOY, LocalDate.of(2024, 5, 1));

        assertEquals("título", moment.getTitle());
        assertEquals(1, moment.getId());
    }

    @Test
    void shouldListAllMoments() {
        controller.addMoment("título 1", "desc 1", Emotion.JOY, LocalDate.of(2024, 5, 1));
        controller.addMoment("título 2", "desc 2", Emotion.SADNESS, LocalDate.of(2024, 6, 1));

        List<Moment> all = controller.listAllMoments();

        assertEquals(2, all.size());
    }

    @Test
    void shouldDeleteMoment() {
        Moment moment = controller.addMoment("título", "desc", Emotion.JOY, LocalDate.of(2024, 5, 1));

        boolean deleted = controller.deleteMoment(moment.getId());

        assertTrue(deleted);
        assertTrue(controller.listAllMoments().isEmpty());
    }

    @Test
    void shouldReturnFalseWhenDeletingNonExistentMoment() {
        boolean deleted = controller.deleteMoment(999);

        assertFalse(deleted);
    }

    @Test
    void shouldFilterMomentsByEmotion() {
        controller.addMoment("título 1", "desc 1", Emotion.JOY, LocalDate.of(2024, 5, 1));
        controller.addMoment("título 2", "desc 2", Emotion.SADNESS, LocalDate.of(2024, 6, 1));

        List<Moment> joyMoments = controller.filterByEmotion(Emotion.JOY);

        assertEquals(1, joyMoments.size());
    }

    @Test
    void shouldFilterMomentsByExactDate() {
        LocalDate date = LocalDate.of(2024, 5, 1);
        controller.addMoment("título 1", "desc 1", Emotion.JOY, date);
        controller.addMoment("título 2", "desc 2", Emotion.SADNESS, LocalDate.of(2024, 6, 1));

        List<Moment> found = controller.filterByExactDate(date);

        assertEquals(1, found.size());
    }

    @Test
    void shouldFilterMomentsByMonth() {
        controller.addMoment("título 1", "desc 1", Emotion.JOY, LocalDate.of(2024, 5, 1));
        controller.addMoment("título 2", "desc 2", Emotion.JOY, LocalDate.of(2024, 5, 20));
        controller.addMoment("título 3", "desc 3", Emotion.SADNESS, LocalDate.of(2024, 6, 1));

        List<Moment> mayMoments = controller.filterByMonth(YearMonth.of(2024, 5));

        assertEquals(2, mayMoments.size());
    }

    @Test
    void shouldExportToCsv(@TempDir Path tempDir) throws IOException {
        controller.addMoment("título", "desc", Emotion.JOY, LocalDate.of(2024, 5, 1));
        Path csvFile = tempDir.resolve("momentos.csv");

        boolean exported = controller.exportToCsv(csvFile.toString());

        assertTrue(exported);
        List<String> lines = Files.readAllLines(csvFile);
        assertEquals(2, lines.size());
    }
}