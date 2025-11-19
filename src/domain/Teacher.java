package domain;

import java.util.UUID;

public class Teacher extends User{

    public Teacher(UUID id, String name, String surname) {
        super(id, name, surname, Role.TEACHER);
    }
}