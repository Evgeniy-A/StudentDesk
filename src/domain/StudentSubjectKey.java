package domain;

import java.util.Objects;

public class StudentSubjectKey {
    private String groupName;
    private Subject subject;
    private String name;
    private String surname;

    public StudentSubjectKey(String groupName,Subject subject, String name, String surname) {
        this.groupName = groupName;
        this.subject = subject;
        this.name = name;
        this.surname = surname;
    }

    public String getGroupName() {
        return groupName;
    }

    public Subject getSubject() {
        return subject;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StudentSubjectKey that = (StudentSubjectKey) o;
        return groupName.equals(that.groupName) &&
               subject == that.subject &&
               name.equals(that.name) &&
               surname.equals(that.surname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(groupName, subject, name, surname);
    }
}