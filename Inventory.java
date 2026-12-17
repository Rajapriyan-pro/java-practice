
class Product {
    int productId;
    String name;
    double price;

    static double tax = 18.0;

    static {
        System.out.println("Inventory System Loaded");
    }

    Product(int id, String n, double p) {
        productId = id;
        name = n;
        price = p;
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Final Price: " + calculatePrice(price));
    }

    static double calculatePrice(double price) {
        return price + (price * tax / 100);
    }

    static void changeTax(double t) {
        tax = t;
    }
}

class Inventory {
    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphone", 2000);

        System.out.println("Tax: " + Product.tax);

        p1.display();
        p2.display();
        p3.display();

        Product.changeTax(12.0);

        System.out.println("\nUpdated Tax: " + Product.tax);

        p1.display();
        p2.display();
        p3.display();
    }
}
