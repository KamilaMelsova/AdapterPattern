package adapter;

public interface PaymentProcessor{
    void pay(String account, double amount);
    void refund(String account, double amount);
}
