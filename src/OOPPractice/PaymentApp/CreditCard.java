package OOPPractice.PaymentApp;

public class CreditCard extends PaymentMethod{
    private String cardNumber;
    private String cardHolderName;
    public CreditCard(String cardNumber,String cardHolderName){
        this.cardNumber = cardNumber;
        this.cardHolderName =cardHolderName;
    }
    public void processPayment(double amount)
    {
        System.out.println("payment done for : Rs. " + amount);
    }
    @Override
    public String getPaymentType(){
        return "CreditCard Payment";
    }

}
