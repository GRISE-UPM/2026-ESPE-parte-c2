package es.upm.grise.profundizacion.order;

import java.util.Collection;
import java.util.ArrayList;

public class Order {

    // Se usa la interfaz Collection como indica la arquitectura, instanciada como ArrayList
    private Collection<Item> items;

    /**
     * Constructor
     * Requisito: La lista de items deberá estar vacía, pero no nula.
     */
    public Order() {
        this.items = new ArrayList<Item>();
    }

    /**
     * Método para añadir items a la orden.
     * Implementa las reglas de negocio descritas en la especificación.
     * * @param item El item a añadir.
     * @throws IncorrectItemException Si el precio o la cantidad no son válidos.
     */
    public void addItem(Item item) throws IncorrectItemException {
        
        // REGLA 1: El price del item deberá ser mayor o igual a cero.
        if (item.getPrice() < 0) {
            throw new IncorrectItemException();
        }

        // REGLA 2: La quantity del item será mayor que cero.
        if (item.getQuantity() <= 0) {
            throw new IncorrectItemException();
        }

        // REGLA 3 y 4: Gestión de duplicados y precios.
        // Buscamos si el producto ya existe en la lista.
        boolean itemExists = false;

        for (Item existingItem : items) {
            // Comprobamos si es el mismo producto comparando sus IDs
            // (Asumimos que item.getProduct() no es null basado en el diagrama)
            if (existingItem.getProduct().getId() == item.getProduct().getId()) {
                
                // REGLA 3: Si existe y el precio es el mismo, se incrementa la cantidad.
                if (existingItem.getPrice() == item.getPrice()) {
                    int newQuantity = existingItem.getQuantity() + item.getQuantity();
                    existingItem.setQuantity(newQuantity);
                    itemExists = true;
                    break; // Terminamos la búsqueda porque ya actualizamos
                }
                
                // REGLA 4: Si el producto existe pero el precio varía, se trata como un item nuevo.
                // En este caso, el bucle continúa y como 'itemExists' seguirá siendo false (para esta coincidencia exacta),
                // se añadirá al final del método.
            }
        }

        // Si no se encontró un item idéntico (mismo producto Y mismo precio) para actualizar,
        // añadimos el nuevo item a la lista.
        if (!itemExists) {
            items.add(item);
        }
    }

    /**
     * Getter para la colección de items.
     */
    public Collection<Item> getItems() {
        return this.items;
    }
}