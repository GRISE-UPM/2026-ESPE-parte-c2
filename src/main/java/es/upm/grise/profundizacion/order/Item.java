package es.upm.grise.profundizacion.order;
public class Item {

    private final Product product;
    private final double price;
    private int quantity;

    public Item(Product product, double price, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Producto no puede ser nulo");
        }
        if (price < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }

        this.product = product;
        this.price = price;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void increaseQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Increase amount must be greater than zero");
        }
        this.quantity += amount;
    }
}
