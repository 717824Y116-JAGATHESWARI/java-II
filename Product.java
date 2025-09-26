package workorders;
public class Product {
    private int id;
    private String name;
    private int stock;

    public Product(int id, String name) {
        this.id = id;
        this.name = name;
        this.stock = 0;
    }

    public void addStock(int qty) {
        this.stock += qty;
    }

    public boolean removeStock(int qty) {
        if (stock >= qty) {
            this.stock -= qty;
            return true;
        }
        return false;
    }

    public int getStock() {
        return stock;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Product: " + name + " | Stock: " + stock;
    }
}
