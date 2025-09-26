package workorders;
import java.util.HashMap;
import java.util.Map;

public class Warehouse {
    private Map<Product, Integer> stockMap;

    public Warehouse() {
        stockMap = new HashMap<>();
    }

    public void addStock(Product product, int qty) {
        stockMap.put(product, stockMap.getOrDefault(product, 0) + qty);
        product.addStock(qty);
    }

    public boolean removeStock(Product product, int qty) {
        int current = stockMap.getOrDefault(product, 0);
        if (current >= qty) {
            stockMap.put(product, current - qty);
            product.removeStock(qty);
            return true;
        }
        return false;
    }

    public void printStock() {
        System.out.println("Warehouse Inventory:");
        for (Map.Entry<Product, Integer> entry : stockMap.entrySet()) {
            System.out.println(entry.getKey().getName() + ": " + entry.getValue());
        }
    }

    public int getStock(Product product) {
        return stockMap.getOrDefault(product, 0);
    }
}
