package es.upm.grise.profundizacion.order;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias para la clase Order usando Mockito
 */
public class OrderTest {
    
    private Order order;
    
    @BeforeEach
    public void setUp() {
        order = new Order();
    }
    
    // Helper method para crear un Item mock
    private Item createMockItem(long productId, double price, int quantity) {
        Item item = mock(Item.class);
        Product product = new Product();
        product.setId(productId);
        
        when(item.getProduct()).thenReturn(product);
        when(item.getPrice()).thenReturn(price);
        when(item.getQuantity()).thenReturn(quantity);
        
        return item;
    }
    
    // ==================== TESTS DE INICIALIZACION ====================
    
    @Test
    @DisplayName("Order se inicializa con lista de items vacía pero no nula")
    public void testOrderInicializaConListaVacia() {
        assertNotNull(order.getItems());
        assertTrue(order.getItems().isEmpty());
    }
    
    // ==================== TESTS DE AÑADIR ITEM VALIDO ====================
    
    @Test
    @DisplayName("Añadir item válido a la order")
    public void testAddItemValido() throws IncorrectItemException {
        Item item = createMockItem(1L, 10.0, 2);
        
        order.addItem(item);
        
        assertEquals(1, order.getItems().size());
        assertTrue(order.getItems().contains(item));
    }
    
    @Test
    @DisplayName("Añadir múltiples items diferentes")
    public void testAddMultiplesItemsDiferentes() throws IncorrectItemException {
        Item item1 = createMockItem(1L, 10.0, 2);
        Item item2 = createMockItem(2L, 20.0, 1);
        Item item3 = createMockItem(3L, 15.0, 3);
        
        order.addItem(item1);
        order.addItem(item2);
        order.addItem(item3);
        
        assertEquals(3, order.getItems().size());
    }
    
    @Test
    @DisplayName("Añadir item con precio cero es válido")
    public void testAddItemPrecioCero() throws IncorrectItemException {
        Item item = createMockItem(1L, 0.0, 1);
        
        order.addItem(item);
        
        assertEquals(1, order.getItems().size());
    }
    
    // ==================== TESTS DE PRECIO NEGATIVO ====================
    
    @Test
    @DisplayName("Añadir item con precio negativo lanza IncorrectItemException")
    public void testAddItemPrecioNegativoLanzaExcepcion() {
        Item item = createMockItem(1L, -5.0, 2);
        
        assertThrows(IncorrectItemException.class, () -> {
            order.addItem(item);
        });
    }
    
    @Test
    @DisplayName("Item con precio negativo no se añade a la lista")
    public void testAddItemPrecioNegativoNoModificaLista() {
        Item item = createMockItem(1L, -10.0, 1);
        
        try {
            order.addItem(item);
            fail("Debería haber lanzado IncorrectItemException");
        } catch (IncorrectItemException e) {
            assertTrue(order.getItems().isEmpty());
        }
    }
    
    // ==================== TESTS DE CANTIDAD INVALIDA ====================
    
    @Test
    @DisplayName("Añadir item con cantidad cero lanza IncorrectItemException")
    public void testAddItemCantidadCeroLanzaExcepcion() {
        Item item = createMockItem(1L, 10.0, 0);
        
        assertThrows(IncorrectItemException.class, () -> {
            order.addItem(item);
        });
    }
    
    @Test
    @DisplayName("Añadir item con cantidad negativa lanza IncorrectItemException")
    public void testAddItemCantidadNegativaLanzaExcepcion() {
        Item item = createMockItem(1L, 10.0, -3);
        
        assertThrows(IncorrectItemException.class, () -> {
            order.addItem(item);
        });
    }
    
    @Test
    @DisplayName("Item con cantidad inválida no se añade a la lista")
    public void testAddItemCantidadInvalidaNoModificaLista() {
        Item item = createMockItem(1L, 10.0, 0);
        
        try {
            order.addItem(item);
            fail("Debería haber lanzado IncorrectItemException");
        } catch (IncorrectItemException e) {
            assertTrue(order.getItems().isEmpty());
        }
    }
    
    // ==================== TESTS DE PRODUCTO EXISTENTE CON MISMO PRECIO ====================
    
    @Test
    @DisplayName("Mismo producto con mismo precio incrementa cantidad")
    public void testMismoProductoMismoPrecioIncrementaCantidad() throws IncorrectItemException {
        // Crear item existente con quantity mutable
        Item existingItem = mock(Item.class);
        Product product1 = new Product();
        product1.setId(1L);
        when(existingItem.getProduct()).thenReturn(product1);
        when(existingItem.getPrice()).thenReturn(10.0);
        when(existingItem.getQuantity()).thenReturn(2);
        
        // Crear nuevo item con mismo producto y precio
        Item newItem = mock(Item.class);
        Product product2 = new Product();
        product2.setId(1L); // Mismo id
        when(newItem.getProduct()).thenReturn(product2);
        when(newItem.getPrice()).thenReturn(10.0); // Mismo precio
        when(newItem.getQuantity()).thenReturn(3);
        
        order.addItem(existingItem);
        order.addItem(newItem);
        
        // Verificar que solo hay un item y se llamó a setQuantity
        assertEquals(1, order.getItems().size());
        verify(existingItem).setQuantity(5); // 2 + 3 = 5
    }
    
