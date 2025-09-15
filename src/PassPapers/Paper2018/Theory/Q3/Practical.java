package PassPapers.Paper2018.Theory.Q3;

import java.util.Scanner;

public class Practical {

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter invoice number : ");
        int invoiceNumber = scanner.nextInt();

        System.out.println("Enter bill value : ");
        double billValue  = scanner.nextDouble();

        double discount = 0.0;
        if(billValue > 10000)
        {
            discount = 0.07 * billValue;
        } else if (billValue > 5000) {
            discount = 0.05 * billValue;
        }

        double netPrice = billValue - discount;

        System.out.println("Invoice Number ---> " + invoiceNumber);
        System.out.println("Bill Value     --->  Rs. " + billValue);
        System.out.println("Discount       --->  Rs. " + discount);
        System.out.println("------------------------------------");
        System.out.println("Net Amount     --->  Rs. " + netPrice);

    }
}
