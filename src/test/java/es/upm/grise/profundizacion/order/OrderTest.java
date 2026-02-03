package es.upm.grise.profundizacion.order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class OrderTest {

    /* ===============================
       Estado inicial de Order
       =============================== */

    @Test
    public void orderShouldStartWithEmptyItemList() {
        Order order = new Order();

        assertNotNull(order.getItems(), "La lista de items no debe ser nula");
        assertTrue(order.getItems().isEmpty(), "La lista de items debe iniciar vacía");
    }

    /* ===============================
       addItem: casos válidos
       =============================== */

    @Test
    public void shouldAddItemToEmptyOrder() throws IncorrectItemException {
        Order order = new Order();
        Product product = new Product("P1", "Teclado");
        Item item = new Item(product, 25.0, 1);

        order.addItem(item);

        assertEquals(1, order.getItems().size());
        assertEquals(item, order.getItems().get(0));
    }

    @Test
    public void shouldAddDifferentProductsAsDifferentItems() throws IncorrectItemException {
        Order order = new Order();

        Product p1 = new Product("P1", "Mouse");
        Product p2 = new Product("P2", "Monitor");

        order.addItem(new Item(p1, 10.0, 1));
        order.addItem(new Item(p2, 100.0, 1));

        assertEquals(2, order.getItems().size());
    }

    /* ===============================
       Reglas del documento:
       mismo producto
       =============================== */

    @Test
    public void shouldIncreaseQuantityWhenSameProductAndSamePrice() throws IncorrectItemException {
        Order order = new Order();
        Product product = new Product("P1", "Laptop");

        Item firstItem = new Item(product, 800.0, 1);
        Item secondItem = new Item(product, 800.0, 2);

        order.addItem(firstItem);
        order.addItem(secondItem);

        assertEquals(1, order.getItems().size(),
                "No debe añadirse un nuevo item si el producto y el precio son iguales");

        assertEquals(3, order.getItems().get(0).getQuantity(),
                "La cantidad debe incrementarse correctamente");
    }

    @Test
    public void shouldAddNewItemWhenSameProductButDifferentPrice() throws IncorrectItemException {
        Order order = new Order();
        Product product = new Product("P1", "Laptop");

        Item firstItem = new Item(product, 800.0, 1);
        Item secondItem = new Item(product, 850.0, 1);

        order.addItem(firstItem);
        order.addItem(secondItem);

        assertEquals(2, order.getItems().size(),
                "Debe añadirse un nuevo item si el producto es el mismo pero el precio es distinto");
    }

    /* ===============================
       Validaciones exigidas
       =============================== */

    @Test
    public void shouldThrowExceptionWhenItemIsNull() {
        Order order = new Order();

        assertThrows(IncorrectItemException.class,
                () -> order.addItem(null),
                "Debe lanzarse IncorrectItemException si el item es nulo");
    }
}
