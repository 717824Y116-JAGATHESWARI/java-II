package workorders;

import java.util.*;

public class Main {
    static List<Product> products = new ArrayList<>();
    static List<BOM> boms = new ArrayList<>();
    static List<Workorder> workOrders = new ArrayList<>();
    static List<MaterialIssue> materialIssues = new ArrayList<>();
    static List<ProductionReport> productionReports = new ArrayList<>();
    static Warehouse warehouse = new Warehouse();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Manufacturing System Menu ---");
            System.out.println("1. Add Product");
            System.out.println("2. Define BOM");
            System.out.println("3. Create Work Order");
            System.out.println("4. Issue Materials");
            System.out.println("5. Report Production");
            System.out.println("6. Stock Summary");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    addProduct(sc);
                    break;
                case 2:
                    defineBOM(sc);
                    break;
                case 3:
                    createWorkOrder(sc);
                    break;
                case 4:
                    issueMaterials(sc);
                    break;
                case 5:
                    reportProduction(sc);
                    break;
                case 6:
                    warehouse.printStock();
                    break;
                case 7:
                    running = false;
                    System.out.println("Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }

    static void addProduct(Scanner sc) {
        System.out.print("Enter product name: ");
        String name = sc.next();
        Product p = new Product(products.size() + 1, name);
        products.add(p);
        System.out.print("Initial stock: ");
        int stock = sc.nextInt();
        warehouse.addStock(p, stock);
        System.out.println("Product added: " + p.getName());
    }

    static void defineBOM(Scanner sc) {
        listProducts();
        System.out.print("Select product ID to define BOM: ");
        int pid = sc.nextInt();
        Product prod = findProduct(pid);
        if (prod == null) {
            System.out.println("Invalid Product ID");
            return;
        }
        BOM bom = new BOM(prod);

        System.out.print("How many components in BOM? ");
        int count = sc.nextInt();
        for (int i = 0; i < count; i++) {
            listProducts();
            System.out.print("Component ID: ");
            int cid = sc.nextInt();
            Product comp = findProduct(cid);
            if (comp == null) {
                System.out.println("Invalid Component ID");
                continue;
            }
            System.out.print("Quantity required: ");
            int qty = sc.nextInt();
            bom.addItem(new BOMitem(comp, qty));
        }

        boms.add(bom);
        System.out.println("BOM defined for " + prod.getName());
    }

    static void createWorkOrder(Scanner sc) {
        listProducts();
        System.out.print("Select product ID to create work order: ");
        int pid = sc.nextInt();
        Product prod = findProduct(pid);
        if (prod == null) {
            System.out.println("Invalid Product ID.");
            return;
        }
        System.out.print("Enter quantity to produce: ");
        int qty = sc.nextInt();
        Workorder wo = new Workorder(prod, qty);
        workOrders.add(wo);
        System.out.println("Work Order Created: " + wo);
    }

    static void issueMaterials(Scanner sc) {
        listWorkOrders();
        System.out.print("Enter Work Order ID to issue materials: ");
        int wid = sc.nextInt();
        Workorder wo = findWorkOrder(wid);

        if (wo == null) {
            System.out.println("Invalid Work Order ID.");
            return;
        }

        if (wo.isMaterialIssued()) {
            System.out.println("Materials already issued for this work order.");
            return;
        }

        BOM bom = findBOM(wo.getProduct());
        if (bom == null) {
            System.out.println("No BOM found for product.");
            return;
        }

        MaterialIssue mi = new MaterialIssue(wo, warehouse, bom);
        materialIssues.add(mi);
        mi.printIssuedItems();
    }

    static void reportProduction(Scanner sc) {
        listWorkOrders();
        System.out.print("Enter Work Order ID to report production: ");
        int wid = sc.nextInt();
        Workorder wo = findWorkOrder(wid);

        if (wo == null) {
            System.out.println("Invalid Work Order ID.");
            return;
        }

        if (!wo.isMaterialIssued()) {
            System.out.println("Cannot report production before material is issued.");
            return;
        }

        if (wo.isProductionDone()) {
            System.out.println("Production already reported for this work order.");
            return;
        }

        System.out.print("Enter quantity produced: ");
        int qty = sc.nextInt();

        ProductionReport pr = new ProductionReport(wo, qty, warehouse);
        productionReports.add(pr);
        pr.printReport();
    }

    static void listProducts() {
        System.out.println("--- Products ---");
        for (Product p : products) {
            System.out.println(p.getId() + ". " + p.getName() + " (Stock: " + warehouse.getStock(p) + ")");
        }
    }

    static void listWorkOrders() {
        System.out.println("--- Work Orders ---");
        for (Workorder wo : workOrders) {
            System.out.println("ID: " + wo.getId() + " | Product: " + wo.getProduct().getName() +
                    " | Qty: " + wo.getQuantity() + " | Status: " + wo.getStatus());
        }
    }

    static Product findProduct(int id) {
        for (Product p : products) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    static BOM findBOM(Product product) {
        for (BOM b : boms) {
            if (b.getProduct().equals(product)) return b;
        }
        return null;
    }

    static Workorder findWorkOrder(int id) {
        for (Workorder wo : workOrders) {
            if (wo.getId() == id) return wo;
        }
        return null;
    }
}
