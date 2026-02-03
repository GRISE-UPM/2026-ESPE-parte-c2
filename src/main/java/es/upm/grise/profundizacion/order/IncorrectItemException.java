package es.upm.grise.profundizacion.order;

/**
 * Excepción lanzada cuando un Item no cumple con los requisitos de validez
 * (precio negativo o cantidad menor o igual a cero).
 */
public class IncorrectItemException extends Exception {
    // Se puede añadir un serialVersionUID si es necesario, pero para este ejercicio basta con la definición básica.
    private static final long serialVersionUID = 1L;

    public IncorrectItemException() {
        super("El item no es válido (precio negativo o cantidad incorrecta).");
    }
}