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
    public void addItem(Item item) {
        if (item.getPrice() < 0) {
            throw new IncorrectItemException("Item price must be >= 0");
        }
        if (item.getQuantity() <= 0) {
            throw new IncorrectItemException("Item quantity must be > 0");
        }

        for (Item existing : this.items) {
            if (existing.getProduct().getId() == item.getProduct().getId()) {
                if (Double.compare(existing.getPrice(), item.getPrice()) == 0) {
                    existing.setQuantity(existing.getQuantity() + item.getQuantity());
                    return;
                }
            }
        }

        this.items.add(item);
    }

    /*
     * Setters/getters
     */
    public Collection<Item> getItems() {
        return this.items;
    }

}
