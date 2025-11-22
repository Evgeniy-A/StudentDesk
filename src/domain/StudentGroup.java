package domain;

public enum StudentGroup {
    IVT101(1, "ИВТ-101"),
    IVT202(2, "ИВТ-202"),
    PM13(3, "ПМ-13"),
    FM27(4, "ФМ-27"),
    BIO45(5, "БИО-45"),
    MAT19(6, "МАТ-19");

    private final int id;
    private final String displayName;

    StudentGroup(int id, String displayName) {
        this.id = id;
        this.displayName = displayName;
    }

    public int getId() {
        return id;
    }

    public String getDisplayName() {
        return displayName;
    }
}