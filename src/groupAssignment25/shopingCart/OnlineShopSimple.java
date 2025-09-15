package groupAssignment25.shopingCart;

import java.util.Scanner;

public class OnlineShopSimple{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OrderManager shop = new OrderManager();

        // Add 10 products
        shop.products.add(new Product("Laptop", 100000, 5));
        shop.products.add(new Product("Mouse", 1500, 20));
        shop.products.add(new Product("Keyboard", 3000, 10));
        shop.products.add(new Product("Monitor", 25000, 5));
        shop.products.add(new Product("Printer", 15000, 3));
        shop.products.add(new Product("USB Drive", 1200, 30));
        shop.products.add(new Product("Phone", 90000, 8));
        shop.products.add(new Product("Tablet", 45000, 6));
        shop.products.add(new Product("Headphones", 7000, 12));
        shop.products.add(new Product("Camera", 80000, 4));

        while (true) {
            System.out.println("\n1. Add to Cart");
            System.out.println("2. View Cart");
            System.out.println("3. Checkout");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    shop.showProducts();
                    System.out.print("Enter product number: ");
                    int pNo = sc.nextInt() - 1;
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();
                    shop.addToCart(pNo, qty);
                    break;
                case 2:
                    shop.viewCart();
                    break;
                case 3:
                    shop.checkout();
                    break;
                case 4:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
