package domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class ScheduleDocument extends Document <GroupNameSubjectKey, LocalDateTime>{

    public ScheduleDocument(UUID id, String title, byte[] encryptedContent, String passwordHash) {
        super(id, title, encryptedContent, passwordHash);
    }

    public void addContent(String groupName, Subject subject, LocalDateTime dateTime) {
        content.put(new GroupNameSubjectKey(groupName, subject), dateTime);
    }

    public LocalDateTime getValue(String groupName, Subject subject) {
       return content.get(new GroupNameSubjectKey(groupName, subject));
    }

}
