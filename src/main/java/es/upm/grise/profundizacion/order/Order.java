package es.upm.grise.profundizacion.order;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Order {

    // La especificación pide una lista de items
    private Collection<Item> items;

    /*
     * Constructor
     */
    public Order() {
        // "La lista de items deberá estar vacía, pero no nula." [cite: 13]
        this.items = new ArrayList<>();
    }

    /*
     * Method to code / test
     */
    public void addItem(Item item) throws IncorrectItemException {
        
        // 1. Validar el precio
        // "El price del item deberá ser mayor o igual a cero." [cite: 18]
        if (item.getPrice() < 0) {
            throw new IncorrectItemException("El precio del artículo no puede ser negativo.");
        }

        // 2. Validar la cantidad
        // "La quantity del item será mayor que cero." [cite: 20]
        if (item.getQuantity() <= 0) {
            throw new IncorrectItemException("La cantidad del artículo debe ser mayor que cero.");
        }

        // 3. Lógica de inserción o actualización
        boolean itemMerged = false;

        // Recorremos la colección existente
        for (Item existingItem : items) {
            
            // Verificamos si es el mismo producto comparando sus IDs
            // (Asumimos igualdad por ID ya que Product.java no tiene equals/hashCode)
            if (areProductsEqual(existingItem.getProduct(), item.getProduct())) {
                
                // Si el producto existe y el precio es el MISMO
                if (existingItem.getPrice() == item.getPrice()) {
                    // "Si el product ya existe... se incrementa la quantity" 
                    int newQuantity = existingItem.getQuantity() + item.getQuantity();
                    existingItem.setQuantity(newQuantity);
                    itemMerged = true;
                    break; // Terminamos porque ya actualizamos
                }
                // Si el precio varía, no hacemos nada aquí, dejaremos que se añada como nuevo item abajo [cite: 23]
            }
        }

        // Si no se fusionó con uno existente (porque no existía o el precio era diferente)
        if (!itemMerged) {
            // "Este método añade un item a la order" [cite: 16]
            items.add(item);
        }
    }
    
    /*
     * Setters/getters
     */
    public Collection<Item> getItems() {
        return this.items;
    }

    /**
     * Método auxiliar para comparar productos de forma segura
     */
    private boolean areProductsEqual(Product p1, Product p2) {
        if (p1 == null || p2 == null) return false;
        // Comparamos por ID según la estructura de Product.java proporcionada
        return p1.getId() == p2.getId();
    }
}