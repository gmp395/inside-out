package org.factoriaf5.project_inside_out.export;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import org.factoriaf5.project_inside_out.models.Moment;
import org.factoriaf5.project_inside_out.views.ConsoleInputReader;

public class MomentCsvExporter {

    private static final String HEADER = "id,title,description,emotion,momentDate,creationDate,modificationDate";

    public void export(List<Moment> moments, String filePath) throws IOException {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(HEADER);
            writer.write(System.lineSeparator());

            for (Moment moment : moments) {
                writer.write(toCsvLine(moment));
                writer.write(System.lineSeparator());
            }
        }
    }

    private String toCsvLine(Moment moment) {
        return moment.getId() + ","
                + escape(moment.getTitle()) + ","
                + escape(moment.getDescription()) + ","
                + moment.getEmotion() + ","
                + moment.getMomentDate().format(ConsoleInputReader.getDateFormatter()) + ","
                + moment.getCreationDate().format(ConsoleInputReader.getDateFormatter()) + ","
                + moment.getModificationDate().format(ConsoleInputReader.getDateFormatter());
    }

    private String escape(String value) {
        if (value.contains(",") || value.contains("\"")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}