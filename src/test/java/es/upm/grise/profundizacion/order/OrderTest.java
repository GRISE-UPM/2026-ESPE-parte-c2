package es.upm.grise.profundizacion.order;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class OrderTest {

    private static class TestItem implements Item {
        private final Product product;
        private int quantity;
        private final double price;

        TestItem(Product product, int quantity, double price) {
            this.product = product;
            this.quantity = quantity;
            this.price = price;
        }

        @Override
        public Product getProduct() {
            return product;
        }

        @Override
        public int getQuantity() {
            return quantity;
        }

        @Override
        public void setQuantity(int i) {
            this.quantity = i;
        }

        @Override
        public double getPrice() {
            return price;
        }
    }

    private Product product(long id) {
        Product p = new Product();
        p.setId(id);
        return p;
    }

    private Item item(long productId, int quantity, double price) {
        return new TestItem(product(productId), quantity, price);
    }

    @Test
    public void constructorInitializesEmptyItems() {
        Order order = new Order();
        assertNotNull(order.getItems());
        assertTrue(order.getItems().isEmpty());
    }

    @Test
    public void addItemRejectsNegativePrice() {
        Order order = new Order();
        assertThrows(IncorrectItemException.class, () -> order.addItem(item(1, 1, -1.0)));
    }

    @Test
    public void addItemRejectsNonPositiveQuantity() {
        Order order = new Order();
        assertThrows(IncorrectItemException.class, () -> order.addItem(item(1, 0, 10.0)));
    }

    @Test
    public void addItemAddsNewItem() {
        Order order = new Order();
        order.addItem(item(1, 2, 10.0));

        assertEquals(1, order.getItems().size());
        Item stored = order.getItems().iterator().next();
        assertEquals(2, stored.getQuantity());
        assertEquals(10.0, stored.getPrice(), 0.0001);
        assertEquals(1L, stored.getProduct().getId());
    }

    @Test
    public void addItemSameProductSamePriceIncrementsQuantity() {
        Order order = new Order();
        order.addItem(item(1, 2, 10.0));
        order.addItem(item(1, 3, 10.0));

        assertEquals(1, order.getItems().size());
        Item stored = order.getItems().iterator().next();
        assertEquals(5, stored.getQuantity());
    }

    @Test
    public void addItemSameProductDifferentPriceAddsNewItem() {
        Order order = new Order();
        order.addItem(item(1, 2, 10.0));
        order.addItem(item(1, 1, 12.0));

        assertEquals(2, order.getItems().size());

        Iterator<Item> it = order.getItems().iterator();
        Item first = it.next();
        Item second = it.next();

        assertEquals(1L, first.getProduct().getId());
        assertEquals(1L, second.getProduct().getId());
        assertNotEquals(first.getPrice(), second.getPrice(), 0.0001);
    }
}