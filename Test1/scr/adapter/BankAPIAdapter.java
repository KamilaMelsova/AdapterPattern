package adapter;

public class BankAPIAdapter implements PaymentProcessor{
    private final OldBankAPI oldBankAPI;

    public BankAPIAdapter(OldBankAPI oldBankAPI){
        this.oldBankAPI = oldBankAPI;
    }
    @Override
    public void pay(String account, double amount){
        oldBankAPI.makePayment(account, amount);
    }
    @Override
    public void refund(String account, double amount){
        oldBankAPI.reversePayment(account, amount);
    }
}
