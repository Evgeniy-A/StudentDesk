package repository;

import domain.DocumentData;
import domain.GradKey;
import domain.Student;
import domain.Subject;
import javax.json.Json;
import javax.json.JsonObject;
import javax.json.JsonObjectBuilder;
import javax.json.JsonWriter;
import java.io.StringWriter;
import java.util.Map;


public class DocumentFormater {
    private final DocumentData documentData;

    public DocumentFormater(DocumentData documentData) {
        this.documentData = documentData;
    }

    // Джейсон для работы в качестве БД (хранит только id вида: id студент_id предмета оценка)
    public String generateJsonGrades() {
        JsonObjectBuilder builder = Json.createObjectBuilder();

        for (Map.Entry<GradKey, Integer> entry : documentData.getGradeRepository().getGrades().entrySet()) {
            GradKey key = entry.getKey();
            builder.add(key.studentId().toString() + "_" + key.subjectID(),
                    entry.getValue() != null ? entry.getValue() : 0);
        }

        JsonObject jsonObject = builder.build();
        StringWriter sw = new StringWriter();

        try (JsonWriter writer = Json.createWriter(sw)) {
            writer.writeObject(jsonObject);
        }
        return sw.toString();
    }

    public String generateReadablyStringGrades() {
        StringBuilder result = new StringBuilder();

        for (Map.Entry<GradKey, Integer> entry : documentData.getGradeRepository().getGrades().entrySet()) {
            GradKey key = entry.getKey();

            Student student = documentData.getStudentGroupRepository().foundStudentById(key.studentId());
            String subject = Subject.getRussianNameById(key.subjectID());
            int grade = entry.getValue();

            result.append(formatGradeLine(student, subject, grade)).append("\n");
        }
        return result.toString();
    }

    public String formatGradeLine(Student student, String subject, int grade) {
        return String.format("%-8s %-15s %-12s %-12s %d",
                student.getStudentGroup().getDisplayName(),
                student.getSurname(),
                student.getName(),
                subject,
                grade);
    }

}