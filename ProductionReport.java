package workorders;
public class ProductionReport {
    private Workorder workorder;
    private int producedQty;

    public ProductionReport(Workorder wo, int qty, Warehouse warehouse) {
        this.workorder = wo;
        this.producedQty = qty;

        warehouse.addStock(wo.getProduct(), qty);
        wo.reportProduction();
    }

    public void printReport() {
        System.out.println("Production Report for WO#" + workorder.getId() + ": " + producedQty + " units completed.");
    }
}
