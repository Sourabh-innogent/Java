// Credit card supports payment and refund
public class CreditCardPayment implements Payable, Refundable {
    
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
    
    @Override
    public void refund(double amount) {
        System.out.println("Refunded " + amount + " to Credit Card");
    }
}