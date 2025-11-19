package domain;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public abstract class Document<ItemKey, ItemValue> {
    protected UUID id;
    protected String title;
    protected byte[] encryptedContent;
    protected String passwordHash;
    protected LocalDateTime createdAt;
    protected LocalDateTime modifiedAt;

    protected Map<ItemKey, ItemValue> content = new HashMap<>();

    public Document(UUID id, String title, byte[] encryptedContent, String passwordHash) {
        this.id = id;
        this.title = title;
        this.encryptedContent = encryptedContent;
        this.passwordHash = passwordHash;
        this.createdAt = LocalDateTime.now();
        this.modifiedAt = LocalDateTime.now();
    }

    public void setEncryptedContent(byte[] encryptedContent) {
        this.encryptedContent = encryptedContent;
        this.modifiedAt = LocalDateTime.now();
    }

    public void addContent(ItemKey key, ItemValue value) {
        content.put(key, value);
    }

    public ItemValue getValue(ItemKey key) {
        return content.get(key);
    }
}