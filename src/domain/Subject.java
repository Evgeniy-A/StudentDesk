package domain;

public enum Subject {
    PHYSICS("Физика"),
    BIOLOGY("Биология"),
    CHEMISTRY("Химия"),
    GEOGRAPHY("География"),
    GEOMETRY("Геометрия"),
    HISTORY("История"),
    MATH("Математика"),
    LITERATURE("Литература");

    private final String russianName;

    Subject(String russianName) {
        this.russianName = russianName;
    }
}