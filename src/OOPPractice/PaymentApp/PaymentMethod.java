package OOPPractice.PaymentApp;

abstract class PaymentMethod {

    public abstract void processPayment(double amount);

    public String getPaymentType(){
        return "Payment Method";
    }
}
