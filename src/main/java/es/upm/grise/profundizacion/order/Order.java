package es.upm.grise.profundizacion.order;

import java.util.ArrayList;
import java.util.Collection;

public class Order {

    private Collection<Item> items;

    /*
     * Constructor
     */
    public Order() {
        this.items = new ArrayList<>(); // vacía pero no nula
    }

    /*
     * Method to code / test
     */
    public void addItem(Item item) {

        if (item == null) {
            throw new IncorrectItemException("Item cannot be null");
        }

        if (item.getPrice() < 0) {
            throw new IncorrectItemException("Item price must be >= 0");
        }

        if (item.getQuantity() <= 0) {
            throw new IncorrectItemException("Item quantity must be > 0");
        }

        for (Item existingItem : items) {

            boolean sameProduct =
                    existingItem.getProduct().getId() == item.getProduct().getId();

            boolean samePrice =
                    existingItem.getPrice() == item.getPrice();

            if (sameProduct && samePrice) {
                // mismo producto y mismo precio → sumar cantidades
                existingItem.setQuantity(
                        existingItem.getQuantity() + item.getQuantity()
                );
                return;
            }
        }

        // producto nuevo o mismo producto con precio distinto
        items.add(item);
    }

    /*
     * Setters/getters
     */
    public Collection<Item> getItems() {
        return this.items;
    }
}


