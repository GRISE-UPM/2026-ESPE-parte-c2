package es.upm.grise.profundizacion.order;

import java.util.ArrayList;
import java.util.Collection;

public class Order {

    private Collection<Item> items;

    /**
     * Constructor: La lista de items debe estar vacía, pero no nula.
     */
    public Order() {
        this.items = new ArrayList<>();
    }

    /**
     * Añade un item a la orden siguiendo las reglas de negocio[cite: 27, 28].
     */
    public void addItem(Item item) throws IncorrectItemException {
        // Validación: El price debe ser >= 0.
        // Validación: La quantity debe ser > 0.
        if (item.getPrice() < 0 || item.getQuantity() <= 0) {
            throw new IncorrectItemException("Incorrect item data");
        }

        for (Item existingItem : this.items) {
            // Si el producto ya existe en la lista 
            if (sameProduct(existingItem.getProduct(), item.getProduct())) {
                
                // Si el precio es el mismo, se incrementa la cantidad 
                if (Double.compare(existingItem.getPrice(), item.getPrice()) == 0) {
                    existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
                    return; // Terminamos sin añadir un nuevo objeto
                }
                
                // Si el precio varía, el bucle continúa y se añadirá como un nuevo item 
            }
        }

        // Si el producto no existe o existe con distinto precio, se añade a la lista[cite: 29, 37].
        this.items.add(item);
    }

    /**
     * Compara si dos productos son el mismo basándose en su ID[cite: 6, 20].
     */
    private boolean sameProduct(Product first, Product second) {
        if (first == second) {
            return true;
        }
        if (first == null || second == null) {
            return false;
        }
        return first.getId() == second.getId();
    }
    
    public Collection<Item> getItems() {
        return this.items;
    }
}