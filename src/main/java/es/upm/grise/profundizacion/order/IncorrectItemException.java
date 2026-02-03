package es.upm.grise.profundizacion.order;

public class IncorrectItemException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public IncorrectItemException(String message) {
        super(message);
    }

    public IncorrectItemException(String message, Throwable cause) {
        super(message, cause);
    }
}
