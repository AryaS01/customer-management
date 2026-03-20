
package customermgmt;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {
    
private Date date;
private String status;
private List<OrderDetail> orderDetails;
private List<Payment> payments;

public Order(Date date, String status) {
this.date = date;
this.status = status;
this.orderDetails = new ArrayList<>();
this.payments = new ArrayList<>();
}

public void addOrderDetail(OrderDetail detail) {
orderDetails.add(detail);
}

public void addPayment(Payment payment) {
payments.add(payment);
}

public double calcSubTotal() {
double subTotal = 0;
for (OrderDetail detail : orderDetails) {
subTotal += detail.calcSubTotal();
}
return subTotal;
}

public double calcTax() {
double tax = 0;
for (OrderDetail detail : orderDetails) {
tax += detail.calcTax();
}
return tax;
}

public double calcTotal() {
return calcSubTotal() + calcTax();
}

public double calcTotalWeight() {
double weight = 0;
for (OrderDetail detail : orderDetails) {
weight += detail.calcWeight();
}
return weight;
}

public Date getDate() { return date; }
public String getStatus() { return status; }
public void setStatus(String status) { this.status = status; }
public List<OrderDetail> getOrderDetails() { return orderDetails; }
public List<Payment> getPayments() { return payments; }

@Override
public String toString() {
return "Order{date=" + date + ", status='" + status
+ "', total=" + calcTotal() + "}";
}
}
