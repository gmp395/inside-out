package org.factoriaf5.project_inside_out.models;

import java.time.LocalDate;

public record Moment(
        int id,
        String title,
        String description,
        Emotion emotion,
        LocalDate momentDate,
        LocalDate creationDate,
        LocalDate modificationDate
) {

    public Moment(int id, String title, String description, Emotion emotion, LocalDate momentDate) {
        this(id, title, description, emotion, momentDate, LocalDate.now(), LocalDate.now());
    }
}