
package customermgmt;


public class Cash extends Payment {
    
private float cashTendered;
public Cash(float amount, float cashTendered) {
super(amount);
this.cashTendered = cashTendered;
}

public float getCashTendered() { return cashTendered; }
public float getChange() { return cashTendered - amount; }

@Override
public String toString() {
return "Cash{amount=" + amount + ", tendered=" + cashTendered
+ ", change=" + getChange() + "}";
}
}
