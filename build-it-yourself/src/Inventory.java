import java.util.ArrayList;
import java.util.List;

/** 
 * All the products in the shop. You write the methods marked Task 1.x.
 * Replace each throw line with your code.
 */ 
public class Inventory {

    private final List<Product> products = new ArrayList<>();

    // Given. A copy, so callers cannot change the inventory's own list.
    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    // Given.
    public int size() {
        return products.size();
    }

    // Task 1.1  Adds the product. False for null or an id already here.
    public boolean addProduct(Product product) {
    	
        if (product == null) { 
        	    return false; } 
        
        for (Product p : products) {
        	if(p.getId().equals(product.getId())) {
        		return false;
        	}
        }
        products.add(product);
        return true;
    }

    // Task 1.2  The product with this id, or null.
    public Product findById(String id) {
        for(Product p : products) {
        	if(p.getId().equals(id)) {
        		return p;
        	}
        }
        return null;
    }

    // Task 1.2  Every product whose name contains the text, any case.
    public List<Product> searchByName(String text){
    	List<Product> result = new ArrayList<>();
       for(Product p : products) {
    	   if(p.getName().toLowerCase().contains(text.toLowerCase())) {
    		   result.add(p);
    	   }
       }
       return result;
    }

    // Task 1.3  How many products are in this category, any case.
    public int countInCategory(String category) {
       int count = 0;
       for(Product p : products) {
    	   if(p.getCategory().equalsIgnoreCase(category)) {
    		   count ++;
    	   }
       }
       return count;
    }

    // Task 1.3  The stock value of all products together.
    public double totalStockValue() {
      double total = 0;
      for(Product p : products) {
    	total += p.getStockValue();
      }
      return total;
    }

    // Task 1.4  Sells from the product with this id.
    public boolean sell(String id, int amount) {
      Product p = findById(id);
      if(p == null) {
    	  return false;
      }
      return p.removeStock(amount);
    }

    // Task 1.4  Adds stock to the product with this id.
    public boolean restock(String id, int amount) {
      Product p = findById(id);
      if(p == null) {
    	  return false;
      }
      return p.addStock(amount);
    }

    // Task 1.4  Removes the product with this id.
    public boolean removeById(String id) {
      Product p = findById(id);
      if(p == null) {
    	  return false;
      }
      products.remove(p);
      return true;
    }
    
 // Task 1.5  Products with fewer than limit items in stock.
    public List<Product> lowStock(int limit) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getQuantity() < limit) {
                result.add(p);
            }
        }
        return result;
    }

 // Task 1.5  The product with the lowest price, or null.
    public Product cheapest() {
        Product cheapest = null;
        for (Product p : products) {
            if (cheapest == null || p.getPrice() < cheapest.getPrice()) {
                cheapest = p;
            }
        }
        return cheapest;
    }
}
