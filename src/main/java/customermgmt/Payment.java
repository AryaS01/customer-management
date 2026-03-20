
package customermgmt;


public abstract class Payment {
    
protected float amount;
public Payment(float amount) {
this.amount = amount;
}

public float getAmount() { return amount; }
public void setAmount(float amount) { this.amount = amount; }

@Override
public String toString() {
return "Payment{amount=" + amount + "}";
}
}
