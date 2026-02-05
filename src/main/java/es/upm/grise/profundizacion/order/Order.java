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
        
        // Buscar si ya existe un item con el mismo producto
        Item existingItem = null;
        for (Item i : items) {
            if (i.getProduct().getId() == item.getProduct().getId()) {
                existingItem = i;
                break;
            }
        }
        
        // Si existe un item con el mismo producto
        if (existingItem != null) {
            // Si el precio es el mismo, incrementar la cantidad
            if (existingItem.getPrice() == item.getPrice()) {
                existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
            } else {
                // Si el precio es diferente, añadir el nuevo item a la lista
                items.add(item);
            }
        } else {
            // Si no existe, añadir el item a la lista
            items.add(item);
        }
    }
    
	/*
	 * Setters/getters
	 */
    public Collection<Item> getItems() {
    	
    	return this.items;
    	
    }

}

