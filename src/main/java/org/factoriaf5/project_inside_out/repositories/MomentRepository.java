package org.factoriaf5.project_inside_out.repositories;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import org.factoriaf5.project_inside_out.models.Emotion;
import org.factoriaf5.project_inside_out.models.Moment;

public interface MomentRepository {

    Moment save(String title, String description, Emotion emotion, LocalDate momentDate);

    List<Moment> findAll();

    Moment findById(int id);

    boolean deleteById(int id);

    List<Moment> findByEmotion(Emotion emotion);

    List<Moment> findByDate(LocalDate date);

    List<Moment> findByMonth(YearMonth yearMonth);
}