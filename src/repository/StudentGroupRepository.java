package repository;

import domain.StudentGroup;
import domain.Student;

import java.time.LocalDateTime;
import java.util.*;

public class StudentGroupRepository {
    private final Map<StudentGroup, List<Student>> groupStudents = new HashMap<>();
    private final Map<UUID, Student> allStudents = new HashMap<>();
    private LocalDateTime modifiedAt;

    public LocalDateTime getModifiedAt() {
        return modifiedAt;
    }

    public Map<StudentGroup, List<Student>> getGroupStudents() {
        return groupStudents;
    }

    public void addStudentToGroup(Student student) {
       groupStudents
               .computeIfAbsent(student.getStudentGroup(), k -> new ArrayList<>())
               .add(student);
       allStudents.put(student.getId(), student);
        modifiedAt = LocalDateTime.now();
    }

    public Student foundStudentById(UUID id) {
       Student student = allStudents.get(id);
       if (student == null) {
           throw new IllegalArgumentException("Такого студента нет");
       }
       return student;
    }

    public List<Student> getStudentsByGroup(StudentGroup group) {
        List<Student> studentsOfGroup = groupStudents.get(group);
        if (studentsOfGroup != null && !studentsOfGroup.isEmpty()) {
            return new ArrayList<>(studentsOfGroup);
        }
        throw new IllegalArgumentException("В группе нет студентов");
    }

    public void removeStudent(Student student) {
        List<Student> students = groupStudents.get(student.getStudentGroup());
        if (students != null) {
            students.remove(student);
            allStudents.remove(student.getId());
        }
        if (students.isEmpty()) {
            groupStudents.remove(student.getStudentGroup());
        }
        modifiedAt = LocalDateTime.now();
    }

    public List<Student> getAllStudents() {
        return new ArrayList<Student>(allStudents.values());
    }
}