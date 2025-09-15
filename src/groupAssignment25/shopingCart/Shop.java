package groupAssignment25.shopingCart;

import java.util.ArrayList;
import java.util.List;

public class Shop {
    protected List<Product> products = new ArrayList<>();

    public void showProducts() {
        System.out.println("");
        System.out.println("Products:");
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            System.out.println((i+1) + ". " + p.getName() + " - Rs." + p.getPrice() + " (Stock: " + p.getStock() + ")");
        }
    }
}
