package domain;

import java.util.UUID;

public class Student  extends User{
    private String groupName;

    public Student(UUID id, String name, String surname,String groupName) {
        super(id, name, surname, Role.STUDENT);
        this.groupName = groupName;
    }
}
