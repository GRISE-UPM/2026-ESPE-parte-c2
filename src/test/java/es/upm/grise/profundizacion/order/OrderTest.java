package es.upm.grise.profundizacion.order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class OrderTest {

    private Order order;
    
    // Configuración inicial antes de cada prueba
    @BeforeEach
    public void setUp() {
        order = new Order();
    }

    // PRUEBA 1: Verificación del estado inicial
    @Test
    public void testLaListaDeItemsEstaVaciaPeroNoNulaAlInicio() {
        assertNotNull(order.getItems(), "La lista de items no debería ser nula");
        assertTrue(order.getItems().isEmpty(), "La lista de items debería estar vacía tras la instanciación");
    }

    // PRUEBA 2: Validación de precio negativo
    @Test
    public void testAddItemLanzaExcepcionSiPrecioEsNegativo() {
        Product producto = new Product(); 
        // Creamos un item con precio -5.0
        Item itemInvalido = new ItemStub(producto, 1, -5.0);

        assertThrows(IncorrectItemException.class, () -> {
            order.addItem(itemInvalido);
        }, "Debería lanzar IncorrectItemException si el precio es negativo");
    }

    // PRUEBA 3: Validación de cantidad cero (o negativa)
    @Test
    public void testAddItemLanzaExcepcionSiCantidadEsCero() {
        Product producto = new Product();
        // Creamos un item con cantidad 0
        Item itemInvalido = new ItemStub(producto, 0, 10.0);

        assertThrows(IncorrectItemException.class, () -> {
            order.addItem(itemInvalido);
        }, "Debería lanzar IncorrectItemException si la cantidad es 0");
    }

    // PRUEBA 4: Añadir un item nuevo correctamente
    @Test
    public void testAddItemAñadeItemNuevoCorrectamente() throws IncorrectItemException {
        Product producto = new Product();
        producto.setId(1);
        Item item = new ItemStub(producto, 5, 10.0);

        order.addItem(item);

        assertEquals(1, order.getItems().size(), "El tamaño de la lista debería ser 1");
        assertTrue(order.getItems().contains(item), "La lista debería contener el item añadido");
    }

    // PRUEBA 5: REGLA DE FUSIÓN (Mismo producto, Mismo precio)
    @Test
    public void testAddItemIncrementaCantidadSiProductoYPrecioCoinciden() throws IncorrectItemException {
        Product producto = new Product();
        producto.setId(1); // Es vital que el ID sea el mismo

        // Item 1: Cantidad 5, Precio 10.0
        Item item1 = new ItemStub(producto, 5, 10.0);
        // Item 2: Cantidad 3, Precio 10.0 (Mismo precio)
        Item item2 = new ItemStub(producto, 3, 10.0);

        order.addItem(item1);
        order.addItem(item2);

        // Verificaciones
        assertEquals(1, order.getItems().size(), "No se debería añadir un nuevo elemento a la lista");
        
        // Verificamos que la cantidad del item1 se haya actualizado (5 + 3 = 8)
        Item itemEnLista = order.getItems().iterator().next();
        assertEquals(8, itemEnLista.getQuantity(), "La cantidad debería ser la suma de ambos items (5 + 3 = 8)");
    }

    // PRUEBA 6: REGLA DE DIFERENCIACIÓN (Mismo producto, Diferente precio)
    @Test
    public void testAddItemAñadeNuevoSiProductoCoincidePeroPrecioVaria() throws IncorrectItemException {
        Product producto = new Product();
        producto.setId(1); // Mismo ID de producto

        // Item 1: Precio 10.0
        Item item1 = new ItemStub(producto, 5, 10.0);
        // Item 2: Precio 20.0 (Precio diferente)
        Item item2 = new ItemStub(producto, 3, 20.0);

        order.addItem(item1);
        order.addItem(item2);

        // Verificaciones
        assertEquals(2, order.getItems().size(), "Se deberían tener 2 elementos distintos porque el precio varió");
    }

    // ==========================================
    // Clase auxiliar para implementar la interfaz Item sin usar Mockito
    // ==========================================
    private class ItemStub implements Item {
        private Product product;
        private int quantity;
        private double price;

        public ItemStub(Product product, int quantity, double price) {
            this.product = product;
            this.quantity = quantity;
            this.price = price;
        }

        @Override
        public Product getProduct() {
            return this.product;
        }

        @Override
        public int getQuantity() {
            return this.quantity;
        }

        @Override
        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        @Override
        public double getPrice() {
            return this.price;
        }
    }
}