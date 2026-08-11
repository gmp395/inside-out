package org.factoriaf5.project_inside_out.controllers;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import org.factoriaf5.project_inside_out.models.Emotion;
import org.factoriaf5.project_inside_out.models.Moment;
import org.factoriaf5.project_inside_out.repositories.MomentRepository;

public class DiaryController {

    private final MomentRepository repository;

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
}