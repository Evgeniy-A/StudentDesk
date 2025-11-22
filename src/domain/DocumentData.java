package domain;

import repository.GradeRepository;
import repository.StudentGroupRepository;

public class DocumentData {
   private GradeRepository gradeRepository;
   private StudentGroupRepository studentGroupRepository;

    public DocumentData(GradeRepository gradeRepository, StudentGroupRepository studentGroupRepository) {
        this.gradeRepository = gradeRepository;
        this.studentGroupRepository = studentGroupRepository;
    }

    public GradeRepository getGradeRepository() {
        return gradeRepository;
    }

    public StudentGroupRepository getStudentGroupRepository() {
        return studentGroupRepository;
    }
}