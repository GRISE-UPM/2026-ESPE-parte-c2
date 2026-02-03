package es.upm.grise.profundizacion.order;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;

public class OrderTest {

    private Order order;
    private Product product;

    @BeforeEach
    void setUp() {
        order = new Order();
        product = new Product(1L);
    }

    @Test
    void testAddValidItem() {
        Item item = new Item(product, 2, 10.0);

        order.addItem(item);

        assertEquals(1, order.getItems().size());
    }

    @Test
    void testAddItemWithNegativePriceThrowsException() {
        Item item = new Item(product, 1, -5.0);

        assertThrows(IncorrectItemException.class, () -> {
            order.addItem(item);
        });
    }

    @Test
    void testAddItemWithZeroQuantityThrowsException() {
        Item item = new Item(product, 0, 10.0);

        assertThrows(IncorrectItemException.class, () -> {
            order.addItem(item);
        });
    }

    @Test
    void testAddSameProductSamePriceIncreasesQuantity() {
        Item item1 = new Item(product, 2, 10.0);
        Item item2 = new Item(product, 3, 10.0);

        order.addItem(item1);
        order.addItem(item2);

        assertEquals(1, order.getItems().size());

        Item storedItem = order.getItems().iterator().next();
        assertEquals(5, storedItem.getQuantity());
    }

    @Test
    void testAddSameProductDifferentPriceAddsNewItem() {
        Item item1 = new Item(product, 2, 10.0);
        Item item2 = new Item(product, 2, 12.0);

        order.addItem(item1);
        order.addItem(item2);

        assertEquals(2, order.getItems().size());
    }

    @Test
    void testItemsCollectionIsNotNullAfterCreation() {
        assertNotNull(order.getItems());
        assertTrue(order.getItems().isEmpty());
    }
}
