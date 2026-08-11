package org.factoriaf5.project_inside_out.models;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class MomentTest {

    @Test
    void shouldCreateMomentWithGivenData() {
        LocalDate momentDate = LocalDate.of(2024, 5, 1);

        Moment moment = new Moment(1, "Un día en el parque", "descripción", Emotion.JOY, momentDate);

        assertEquals(1, moment.getId());
        assertEquals("Un día en el parque", moment.getTitle());
        assertEquals("descripción", moment.getDescription());
        assertEquals(Emotion.JOY, moment.getEmotion());
        assertEquals(momentDate, moment.getMomentDate());
    }

    @Test
    void shouldSetCreationDateAndModificationDateToToday() {
        Moment moment = new Moment(1, "título", "desc", Emotion.SADNESS, LocalDate.now());

        assertEquals(LocalDate.now(), moment.getCreationDate());
        assertEquals(LocalDate.now(), moment.getModificationDate());
    }
}