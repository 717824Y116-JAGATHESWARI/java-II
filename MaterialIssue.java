package workorders;
import java.util.HashMap;
import java.util.Map;

public class MaterialIssue {
    private Workorder workorder;
    private Warehouse warehouse;
    private Map<Product, Integer> issuedItems;

    public MaterialIssue(Workorder wo, Warehouse wh, BOM bom) {
        this.workorder = wo;
        this.warehouse = wh;
        this.issuedItems = new HashMap<>();

        for (BOMitem item : bom.getItems()) {
            int totalQty = item.getQuantity() * wo.getQuantity();
            if (warehouse.removeStock(item.getComponent(), totalQty)) {
                issuedItems.put(item.getComponent(), totalQty);
            } else {
                System.out.println("Not enough stock for: " + item.getComponent().getName());
            }
        }
        workorder.issueMaterial();
    }

    public void printIssuedItems() {
        System.out.println("Issued Items for WO#" + workorder.getId() + ":");
        for (Map.Entry<Product, Integer> entry : issuedItems.entrySet()) {
            System.out.println(entry.getKey().getName() + " x " + entry.getValue());
        }
    }
}
