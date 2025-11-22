package domain.service;

import domain.Student;
import domain.Subject;
import repository.GradeRepository;

import java.util.UUID;

public class GradeService {
    private final GradeRepository gradeRepository;

    public GradeService(GradeRepository gradeRepository) {
        this.gradeRepository = gradeRepository;
    }

    public Integer getGradeByStudentAndSubject(Student student, Subject subject) {
        UUID studentId = student.getId();
        int subjectId = subject.getId();
        return gradeRepository.getGrade(studentId, subjectId);
    }

}
