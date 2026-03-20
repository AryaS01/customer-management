
package customermgmt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Calendar;
import java.util.Date;

public class CustomerManagementTest {
    private Item laptop;
private Item mouse;
private OrderDetail detail1;
private OrderDetail detail2;
private Order order;
private Customer customer;

@BeforeEach
public void setUp() {
laptop = new Item("Laptop", 2.5, 1000.0, 0.18, 5);
mouse = new Item("Mouse", 0.3, 100.0, 0.18, 0);
detail1 = new OrderDetail(2, "taxable", laptop); // 2 * 1000 = 2000
detail2 = new OrderDetail(1, "non-taxable", mouse); // 1 * 100 = 100
order = new Order(new Date(), "Pending");
order.addOrderDetail(detail1);
order.addOrderDetail(detail2);
customer = new Customer("Alice", "Chennai");
}

// TC1: calcSubTotal returns correct value
@Test
public void testOrderSubTotal() {
assertEquals(2100.0, order.calcSubTotal(), 0.001,
"SubTotal should be 2*1000 + 1*100 = 2100");
}
// TC2: calcTax applies only to taxable items
@Test
public void testOrderTax() {
// Only detail1 is taxable: 2000 * 0.18 = 360
assertEquals(360.0, order.calcTax(), 0.001,
"Tax should only apply to taxable items");
}
// TC3: calcTotal = subTotal + tax
@Test
public void testOrderTotal() {
double expected = 2100.0 + 360.0; // 2460
assertEquals(expected, order.calcTotal(), 0.001,
"Total = SubTotal + Tax");
}
// TC4: calcTotalWeight
@Test
public void testOrderTotalWeight() {
// 2 laptops * 2.5 + 1 mouse * 0.3 = 5.3
assertEquals(5.3, order.calcTotalWeight(), 0.001,
"Total weight should be 5.3 kg");
}
// TC5: Item inStock
@Test
public void testItemInStock() {
assertTrue(laptop.inStock(), "Laptop should be in stock");
assertFalse(mouse.inStock(), "Mouse should be out of stock");
}
// TC6: Check authorization – valid bank ID
@Test
public void testCheckAuthorized() {
Check validCheck = new Check(500.0f, "Alice", "123456789");
Check invalidCheck = new Check(500.0f, "Bob", "INVALID");
assertTrue(validCheck.authorized(), "9-digit bank ID should be authorized");
assertFalse(invalidCheck.authorized(), "Non-numeric bank ID should not be authorized");
}
// TC7: Credit card expiry
@Test
public void testCreditAuthorization() {
Calendar future = Calendar.getInstance();
future.add(Calendar.YEAR, 1);
Credit valid = new Credit(200.0f, "Alice", "VISA", future.getTime());
assertTrue(valid.authorized(), "Future expiry date should be authorized");
Calendar past = Calendar.getInstance();
past.add(Calendar.YEAR, -1);
Credit expired = new Credit(200.0f, "Bob", "MC", past.getTime());
assertFalse(expired.authorized(), "Past expiry date should not be authorized");
}
// TC8: Customer order association
@Test
public void testCustomerOrderAssociation() {
customer.addOrder(order);
assertEquals(1, customer.getOrders().size(),
"Customer should have 1 order");
assertEquals(order, customer.getOrders().get(0),
"Order reference must match");
}
// TC9: Cash change calculation
@Test
public void testCashChange() {
Cash cash = new Cash(2460.0f, 3000.0f);
assertEquals(540.0f, cash.getChange(), 0.001f,
"Change should be 3000 - 2460 = 540");
}
// TC10: Order status update
@Test
public void testOrderStatusUpdate() {
order.setStatus("Shipped");
assertEquals("Shipped", order.getStatus(),
"Order status should update to Shipped");
}
}
