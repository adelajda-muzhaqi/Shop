
i/**
 * Block 1 self-check. Run it after each task. Given: do not change it.
 */
public class SelfCheck1 {

    private static int failed = 0;

    public static void main(String[] args) {
        for (int task = 1; task <= 5; task++) {
            try {
                run(task);
            } catch (UnsupportedOperationException e) {
                System.out.println("Task 1." + task + "  not written yet");
                failed++;
            }
        }
        System.out.println(failed == 0 ? "All checks passed."
                : failed + " check(s) to look at.");
    }

    private static void run(int task) {
        Inventory shop = new Inventory();
        Product red = new Product("P-1", "Red pen", "Stationery", 1.50, 10);
        Product blue = new Product("P-2", "Blue pen", "Stationery", 1.50, 2);
        Product lamp = new Product("P-3", "Lamp", "Home", 20.00, 0);
        if (task == 1) {
            check("1.1", "adds a new product", shop.addProduct(red));
            check("1.1", "refuses the same id twice", !shop.addProduct(
                    new Product("P-1", "Pen", "Stationery", 1.00, 1)));
            check("1.1", "refuses null", !shop.addProduct(null));
            return;
        }
        shop.addProduct(red);
        shop.addProduct(blue);
        shop.addProduct(lamp);
        switch (task) {
            case 2 -> {
                check("1.2", "finds by id", shop.findById("P-2") == blue);
                check("1.2", "null for a missing id",
                        shop.findById("P-9") == null);
                check("1.2", "search ignores case",
                        shop.searchByName("PEN").size() == 2);
                check("1.2", "empty list, never null, when nothing matches",
                        shop.searchByName("chair").isEmpty());
            }
            case 3 -> {
                check("1.3", "count ignores case",
                        shop.countInCategory("STATIONERY") == 2);
                check("1.3", "total is 18.00",
                        Math.abs(shop.totalStockValue() - 18.00) < 0.001);
            }
            case 4 -> {
                check("1.4", "cannot sell more than in stock",
                        !shop.sell("P-2", 3) && blue.getQuantity() == 2);
                check("1.4", "false for a missing id", !shop.sell("P-9", 1));
                check("1.4", "refuses to restock 0", !shop.restock("P-3", 0));
                check("1.4", "removes once, then false",
                        shop.removeById("P-3") && !shop.removeById("P-3"));
            }
            default -> {
                check("1.5", "lowStock means below the limit",
                        shop.lowStock(2).size() == 1);
                check("1.5", "cheapest: the first of a tie",
                        shop.cheapest() == red);
                check("1.5", "cheapest of nothing is null",
                        new Inventory().cheapest() == null);
            }
        }
    }

    private static void check(String task, String what, boolean ok) {
        System.out.printf("Task %s  %s  %s%n",
                task, ok ? "PASS" : "FAIL", what);
        if (!ok) {
            failed++;
        }
    }
}