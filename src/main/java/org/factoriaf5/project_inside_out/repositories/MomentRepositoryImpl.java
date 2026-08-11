package org.factoriaf5.project_inside_out.repositories;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.factoriaf5.project_inside_out.models.Emotion;
import org.factoriaf5.project_inside_out.models.Moment;

public class MomentRepositoryImpl implements MomentRepository {

    private final Map<Integer, Moment> moments = new LinkedHashMap<>();
    private int nextId = 1;

    @Override
    public Moment save(String title, String description, Emotion emotion, LocalDate momentDate) {
        Moment moment = new Moment(nextId, title, description, emotion, momentDate);
        moments.put(moment.getId(), moment);
        nextId++;
        return moment;
    }

    @Override
    public List<Moment> findAll() {
        return new ArrayList<>(moments.values());
    }

    @Override
    public Moment findById(int id) {
        return moments.get(id);
    }

    @Override
    public boolean deleteById(int id) {
        return moments.remove(id) != null;
    }

    @Override
    public List<Moment> findByEmotion(Emotion emotion) {
        List<Moment> result = new ArrayList<>();
        for (Moment moment : moments.values()) {
            if (moment.getEmotion() == emotion) {
                result.add(moment);
            }
        }
        return result;
    }

    @Override
    public List<Moment> findByDate(LocalDate date) {
        List<Moment> result = new ArrayList<>();
        for (Moment moment : moments.values()) {
            if (moment.getMomentDate().equals(date)) {
                result.add(moment);
            }
        }
        return result;
    }

    @Override
    public List<Moment> findByMonth(YearMonth yearMonth) {
        List<Moment> result = new ArrayList<>();
        for (Moment moment : moments.values()) {
            if (YearMonth.from(moment.getMomentDate()).equals(yearMonth)) {
                result.add(moment);
            }
        }
        return result;
    }
}