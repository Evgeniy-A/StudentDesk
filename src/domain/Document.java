package domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Document {
    private UUID id = UUID.randomUUID();
    private DocumentData docData;
    private LocalDateTime modifiedAt;
    private String title;

    public Document(DocumentData docData, String title) {
        this.docData = docData;
        this.title = title;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getModifiedAt() {
        return modifiedAt;
    }

    public String getTitle() {
        return title;
    }
}