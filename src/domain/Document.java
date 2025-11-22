package domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Document {
    private UUID id = UUID.randomUUID();
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime modifiedAt = LocalDateTime.now();
    private DocumentData docData;
    private String title;
    private String passwordHash;

    public Document(DocumentData docData, String title, String passwordHash) {
        this.docData = docData;
        this.title = title;
        this.passwordHash = passwordHash;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getModifiedAt() {
        return modifiedAt;
    }

    public String getTitle() {
        return title;
    }
}