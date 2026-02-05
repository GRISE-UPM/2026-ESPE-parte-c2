# Conversación de Programación - Implementación de la clase Order

## Contexto
Se necesita implementar la clase `Order` según la especificación proporcionada, que incluye:
- Gestión de una colección de `Item`s
- Validación de precio y cantidad
- Consolidación de items del mismo producto con el mismo precio
- Manejo de diferentes precios para el mismo producto

## Solicitud al LLM

**Usuario**: Necesito implementar la clase `Order` en Java con las siguientes especificaciones:

1. La clase debe tener una colección de `Item` que se inicializa vacía (pero no nula) en el constructor
2. Implementar el método `void addItem(Item item)` con las siguientes reglas:
   - El item se añade a la lista de items
   - Si el precio del item es negativo, se debe lanzar una `IncorrectItemException`
   - Si la cantidad del item es menor o igual a cero, se debe lanzar una `IncorrectItemException`
   - Si el producto ya existe en la lista de items con el mismo precio, se incrementa la cantidad del item existente en lugar de añadir uno nuevo
   - Si el producto ya existe en la lista pero con un precio diferente, se añade el nuevo item (representa el mismo producto vendido por diferentes proveedores con precios distintos)

La interfaz `Item` ya existe con los métodos: `getProduct()`, `getQuantity()`, `setQuantity(int)`, `getPrice()`
La clase `Product` tiene un método `getId()` para identificar productos

## Respuesta del LLM

**Asistente**: Voy a implementar la solución siguiendo las especificaciones:

### 1. Crear la excepción `IncorrectItemException`

```java
package es.upm.grise.profundizacion.order;

public class IncorrectItemException extends Exception {
	
	private static final long serialVersionUID = 1L;

	public IncorrectItemException() {
		super();
	}

	public IncorrectItemException(String message) {
		super(message);
	}

}
```

### 2. Implementar la clase `Order`

```java
package es.upm.grise.profundizacion.order;

import java.util.ArrayList;
import java.util.Collection;

public class Order {

    private Collection<Item> items;

    /*
     * Constructor
     */
    public Order() {
        this.items = new ArrayList<>();
    }

    /*
     * Method to code / test
     */
    public void addItem(Item item) throws IncorrectItemException {
        // Validar que el precio sea mayor o igual a cero
        if (item.getPrice() < 0) {
            throw new IncorrectItemException("El precio del item debe ser mayor o igual a cero");
        }
        
        // Validar que la cantidad sea mayor que cero
        if (item.getQuantity() <= 0) {
            throw new IncorrectItemException("La cantidad del item debe ser mayor que cero");
        }
        
        // Buscar si ya existe un item con el mismo producto
        Item existingItem = null;
        for (Item i : items) {
            if (i.getProduct().getId() == item.getProduct().getId()) {
                existingItem = i;
                break;
            }
        }
        
        // Si existe un item con el mismo producto
        if (existingItem != null) {
            // Si el precio es el mismo, incrementar la cantidad
            if (existingItem.getPrice() == item.getPrice()) {
                existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
            } else {
                // Si el precio es diferente, añadir el nuevo item a la lista
                items.add(item);
            }
        } else {
            // Si no existe, añadir el item a la lista
            items.add(item);
        }
    }
    
    /*
     * Setters/getters
     */
    public Collection<Item> getItems() {
        return this.items;
    }

}
```

### Explicación de la implementación:

1. **Constructor**: Inicializa la colección `items` como un `ArrayList` vacío
2. **Validaciones**: 
   - Verifica que el precio sea >= 0
   - Verifica que la cantidad sea > 0
3. **Búsqueda de producto existente**: Recorre la colección buscando items con el mismo ID de producto
4. **Lógica de consolidación**:
   - Si encuentra el producto con el mismo precio: incrementa la cantidad
   - Si encuentra el producto con precio diferente: añade un nuevo item
   - Si no encuentra el producto: añade el item a la lista

La implementación cumple con todas las especificaciones proporcionadas y maneja correctamente los casos especiales de consolidación y validación.
