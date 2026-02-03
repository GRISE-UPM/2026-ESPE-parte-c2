package es.upm.grise.profundizacion.order;

public class Item {

    private Product product;
    private int quantity;
    private double price;

    public Item(Product product, int quantity, double price) {
        this.product = product;
        this.quantity = quantity;
        this.price = price;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public void increaseQuantity(int amount) {
        this.quantity += amount;
    }
}
