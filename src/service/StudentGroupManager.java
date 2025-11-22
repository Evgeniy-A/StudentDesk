package service;

import domain.StudentGroup;
import domain.Student;
import java.util.*;

public class StudentGroupManager {
    private final Map<StudentGroup, List<Student>> groupStudents = new HashMap<>();

    public void addStudentToGroup(Student student) {
       groupStudents
               .computeIfAbsent(student.getStudentGroup(), k -> new ArrayList<>())
               .add(student);
    }

    public Student foundStudentById(UUID id) {
        for (List<Student> students : groupStudents.values()) {
                 for (Student student : students) {
                     if (student.getId().equals(id)) {
                         return student;
                     }
                 }
            }
        throw new IllegalArgumentException("Такого студента нет");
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
        }
    }

    public List<Student> getAllStudents() {
        List<Student> allStudents = new ArrayList<>();
        for (List<Student> students : groupStudents.values()) {
            allStudents.addAll(students);
        }
        return allStudents;
    }
}