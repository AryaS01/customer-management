
package customermgmt;


public class Check extends Payment{
private String name;
private String bankID;

public Check(float amount, String name, String bankID) {
super(amount);
this.name = name;
this.bankID = bankID;
}

public boolean authorized() {
// Simulate bank authorization: bankID must be 9 digits
return bankID != null && bankID.matches("\\d{9}");
}

public String getName() { return name; }
public String getBankID() { return bankID; }

@Override
public String toString() {
return "Check{name='" + name + "', bankID='" + bankID
+ "', authorized=" + authorized() + "}";
}
}
