package sk.ukf.pizzeria.exception;

public class InvalidPasswordException extends RuntimeException {

    public InvalidPasswordException() {
        super("Aktuálne heslo nie je správne");
    }
}
