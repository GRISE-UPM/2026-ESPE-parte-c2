package es.upm.grise.profundizacion.order;

public class IncorrectItemException extends Exception {
    
    public IncorrectItemException() {
        super("Item incorrecto: precio o cantidad no válidos");
    }
    
    public IncorrectItemException(String mensaje) {
        super(mensaje);
    }
}
