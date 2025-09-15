package groupAssignment25.shopingCart;

import java.util.ArrayList;
import java.util.List;

public class OrderManager extends Shop{

    private List<String> cartItems = new ArrayList<>();
    private List<Integer> cartQty = new ArrayList<>();

    public void addToCart(int index, int qty) {
        Product p = products.get(index);
        if (qty > 0 && qty <= p.getStock()) {
            cartItems.add(p.getName());
            cartQty.add(qty);
            p.reduceStock(qty);
            System.out.println(qty + " x " + p.getName() + " added to cart.");
        } else {
            System.out.println("Invalid quantity or not enough stock!");
        }
    }

    public void viewCart() {
        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }
        System.out.println("\nYour Cart:");
        for (int i = 0; i < cartItems.size(); i++) {
            System.out.println((i+1) + ". " + cartItems.get(i) + " - Qty: " + cartQty.get(i));
        }
    }
    public void checkout() {
        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }
        double total = 0;
        for (int i = 0; i < cartItems.size(); i++) {
            String name = cartItems.get(i);
            int qty = cartQty.get(i);
            for (Product p : products) {
                if (p.getName().equals(name)) {
                    total += p.getPrice() * qty;
                    break;
                }
            }
        }
        double discount = (total > 5000) ? total * 0.10 : 0;
        double finalTotal = total - discount;

        System.out.println("\nTotal: Rs." + total);
        if (discount > 0) {
            System.out.println("Discount: Rs." + discount);
        }
        System.out.println("Final Bill: Rs." + finalTotal);
        System.out.println("Thank you for shopping!");
        cartItems.clear();
        cartQty.clear();
    }

}
