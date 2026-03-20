
package customermgmt;

public class OrderDetail {
    
private int quality;
private String taxStatus;
private Item item;

public OrderDetail(int quality, String taxStatus, Item item) {
this.quality = quality;
this.taxStatus = taxStatus;
this.item = item;
}

public double calcSubTotal() {
return item.getPriceForQuantity(quality);
}

public double calcWeight() {
return item.getShippingWeight() * quality;
}

public double calcTax() {
if ("taxable".equalsIgnoreCase(taxStatus)) {
return calcSubTotal() * item.getTax();
}
return 0;
}

public int getQuality() { return quality; }
public void setQuality(int quality) { this.quality = quality; }
public String getTaxStatus() { return taxStatus; }
public Item getItem() { return item; }

@Override
public String toString() {
return "OrderDetail{quality=" + quality + ", taxStatus='" + taxStatus
+ "', item=" + item.getDescription() + "}";
}
}

