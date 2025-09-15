package OOPPractice.PaymentApp;

public class PayPal extends PaymentMethod{
    private String email;
    public PayPal(String email){
        this.email=email;
    }

    public void processPayment(double amount){
        System.out.println("payment done for : Rs. " + amount);
    }
    @Override
    public String getPaymentType(){
        return "Paypal Payment";
    }

}
