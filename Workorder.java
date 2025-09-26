package workorders;
public class Workorder {
    private static int counter = 1;
    private int id;
    private Product product;
    private int quantity;
    private String status;
    private boolean materialIssued;
    private boolean productionDone;

    public Workorder(Product product, int quantity) {
        this.id = counter++;
        this.product = product;
        this.quantity = quantity;
        this.status = "Created";
        this.materialIssued = false;
        this.productionDone = false;
    }

    public int getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isMaterialIssued() {
        return materialIssued;
    }

    public boolean isProductionDone() {
        return productionDone;
    }

    public void issueMaterial() {
        this.materialIssued = true;
        this.status = "Material Issued";
    }

    public void reportProduction() {
        this.productionDone = true;
        this.status = "Completed";
    }

    public String getStatus() {
        return status;
    }

    public String toString() {
        return "WO#" + id + " | Product: " + product.getName() + " | Qty: " + quantity + " | Status: " + status;
    }
}
