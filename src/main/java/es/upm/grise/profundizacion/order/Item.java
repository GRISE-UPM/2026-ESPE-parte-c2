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

    public void increaseQuantity(int q) {
        this.quantity += q;
    }

    public double getPrice() {
        return price;
    }
}
