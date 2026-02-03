package es.upm.grise.profundizacion.order;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

public class OrderTest {

    private Order order;

    @BeforeEach
    public void setUp() {
        order = new Order();
    }

    @Test
    @DisplayName("La lista de items debe estar vacía pero no nula al inicio")
    public void testOrderInitialization_EmptyButNotNull() {
        // Verifica que la lista esté vacía pero no sea nula 
        assertNotNull(order.getItems(), "La lista de items no debe ser nula");
        assertTrue(order.getItems().isEmpty(), "La lista de items debe estar vacía");
    }

    @Test
    @DisplayName("Debe lanzar IncorrectItemException si el precio es negativo")
    public void testAddItem_NegativePrice_ThrowsException() {
        // El precio debe ser >= 0 
        Item item = new TestItem(new Product(), 1, -1.5);
        
        assertThrows(IncorrectItemException.class, () -> order.addItem(item));
    }

    @Test
    @DisplayName("Debe lanzar IncorrectItemException si la cantidad es cero o menor")
    public void testAddItem_ZeroQuantity_ThrowsException() {
        // La cantidad debe ser > 0 
        Item item = new TestItem(new Product(), 0, 10.0);
        
        assertThrows(IncorrectItemException.class, () -> order.addItem(item));
    }

    @Test
    @DisplayName("Debe incrementar la cantidad si el producto y el precio son iguales")
    public void testAddItem_SameProductAndPrice_IncrementsQuantity() throws IncorrectItemException {
        Product p = new Product();
        p.setId(1L);
        
        Item item1 = new TestItem(p, 5, 10.0);
        Item item2 = new TestItem(p, 3, 10.0);
        
        order.addItem(item1);
        order.addItem(item2);
        
        // No se añade, se incrementa la cantidad del item existente 
        assertEquals(1, order.getItems().size());
        Item result = order.getItems().iterator().next();
        assertEquals(8, result.getQuantity());
    }

    @Test
    @DisplayName("Debe añadir un nuevo item si el producto es igual pero el precio varía")
    public void testAddItem_SameProductDifferentPrice_AddsAsNewItem() throws IncorrectItemException {
        Product p = new Product();
        p.setId(1L);
        
        Item item1 = new TestItem(p, 5, 10.0);
        Item item2 = new TestItem(p, 2, 12.5); // Precio distinto
        
        order.addItem(item1);
        order.addItem(item2);
        
        // Si el precio varía, el nuevo item se añade a la lista 
        assertEquals(2, order.getItems().size());
    }

    /**
     * Implementación interna de Item para propósitos de prueba.
     */
    private static class TestItem implements Item {
        private Product product;
        private int quantity;
        private double price;

        public TestItem(Product product, int quantity, double price) {
            this.product = product;
            this.quantity = quantity;
            this.price = price;
        }

        @Override public Product getProduct() { return product; }
        @Override public int getQuantity() { return quantity; }
        @Override public void setQuantity(int q) { this.quantity = q; }
        @Override public double getPrice() { return price; }
    }
}