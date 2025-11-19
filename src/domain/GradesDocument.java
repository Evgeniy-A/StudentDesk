package domain;

import java.util.UUID;

public class GradesDocument extends Document <StudentSubjectKey, Integer> {

    public GradesDocument(UUID id, String title, byte[] encryptedContent, String passwordHash) {
        super(id, title, encryptedContent, passwordHash);
    }

    public void addGrade (String groupName, Subject subject, String name, String surname, Integer grade) {
        content.put(new StudentSubjectKey
                (groupName, subject, name, surname), grade);
    }

    public Integer getGrade(StudentSubjectKey key) {
       return content.get(key);
    }
}