package adapter;

public class AdapterDemo{
    public static void main(String[] args){
        PaymentProcessor paypal = new PayPalProcessor();
        paypal.pay("user123", 100.0);
        paypal.refund("user123", 50.0);

        OldBankAPI oldBank = new OldBankAPI();
        oldBank.makePayment("DE12345", 200.0);
        oldBank.reversePayment("DE12345", 100.0);

        PaymentProcessor bankAdapter = new BankAPIAdapter(oldBank);
        bankAdapter.pay("DE12345", 300.0);
        bankAdapter.refund("DE12345", 150.0);
    }
}
