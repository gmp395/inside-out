package org.factoriaf5.project_inside_out.models;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class MomentTest {

    @Test
    void shouldCreateMomentWithGivenData() {
        LocalDate momentDate = LocalDate.of(2024, 5, 1);

        Moment moment = new Moment(1, "Un día en el parque", "descripción", Emotion.JOY, momentDate);

        assertEquals(1, moment.id());
        assertEquals("Un día en el parque", moment.title());
        assertEquals("descripción", moment.description());
        assertEquals(Emotion.JOY, moment.emotion());
        assertEquals(momentDate, moment.momentDate());
    }

    @Test
    void shouldSetCreationDateAndModificationDateToToday() {
        Moment moment = new Moment(1, "título", "desc", Emotion.SADNESS, LocalDate.now());

        assertEquals(LocalDate.now(), moment.creationDate());
        assertEquals(LocalDate.now(), moment.modificationDate());
    }
}