package es.upm.grise.profundizacion.order;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private List<Item> items;

    public Order() {
        items = new ArrayList<>();
    }

    public void addItem(Item item) {

        if (item == null)
            throw new IncorrectItemException("Item null");

        if (item.getPrice() < 0)
            throw new IncorrectItemException("Price negativo");

        if (item.getQuantity() <= 0)
            throw new IncorrectItemException("Cantidad inválida");

        for (Item existing : items) {

            boolean sameProduct =
                    existing.getProduct().getId() == item.getProduct().getId();

            boolean samePrice =
                    existing.getPrice() == item.getPrice();

            if (sameProduct && samePrice) {
                existing.increaseQuantity(item.getQuantity());
                return;
            }
        }

        items.add(item);
    }

    public double calculateTotalAmount() {

        double total = 0;

        for (Item item : items) {
            total += item.getPrice() * item.getQuantity();
        }

        return total;
    }

    public List<Item> getItems() {
        return items;
    }
}