    @Test
    @DisplayName("Mismo producto añadido tres veces con mismo precio")
    public void testMismoProductoTresVecesIncrementaCantidad() throws IncorrectItemException {
        // Primer item
        Item item1 = mock(Item.class);
        Product product1 = new Product();
        product1.setId(1L);
        when(item1.getProduct()).thenReturn(product1);
        when(item1.getPrice()).thenReturn(10.0);
        when(item1.getQuantity()).thenReturn(1);
        
        // Segundo item (mismo producto)
        Item item2 = mock(Item.class);
        Product product2 = new Product();
        product2.setId(1L);
        when(item2.getProduct()).thenReturn(product2);
        when(item2.getPrice()).thenReturn(10.0);
        when(item2.getQuantity()).thenReturn(2);
        
        // Tercer item (mismo producto)
        Item item3 = mock(Item.class);
        Product product3 = new Product();
        product3.setId(1L);
        when(item3.getProduct()).thenReturn(product3);
        when(item3.getPrice()).thenReturn(10.0);
        when(item3.getQuantity()).thenReturn(3);
        
        order.addItem(item1);
        
        // Después del segundo addItem, item1.getQuantity() debería retornar 3
        when(item1.getQuantity()).thenReturn(3);
        order.addItem(item2);
        
        // Después del tercer addItem, item1.getQuantity() debería retornar 6
        when(item1.getQuantity()).thenReturn(6);
        order.addItem(item3);
        
        assertEquals(1, order.getItems().size());
    }
    
    // ==================== TESTS DE PRODUCTO EXISTENTE CON PRECIO DIFERENTE ====================
    
    @Test
    @DisplayName("Mismo producto con precio diferente se añade como nuevo item")
    public void testMismoProductoPrecioDiferenteSeAnade() throws IncorrectItemException {
        // Item con precio 10
        Item item1 = createMockItem(1L, 10.0, 2);
        
        // Mismo producto pero precio diferente (15)
        Item item2 = createMockItem(1L, 15.0, 1);
        
        order.addItem(item1);
        order.addItem(item2);
        
        // Deben existir dos items (diferentes proveedores/precios)
        assertEquals(2, order.getItems().size());
    }
    
    @Test
    @DisplayName("Mismo producto con tres precios diferentes genera tres items")
    public void testMismoProductoTresPreciosDiferentes() throws IncorrectItemException {
        Item item1 = createMockItem(1L, 10.0, 1);
        Item item2 = createMockItem(1L, 15.0, 1);
        Item item3 = createMockItem(1L, 20.0, 1);
        
        order.addItem(item1);
        order.addItem(item2);
        order.addItem(item3);
        
        assertEquals(3, order.getItems().size());
    }
    
    // ==================== TESTS DE CASOS COMBINADOS ====================
    
    @Test
    @DisplayName("Combinación de productos diferentes y mismo producto con diferentes precios")
    public void testCombinacionProductosYPrecios() throws IncorrectItemException {
        // Producto 1, precio 10
        Item item1 = createMockItem(1L, 10.0, 1);
        // Producto 2, precio 20
        Item item2 = createMockItem(2L, 20.0, 2);
        // Producto 1, precio 15 (diferente proveedor)
        Item item3 = createMockItem(1L, 15.0, 1);
        
        order.addItem(item1);
        order.addItem(item2);
        order.addItem(item3);
        
        // Producto 1 con dos precios + Producto 2 = 3 items
        assertEquals(3, order.getItems().size());
    }
    
    // ==================== TESTS DE CASOS LIMITE ====================
    
    @Test
    @DisplayName("Añadir item con cantidad 1 (mínimo válido)")
    public void testAddItemCantidadMinima() throws IncorrectItemException {
        Item item = createMockItem(1L, 10.0, 1);
        
        order.addItem(item);
        
        assertEquals(1, order.getItems().size());
    }
    
    @Test
    @DisplayName("Añadir item con precio muy grande")
    public void testAddItemPrecioGrande() throws IncorrectItemException {
        Item item = createMockItem(1L, 999999.99, 1);
        
        order.addItem(item);
        
        assertEquals(1, order.getItems().size());
    }
    
    @Test
    @DisplayName("Añadir item con cantidad muy grande")
    public void testAddItemCantidadGrande() throws IncorrectItemException {
        Item item = createMockItem(1L, 10.0, 1000000);
        
        order.addItem(item);
        
        assertEquals(1, order.getItems().size());
    }
}
