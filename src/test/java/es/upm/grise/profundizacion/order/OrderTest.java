package es.upm.grise.profundizacion.order;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    @Test
    void orderStartsEmpty() {
        Order order = new Order();
        assertEquals(0, order.getItems().size());
    }

    @Test
    void addValidItem() {
        Order order = new Order();

        Product p = new Product(1);
        Item item = new Item(p, 2, 10);

        order.addItem(item);

        assertEquals(1, order.getItems().size());
    }

    @Test
    void negativePriceThrows() {
        Order order = new Order();

        Product p = new Product(1);

        assertThrows(IncorrectItemException.class,
                () -> order.addItem(new Item(p, 1, -5)));
    }

    @Test
    void zeroQuantityThrows() {
        Order order = new Order();

        Product p = new Product(1);

        assertThrows(IncorrectItemException.class,
                () -> order.addItem(new Item(p, 0, 10)));
    }

    @Test
    void sameProductSamePriceMerges() {

        Order order = new Order();
        Product p = new Product(1);

        order.addItem(new Item(p, 2, 10));
        order.addItem(new Item(p, 3, 10));

        assertEquals(1, order.getItems().size());
        assertEquals(5, order.getItems().get(0).getQuantity());
    }

    @Test
    void sameProductDifferentPriceAddsSeparate() {

        Order order = new Order();
        Product p = new Product(1);

        order.addItem(new Item(p, 2, 10));
        order.addItem(new Item(p, 2, 15));

        assertEquals(2, order.getItems().size());
    }

    @Test
    void calculateTotalCorrect() {

        Order order = new Order();

        order.addItem(new Item(new Product(1), 2, 10));
        order.addItem(new Item(new Product(2), 1, 5));

        assertEquals(25, order.calculateTotalAmount());
    }
}
