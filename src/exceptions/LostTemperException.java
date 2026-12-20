package exceptions;

public class LostTemperException extends Exception {
    public LostTemperException(String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        return "Исключение (Потеря терпения): " + super.getMessage();
    }
}
