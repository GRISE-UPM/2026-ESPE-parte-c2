package es.upm.grise.profundizacion.order;

import java.util.ArrayList;
import java.util.Collection;

public class Order {

    private Collection<Item> items;

	/*
	 * Constructor
	 */
    public Order() {
        this.items = new ArrayList<>();
    }

	/*
	 * Method to code / test
	 */
    public void addItem(Item item) throws IncorrectItemException {
        
        // Validar que el precio sea mayor o igual a cero
        if (item.getPrice() < 0) {
            throw new IncorrectItemException("El precio del item debe ser mayor o igual a cero");
        }
        
        // Validar que la cantidad sea mayor que cero
        if (item.getQuantity() <= 0) {
            throw new IncorrectItemException("La cantidad del item debe ser mayor que cero");
        }
        
        // Buscar si el producto ya existe en la lista
        for (Item existingItem : items) {
            // Si el producto es el mismo (mismo id)
            if (existingItem.getProduct().getId() == item.getProduct().getId()) {
                // Si el precio es el mismo, incrementar la cantidad
                if (existingItem.getPrice() == item.getPrice()) {
                    existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
                    return;
                }
                // Si el precio es diferente, se añadirá como nuevo item (continúa el loop)
            }
        }
        
        // Si no existe el producto o tiene precio diferente, añadir a la lista
        items.add(item);
    }
    
	/*
	 * Setters/getters
	 */
    public Collection<Item> getItems() {
    	
    	return this.items;
    	
    }

}
