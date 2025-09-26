package workorders;
public class BOMitem {
    private Product component;
    private int quantity;

    public BOMitem(Product component, int quantity) {
        this.component = component;
        this.quantity = quantity;
    }

    public Product getComponent() {
        return component;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return component.getName() + " x " + quantity;
    }
}
