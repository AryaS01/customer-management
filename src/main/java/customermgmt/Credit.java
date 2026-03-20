
package customermgmt;

import java.util.Date;

public class Credit extends Payment {
private String name;
private String type;
private Date expDate;

public Credit(float amount, String name, String type, Date expDate) {
super(amount);
this.name = name;
this.type = type;
this.expDate = expDate;
}

public boolean authorized() {
// Simulate: card is authorized if not expired
return expDate != null && expDate.after(new Date());
}

public String getName() { return name; }
public String getType() { return type; }
public Date getExpDate() { return expDate; }

@Override
public String toString() {
return "Credit{name='" + name + "', type='" + type
+ "', authorized=" + authorized() + "}";
}
}
