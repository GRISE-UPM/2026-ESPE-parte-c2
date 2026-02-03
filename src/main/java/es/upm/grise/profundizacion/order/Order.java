package es.upm.grise.profundizacion.order;

import java.util.ArrayList;
import java.util.Collection;

public class Order {

    private Collection<Item> items;

    public Order() {
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) throws IncorrectItemException {

        if (item.getPrice() < 0) {
            throw new IncorrectItemException();
        }

        if (item.getQuantity() <= 0) {
            throw new IncorrectItemException();
        }

        for (Item existingItem : items) {
            if (existingItem.getProduct().equals(item.getProduct())) {
                if (existingItem.getPrice() == item.getPrice()) {
                    existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
                    return;
                }
            }
        }

        items.add(item);
    }

    public Collection<Item> getItems() {
        return this.items;
    }
}