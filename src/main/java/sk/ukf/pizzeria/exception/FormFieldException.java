package sk.ukf.pizzeria.exception;

public class FormFieldException extends RuntimeException {

    private final String field;

    public FormFieldException(String field, String message) {
        super(message);
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
