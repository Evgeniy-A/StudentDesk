package domain;

public enum Subject {
    PHYSICS(1, "Физика"),
    BIOLOGY(2, "Биология"),
    CHEMISTRY(3, "Химия"),
    GEOGRAPHY(4, "География"),
    GEOMETRY(5, "Геометрия"),
    HISTORY(6, "История"),
    MATH(7, "Математика"),
    LITERATURE(8, "Литература");

    private final String russianName;
    private final int id;

    Subject(int id, String russianName) {
        this.id = id;
        this.russianName = russianName;
    }

    public String getRussianName() {
        return russianName;
    }

    public int getId() {
        return id;
    }

    public static String getRussianNameById(int id) {
        for (Subject subject : Subject.values()) {
            if (subject.getId() == id) {
                return subject.getRussianName();
            }
        }
        return "Алхимия";
    }
}