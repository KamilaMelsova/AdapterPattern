package adapter;

public class PayPalProcessor implements PaymentProcessor{
    @Override
    public void pay(String account, double amount) {
        System.out.println("PayPal: Paying " + amount + " to " + account);
    }
    @Override
    public void refund(String account, double amount){
        System.out.println("PayPal: Refunding " + amount + " to " + account);
    }
}
