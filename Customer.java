package l5week7workshop;


public class Customer {
    int customerId;
    String name;
    String email;
    String password;

    public void register() {
        System.out.println("Customer registered.");
    }

    public void login() {
        System.out.println("Customer logged in.");
    }

    public void viewProducts() {
        System.out.println("Viewing products.");
    }

    public void addToCart() {
        System.out.println("Product added to cart.");
    }

    public void checkout() {
        System.out.println("Checkout completed.");
    }
}

