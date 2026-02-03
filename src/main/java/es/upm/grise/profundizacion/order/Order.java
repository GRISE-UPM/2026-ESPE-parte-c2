package es.upm.grise.profundizacion.order;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {

    private final List<Item> items;

    public Order() {
        this.items = new ArrayList<>(); // vacía pero no nula
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void addItem(Item item) throws IncorrectItemException {

        // Validaciones defensivas
        if (item == null) {
            throw new IncorrectItemException("Item cannot be null");
        }

        if (item.getPrice() < 0) {
            throw new IncorrectItemException("Item price must be >= 0");
        }

        if (item.getQuantity() <= 0) {
            throw new IncorrectItemException("Item quantity must be > 0");
        }

        // Reglas del enunciado
        for (Item existingItem : items) {

            boolean sameProduct =
                    existingItem.getProduct().equals(item.getProduct());

            boolean samePrice =
                    Double.compare(existingItem.getPrice(), item.getPrice()) == 0;

            if (sameProduct && samePrice) {
                existingItem.increaseQuantity(item.getQuantity());
                return;
            }
        }

        // Producto nuevo o mismo producto con precio distinto
        items.add(item);
    }
}

