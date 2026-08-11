package org.factoriaf5.project_inside_out.repositories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import org.factoriaf5.project_inside_out.models.Emotion;
import org.factoriaf5.project_inside_out.models.Moment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

class MomentRepositoryImplTest {

    private MomentRepository repository;

    @BeforeEach
    void setUp() {
        repository = new MomentRepositoryImpl();
    }

    @Test
    void shouldSaveMomentAndAssignIncrementalId() {
        Moment first = repository.save("título 1", "desc 1", Emotion.JOY, LocalDate.of(2024, 5, 1));
        Moment second = repository.save("título 2", "desc 2", Emotion.SADNESS, LocalDate.of(2024, 6, 1));

        assertEquals(1, first.getId());
        assertEquals(2, second.getId());
    }

    @Test
    void shouldReturnAllSavedMoments() {
        repository.save("título 1", "desc 1", Emotion.JOY, LocalDate.of(2024, 5, 1));
        repository.save("título 2", "desc 2", Emotion.SADNESS, LocalDate.of(2024, 6, 1));

        List<Moment> all = repository.findAll();

        assertEquals(2, all.size());
    }

    @Test
    void shouldReturnEmptyListWhenNoMomentsSaved() {
        List<Moment> all = repository.findAll();

        assertTrue(all.isEmpty());
    }

    @Test
    void shouldDeleteMomentById() {
        Moment moment = repository.save("título", "desc", Emotion.JOY, LocalDate.of(2024, 5, 1));

        boolean deleted = repository.deleteById(moment.getId());

        assertTrue(deleted);
        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    void shouldReturnFalseWhenDeletingNonExistentId() {
        boolean deleted = repository.deleteById(999);

        assertFalse(deleted);
    }

    @ParameterizedTest
    @EnumSource(Emotion.class)
    void shouldFindMomentsByAnyEmotion(Emotion emotion) {
        Emotion otherEmotion = Emotion.values()[(emotion.ordinal() + 1) % Emotion.values().length];

        repository.save("título", "desc", emotion, LocalDate.of(2024, 5, 1));
        repository.save("otro título", "otra desc", otherEmotion, LocalDate.of(2024, 6, 1));

        List<Moment> found = repository.findByEmotion(emotion);

        assertEquals(1, found.size());
        assertEquals(emotion, found.get(0).getEmotion());
    }

    @Test
    void shouldFindMomentsByExactDate() {
        LocalDate date = LocalDate.of(2024, 5, 1);
        repository.save("título 1", "desc 1", Emotion.JOY, date);
        repository.save("título 2", "desc 2", Emotion.SADNESS, LocalDate.of(2024, 6, 1));

        List<Moment> found = repository.findByDate(date);

        assertEquals(1, found.size());
    }

    @Test
    void shouldFindMomentsByMonth() {
        repository.save("título 1", "desc 1", Emotion.JOY, LocalDate.of(2024, 5, 1));
        repository.save("título 2", "desc 2", Emotion.JOY, LocalDate.of(2024, 5, 20));
        repository.save("título 3", "desc 3", Emotion.SADNESS, LocalDate.of(2024, 6, 1));

        List<Moment> mayMoments = repository.findByMonth(YearMonth.of(2024, 5));

        assertEquals(2, mayMoments.size());
    }
}