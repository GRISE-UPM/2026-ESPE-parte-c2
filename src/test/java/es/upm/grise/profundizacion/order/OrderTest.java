package es.upm.grise.profundizacion.order;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class OrderTest {

    /*
     * Simple stub implementation of Item for testing purposes
     */
    private class TestItem implements Item {

        private Product product;
        private int quantity;
        private double price;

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
        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        @Override
        public double getPrice() {
            return price;
        }
    }

    @Test
    public void addValidItem() {
        Order order = new Order();

        Product product = new Product();
        product.setId(1L);

        Item item = new TestItem(product, 2, 10.0);

        order.addItem(item);

        assertEquals(1, order.getItems().size());
    }

    @Test
    public void addSameProductSamePriceIncreasesQuantity() {
        Order order = new Order();

        Product product = new Product();
        product.setId(1L);

        Item item1 = new TestItem(product, 2, 10.0);
        Item item2 = new TestItem(product, 3, 10.0);

        order.addItem(item1);
        order.addItem(item2);

        assertEquals(1, order.getItems().size());
        assertEquals(5, item1.getQuantity());
    }

    @Test
    public void addSameProductDifferentPriceAddsNewItem() {
        Order order = new Order();

        Product product = new Product();
        product.setId(1L);

        Item item1 = new TestItem(product, 2, 10.0);
        Item item2 = new TestItem(product, 1, 12.0);

        order.addItem(item1);
        order.addItem(item2);

        assertEquals(2, order.getItems().size());
    }

    @Test
    public void addItemWithNegativePriceThrowsException() {
        Order order = new Order();

        Product product = new Product();
        product.setId(1L);

        Item item = new TestItem(product, 1, -5.0);

        assertThrows(IncorrectItemException.class, () -> {
            order.addItem(item);
        });
    }

    @Test
    public void addItemWithZeroQuantityThrowsException() {
        Order order = new Order();

        Product product = new Product();
        product.setId(1L);

        Item item = new TestItem(product, 0, 10.0);

        assertThrows(IncorrectItemException.class, () -> {
            order.addItem(item);
        });
    }
}

