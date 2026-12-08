
/**
 * Block 1. Runs every task and prints what each call returned.
 * It stops at the first task you have not written yet.
 */
public class Block1 {

    public static void main(String[] args) {
        Inventory shop = new Inventory();

        System.out.println("Task 1.1 Add");
        show("add P-101", shop.addProduct(new Product(
                "P-101", "USB-C cable", "Electronics", 6.50, 40)));
        shop.addProduct(new Product(
                "P-102", "Wireless mouse", "Electronics", 18.90, 12));
        shop.addProduct(new Product(
                "P-103", "Notebook A5", "Stationery", 2.40, 150));
        shop.addProduct(new Product(
                "P-104", "Fountain pen", "Stationery", 24.00, 3));
        shop.addProduct(new Product(
                "P-105", "Clean Code", "Books", 39.90, 5));
        shop.addProduct(new Product(
                "P-106", "Desk lamp", "Home", 29.00, 0));
        show("add P-101 again", shop.addProduct(new Product(
                "P-101", "Another cable", "Electronics", 5.00, 1)));
        show("add null", shop.addProduct(null));
        show("size", shop.size());

        System.out.println("\nTask 1.2 Find");
        show("findById P-104", shop.findById("P-104"));
        show("findById P-999", shop.findById("P-999"));
        show("searchByName c", shop.searchByName("c"));
        show("searchByName chair", shop.searchByName("chair"));

        System.out.println("\nTask 1.3 Count and total");
        show("countInCategory electronics",
                shop.countInCategory("electronics"));
        show("countInCategory Garden", shop.countInCategory("Garden"));
        show("totalStockValue",
                String.format("%.2f", shop.totalStockValue()));

        System.out.println("\nTask 1.4 Sell, restock, remove");
        show("sell P-104 x2", shop.sell("P-104", 2));
        show("sell P-104 x2", shop.sell("P-104", 2));
        show("sell P-999 x1", shop.sell("P-999", 1));
        show("restock P-106 x10", shop.restock("P-106", 10));
        show("restock P-106 x0", shop.restock("P-106", 0));
        show("removeById P-105", shop.removeById("P-105"));
        show("removeById P-105", shop.removeById("P-105"));
        show("size", shop.size());

        System.out.println("\nTask 1.5 Filter");
        show("lowStock 5", shop.lowStock(5));
        show("lowStock 1", shop.lowStock(1));
        show("cheapest", shop.cheapest());
        show("cheapest, empty", new Inventory().cheapest());

        System.out.println("\nTask 1.6 Report");
        printReport(shop);
    }

    // Given. Prints one call and its result on one line.
    private static void show(String call, Object result) {
        System.out.printf("  %-28s %s%n", call, result);
    }

    // Task 1.6  One line per product, then the total. See the page.
    private static void printReport(Inventory inventory) {
        throw new UnsupportedOperationException("Task 1.6");
    }
}