package OOPPractice.PaymentApp;

public class PaymentTest {
    public static void main(String[] args){

        CreditCard creditCard1 = new CreditCard("12334556","CAS.Fernando");
        PayPal payPal1= new PayPal("ayushsanchana@gmail.com");
        processPayment(creditCard1,1000);
        processPayment(payPal1,500);
    }

    public static void processPayment(PaymentMethod paymentMethod, double amount){
        System.out.println("Payment Method >>>>>>> " + paymentMethod.getPaymentType());
        paymentMethod.processPayment(amount);
    }
}
