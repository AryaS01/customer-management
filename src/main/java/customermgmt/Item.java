
package customermgmt;


public class Item {
    
private double shippingWeight;
private String description;
private double pricePerUnit;
private double taxRate;
private int stockQuantity;

public Item(String description, double shippingWeight, double pricePerUnit,
double taxRate, int stockQuantity) {
this.description = description;
this.shippingWeight = shippingWeight;
this.pricePerUnit = pricePerUnit;
this.taxRate = taxRate;
this.stockQuantity = stockQuantity;
}

public double getPriceForQuantity(int quantity) {
return pricePerUnit * quantity;
}

public double getTax() {
return taxRate;
}

public boolean inStock() {
return stockQuantity > 0;
}

public double getShippingWeight() { return shippingWeight; }
public String getDescription() { return description; }
public int getStockQuantity() { return stockQuantity; }
public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }

@Override
public String toString() {
return "Item{description='" + description + "', price=" + pricePerUnit
+ ", inStock=" + inStock() + "}";
}
}
