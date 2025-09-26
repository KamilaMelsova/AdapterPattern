package adapter;

public class OldBankAPI{
    public void makePayment(String iban, double value){
        System.out.println("OldBankAPI: Transferring " + value + " to " + iban);
    }
    public void reversePayment(String iban, double value){
        System.out.println("OldBankAPI: Reversing " + value + " from " + iban);
    }
}
