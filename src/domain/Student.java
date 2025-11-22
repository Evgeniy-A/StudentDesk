package domain;

import java.util.Objects;
import java.util.UUID;

public class Student {
    private final UUID id = UUID.randomUUID();
    private final String name;
    private String surname;
    private StudentGroup studentGroup;


    public Student(String name, String surname, StudentGroup studentGroup) {
        this.name = name;
        this.surname = surname;
        this.studentGroup = studentGroup;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public StudentGroup getStudentGroup() {
        return studentGroup;

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return id.equals(student.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}