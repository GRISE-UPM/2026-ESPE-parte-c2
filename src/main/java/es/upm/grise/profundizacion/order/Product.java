package es.upm.grise.profundizacion.order;

public class Product {

    private long id;

    public Product(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }

	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product product = (Product) o;
        return id == product.id;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(id);
    }
}
