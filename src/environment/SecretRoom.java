package environment;

public record SecretRoom(String name, boolean isHidden) {
    // В record автоматически создаются конструктор, геттеры, equals, hashCode, toString
}

