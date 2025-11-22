package repository;

import domain.GradKey;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class GradeRepository {
    private Map<GradKey, Integer> grades = new HashMap<>();
    private LocalDateTime modifiedAt;

    public LocalDateTime getModifiedAt() {
        return modifiedAt;
    }

    public Map<GradKey, Integer> getGrades() {
        return grades;
    }

    public void addGrade(UUID studentId, int subjectID, Integer grade) {
        grades.put(new GradKey(studentId, subjectID), grade);
        modifiedAt = LocalDateTime.now();
    }

    public Integer getGrade(UUID studentId, int subjectID) {
        return grades.get(new GradKey(studentId, subjectID));
    }

    public void removeGrade(UUID studentId, int subjectID) {
        grades.remove(new GradKey(studentId, subjectID));
        modifiedAt = LocalDateTime.now();
    }
}