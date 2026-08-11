package org.factoriaf5.project_inside_out.models;

import java.time.LocalDate;

public class Moment {

    private final int id;
    private String title;
    private String description;
    private Emotion emotion;
    private LocalDate momentDate;
    private final LocalDate creationDate;
    private LocalDate modificationDate;

    public Moment(int id, String title, String description, Emotion emotion, LocalDate momentDate,
                  LocalDate creationDate, LocalDate modificationDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.emotion = emotion;
        this.momentDate = momentDate;
        this.creationDate = creationDate;
        this.modificationDate = modificationDate;
    }

    public Moment(int id, String title, String description, Emotion emotion, LocalDate momentDate) {
        this(id, title, description, emotion, momentDate, LocalDate.now(), LocalDate.now());
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Emotion getEmotion() {
        return emotion;
    }

    public LocalDate getMomentDate() {
        return momentDate;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public LocalDate getModificationDate() {
        return modificationDate;
    }
}