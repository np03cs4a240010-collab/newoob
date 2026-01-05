package l5week7workshop;

import java.util.ArrayList;


public class ShoppingCart {
    ArrayList<Product> cartItems = new ArrayList<>();
    double totalPrice;

    public void addProduct(Product product) {
        cartItems.add(product);
    }

    public void removeProduct(Product product) {
        cartItems.remove(product);
    }

    public void calculateTotalPrice() {
        totalPrice = 0;
        for (Product p : cartItems) {
            totalPrice += p.price;
        }
    }

    public void viewCartItems() {
        System.out.println("Items in cart: " + cartItems.size());
    }
}

