// Cash only supports basic payment
public class CashPayment implements Payable {
    
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " in Cash");
    }
}