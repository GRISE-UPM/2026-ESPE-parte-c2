package es.upm.grise.profundizacion.order;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Collection;

public class OrderTest {

    private Order order;
    private Product product1;
    private Product product2;

    @BeforeEach
    public void setUp() {
        order = new Order(); // La lista de items se inicia vacía pero no nula [cite: 25]
        
        product1 = new Product();
        product1.setId(1L);
        
        product2 = new Product();
        product2.setId(2L);
    }

    /**
     * Prueba que se lanza IncorrectItemException si el precio es menor que cero.
     */
    @Test
    public void testAddItemNegativePriceThrowsException() {
        Item negativePriceItem = new TestItem(product1, 1, -1.0);
        assertThrows(IncorrectItemException.class, () -> {
            order.addItem(negativePriceItem);
        });
    }

    /**
     * Prueba que se lanza IncorrectItemException si la cantidad es cero o menor.
     */
    @Test
    public void testAddItemZeroQuantityThrowsException() {
        Item zeroQuantityItem = new TestItem(product1, 0, 10.0);
        assertThrows(IncorrectItemException.class, () -> {
            order.addItem(zeroQuantityItem);
        });
    }

    /**
     * Prueba que si el producto ya existe con el mismo precio, se incrementa la cantidad.
     */
    @Test
    public void testAddItemSameProductSamePriceIncrementsQuantity() throws IncorrectItemException {
        Item item1 = new TestItem(product1, 5, 10.0);
        Item item2 = new TestItem(product1, 3, 10.0);
        
        order.addItem(item1);
        order.addItem(item2);
        
        Collection<Item> items = order.getItems();
        assertEquals(1, items.size(), "No debería añadirse un nuevo item");
        assertEquals(8, items.iterator().next().getQuantity(), "La cantidad debería sumarse (5+3=8)");
    }

    /**
     * Prueba que si el producto ya existe pero con distinto precio, se añade como un nuevo item.
     */
    @Test
    public void testAddItemSameProductDifferentPriceAddsNewItem() throws IncorrectItemException {
        Item item1 = new TestItem(product1, 5, 10.0);
        Item item2 = new TestItem(product1, 2, 12.0); // Mismo producto, distinto precio
        
        order.addItem(item1);
        order.addItem(item2);
        
        assertEquals(2, order.getItems().size(), "Debería haber 2 items debido a la diferencia de precio");
    }

    /**
     * Prueba la adición normal de dos productos distintos.
     */
    @Test
    public void testAddDifferentProducts() throws IncorrectItemException {
        Item item1 = new TestItem(product1, 1, 10.0);
        Item item2 = new TestItem(product2, 1, 20.0);
        
        order.addItem(item1);
        order.addItem(item2);
        
        assertEquals(2, order.getItems().size());
    }

    // Clase auxiliar para implementar la interfaz Item en las pruebas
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