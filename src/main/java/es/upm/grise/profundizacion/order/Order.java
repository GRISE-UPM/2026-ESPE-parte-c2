import java.util.ArrayList;
import java.util.Collection;

public class Order {

    private Collection<Item> items;

    /*
     * Constructor
     */
    public Order() {
        // La lista debe estar vacía pero no nula
        this.items = new ArrayList<>();
    }

    /*
     * Method to code / test
     */
    public void addItem(Item item) {

        // Validaciones
        if (item.getPrice() < 0) {
            throw new IncorrectItemException("Item price must be greater or equal to zero");
        }

        if (item.getQuantity() <= 0) {
            throw new IncorrectItemException("Item quantity must be greater than zero");
        }

        // Buscar si el producto ya existe en la orden
        for (Item existingItem : items) {

            if (existingItem.getProduct().getId() == item.getProduct().getId()) {

                // Si el producto es el mismo y el precio es igual, se acumula la cantidad
                if (existingItem.getPrice() == item.getPrice()) {
                    existingItem.increaseQuantity(item.getQuantity());
                    return;
                }
            }
        }

        // Si el producto no existe o existe con distinto precio, se añade el item
        items.add(item);
    }

    /*
     * Setters/getters
     */
    public Collection<Item> getItems() {
        return this.items;
    }
}


