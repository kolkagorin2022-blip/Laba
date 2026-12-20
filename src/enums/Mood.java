package enums;

public enum Mood {
    HAPPY("Счастливый"),
    SAD("Грустный"),
    DOUBTFUL("Сомневающийся"),
    DESPERATE("В отчаянии"),
    ANGRY("Злой");

    private final String russianName;

    Mood(String russianName) {
        this.russianName = russianName;
    }

    @Override
    public String toString() {
        return russianName;
    }
}
