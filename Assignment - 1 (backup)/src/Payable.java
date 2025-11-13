// Basic payment interface - all payment methods must implement this
public interface Payable {
    void pay(double amount);
}