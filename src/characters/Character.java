package characters;

import enums.Mood;

import java.util.Objects;

public abstract class Character {
    protected String name;
    protected Mood mood;
    protected boolean isSuspicious;

    public Character(String name) {
        this.name = name;
        this.mood = Mood.HAPPY; // По умолчанию
        this.isSuspicious = false;
    }

    // Абстрактный метод (должен быть реализован в наследниках)
    public abstract void act();

    // Геттеры и сеттеры
    public String getName() { return name; }
    public Mood getMood() { return mood; }
    public void setMood(Mood mood) { this.mood = mood; }
    public boolean isSuspicious() { return isSuspicious; }
    public void setSuspicious(boolean suspicious) { isSuspicious = suspicious; }

    // Переопределение equals, hashCode, toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Character character = (Character) o;
        return isSuspicious == character.isSuspicious &&
                Objects.equals(name, character.name) &&
                mood == character.mood;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, mood, isSuspicious);
    }

    @Override
    public String toString() {
        String suspiciousText = isSuspicious ? "Подозревает" : "Не подозревает";
        return name + " [Настроение: " + mood + ", Подозрительность: " + suspiciousText + "]";
    }
}

