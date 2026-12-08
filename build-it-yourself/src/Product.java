/**
 * One product in the shop. Given: you do not need to change this class
 * in Block 1.
 */
public class Product {

    private final String id;
    private final String name;
    private final String category;
    private final double price;
    private int quantity;

    public Product(String id, String name, String category,
                   double price, int quantity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    // The value of everything on the shelf: price times quantity.
    public double getStockValue() {
        return getPrice() * getQuantity();
    }

    // Adds stock. Returns false, and changes nothing, if amount <= 0.
    public boolean addStock(int amount) {
        if (amount <= 0) {
            return false;
        }
        quantity += amount;
        return true;
    }

    // Removes stock. Returns false, and changes nothing, if amount <= 0
    // or if there is not enough on the shelf.
    public boolean removeStock(int amount) {
        if (amount <= 0 || amount > quantity) {
            return false;
        }
        quantity -= amount;
        return true;
    }

    @Override
    public String toString() {
        return String.format("%s %s: %.2f EUR x %d",
                id, name, getPrice(), getQuantity());
    }
}
