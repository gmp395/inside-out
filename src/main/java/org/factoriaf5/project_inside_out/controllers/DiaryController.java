package org.factoriaf5.project_inside_out.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import org.factoriaf5.project_inside_out.export.MomentCsvExporter;
import org.factoriaf5.project_inside_out.models.Emotion;
import org.factoriaf5.project_inside_out.models.Moment;
import org.factoriaf5.project_inside_out.repositories.MomentRepository;

public class DiaryController {

    private final MomentRepository repository;
    private final MomentCsvExporter csvExporter = new MomentCsvExporter();

    public DiaryController(MomentRepository repository) {
        this.repository = repository;
    }

    public Moment addMoment(String title, String description, Emotion emotion, LocalDate momentDate) {
        return repository.save(title, description, emotion, momentDate);
    }

    public List<Moment> listAllMoments() {
        return repository.findAll();
    }

    public boolean deleteMoment(int id) {
        return repository.deleteById(id);
    }

    public List<Moment> filterByEmotion(Emotion emotion) {
        return repository.findByEmotion(emotion);
    }

    public List<Moment> filterByExactDate(LocalDate date) {
        return repository.findByDate(date);
    }

    public List<Moment> filterByMonth(YearMonth yearMonth) {
        return repository.findByMonth(yearMonth);
    }

    public boolean editTitle(int id, String newTitle) {
        Moment moment = repository.findById(id);
        if (moment == null) {
            return false;
        }
        moment.setTitle(newTitle);
        return true;
    }

    public boolean editDescription(int id, String newDescription) {
        Moment moment = repository.findById(id);
        if (moment == null) {
            return false;
        }
        moment.setDescription(newDescription);
        return true;
    }

    public boolean editEmotion(int id, Emotion newEmotion) {
        Moment moment = repository.findById(id);
        if (moment == null) {
            return false;
        }
        moment.setEmotion(newEmotion);
        return true;
    }

    public boolean editMomentDate(int id, LocalDate newMomentDate) {
        Moment moment = repository.findById(id);
        if (moment == null) {
            return false;
        }
        moment.setMomentDate(newMomentDate);
        return true;
    }

 public boolean exportToCsv(String filePath) {
        try {
            csvExporter.export(repository.findAll(), filePath);
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}