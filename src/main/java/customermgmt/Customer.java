
package customermgmt;
import java.util.ArrayList;
import java.util.List;

public class Customer {

private String name;
private String address;
private List<Order> orders;

public Customer(String name, String address) {
this.name = name;
this.address = address;
this.orders = new ArrayList<>();
}

public void addOrder(Order order) {
orders.add(order);
}

public String getName() { return name; }
public void setName(String name) { this.name = name; }
public String getAddress() { return address; }
public void setAddress(String address) { this.address = address; }
public List<Order> getOrders() { return orders; }

@Override
public String toString() {
return "Customer{name='" + name + "', address='" + address + "'}";
}
}

