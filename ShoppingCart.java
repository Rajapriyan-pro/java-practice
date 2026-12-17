
class Customer {
    String name;
    int cartProducts;

    static int totalProducts = 0;

    Customer(String n) {
        name = n;
        cartProducts = 0;
    }

    void addProduct(int count) {
        cartProducts += count;
        totalProducts += count;
    }

    void display() {
        System.out.println("Customer: " + name);
        System.out.println("Cart Products: " + cartProducts);
    }

    static void displayTotal() {
        System.out.println("Overall Products: " + totalProducts);
    }
}

class ShoppingCart {
    public static void main(String[] args) {
        Customer c1 = new Customer("Arun");
        Customer c2 = new Customer("Bala");
        Customer c3 = new Customer("Kumar");

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);

        c1.display();
        c2.display();
        c3.display();

        Customer.displayTotal();
    }
}
