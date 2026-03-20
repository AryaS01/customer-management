
package customermgmt;

import java.util.Date;
import java.util.Calendar;

public class Main {
    public static void main(String[] args) {
        
// Create Item
Item laptop = new Item("Laptop", 2.5, 999.99, 0.18, 10);
Item mouse = new Item("Mouse", 0.3, 29.99, 0.18, 50);
System.out.println("=== Items ===");
System.out.println(laptop);
System.out.println(mouse);

// Create Customer
Customer customer = new Customer("Alice", "123 Main St, Chennai");

// Create Order
Order order = new Order(new Date(), "Pending");

// Add OrderDetails
OrderDetail detail1 = new OrderDetail(2, "taxable", laptop);
OrderDetail detail2 = new OrderDetail(3, "taxable", mouse);
order.addOrderDetail(detail1);
order.addOrderDetail(detail2);
System.out.println("\n=== Order Summary ===");
System.out.printf("SubTotal : %.2f%n", order.calcSubTotal());
System.out.printf("Tax : %.2f%n", order.calcTax());
System.out.printf("Total : %.2f%n", order.calcTotal());
System.out.printf("Weight : %.2f kg%n", order.calcTotalWeight());

// Add Cash Payment
Cash cash = new Cash((float) order.calcTotal(), 2200.0f);
order.addPayment(cash);
System.out.println("\n=== Payment ===");
System.out.println(cash);

// Add Check Payment (authorized)
Check check = new Check(500.0f, "Alice", "123456789");
System.out.println(check);

// Add Credit Payment
Calendar cal = Calendar.getInstance();
cal.add(Calendar.YEAR, 2);
Credit credit = new Credit(300.0f, "Alice", "VISA", cal.getTime());
System.out.println(credit);

// Attach order to customer
customer.addOrder(order);
System.out.println("\n=== Customer ===");
System.out.println(customer);
System.out.println("Orders: " + customer.getOrders().size());
}
}
