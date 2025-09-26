package workorders;
import java.util.ArrayList;
import java.util.List;

public class BOM {
    private Product product;
    private List<BOMitem> items;

    public BOM(Product product) {
        this.product = product;
        this.items = new ArrayList<>();
    }

    public void addItem(BOMitem item) {
        items.add(item);
    }

    public List<BOMitem> getItems() {
        return items;
    }

    public Product getProduct() {
        return product;
    }
}
