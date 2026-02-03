Interfaz utilizada: ChatGPT (web)
Fecha: 2026-02-03

revisa la carpeta y segun estas instrucciones Especificación de la clase Order

Arquitectura del sistema
La clase Order contiene los artículos comprados por un cliente de un portal de compras.
Figura 1. Diagrama de clases

La arquitectura del sistema de software se muestra en Figura 1. El portal de compras vende una amplia gama de productos. Cuando un cliente quiere hacer una compra, se crea una nueva order. Dicha instanciación la realiza una clase controladora que no se muestra en el diagrama.
Cada vez que un cliente selecciona un product, se crea un nuevo item y la clase controladora añade el item a la order. El portal de compras contiene productos de diferentes proveedores, y cada proveedor puede asignar un precio distinto para un product.
Ten en cuenta que la relación entre Order y Product es n:m, por lo que se requiere un objeto intermedio. Implementación requerida de la clase Order

La clase Order toma los siguientes valores durante la instanciación:
c La lista de items deberá estar vacía, pero no nula.

Se deben implementar los siguientes métodos de la clase Order:

• void addItem(Item item)
Este método añade un item a la order
c El item se añade a la lista de items.
c El price del item deberá ser mayor o igual a cero. De lo contrario, se lanzará una IncorrectItemException.
c La quantity del item será mayor que cero. De lo contrario, se lanzará una IncorrectItemException.
c Si el product ya existe en la lista de items, el nuevo item no se añade, sino que se incrementa la quantity del item existente en la lista de items.
c Si el product ya existe en la lista de items, pero el price varía, el nuevo item se añade a la lista de items (imagine, por ejemplo, el product vendido por dos proveedores diferentes con precios distintos). ayudame a implementar la solucion

Aquí tienes la implementación propuesta según la especificación. Añade la excepción y actualiza Order.
package es.upm.grise.profundizacion.order;

public class IncorrectItemException extends RuntimeException {

    public IncorrectItemException(String message) {
        super(message);
    }

}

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
    public void addItem(Item item) {
        if (item.getPrice() < 0) {
            throw new IncorrectItemException("Item price must be >= 0");
        }
        if (item.getQuantity() <= 0) {
            throw new IncorrectItemException("Item quantity must be > 0");
        }

        for (Item existing : this.items) {
            if (existing.getProduct().getId() == item.getProduct().getId()) {
                if (Double.compare(existing.getPrice(), item.getPrice()) == 0) {
                    existing.setQuantity(existing.getQuantity() + item.getQuantity());
                    return;
                }
            }
        }

        this.items.add(item);
    }

    /*
     * Setters/getters
     */
    public Collection<Item> getItems() {
        return this.items;
    }

}

Archivos afectados:

Order.java
src/main/java/es/upm/grise/profundizacion/order/IncorrectItemException.java
Si quieres que también añada pruebas en OrderTest.java, indícalo.