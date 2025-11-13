// Bank transfer supports payment and transfer
public class BankTransferPayment implements Payable, Transferable {
    
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Bank Transfer");
    }
    
    @Override
    public void transfer(double amount, String recipient) {
        System.out.println("Transferred " + amount + " to " + recipient + " via Bank Transfer");
    }
}