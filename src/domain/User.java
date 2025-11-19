package domain;

import java.util.UUID;

public abstract class User {
    private UUID id;
    private String name;
    private String surname;
    private Role role;

    enum Role{
        TEACHER,
        STUDENT
    }

    public User(UUID id, String name, String surname, Role role) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.role = role;
    }
}
