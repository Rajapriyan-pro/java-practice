
class Consumer {
    int consumerNumber;
    double units;

    static double rate = 5.50;

    Consumer(int num, double u) {
        consumerNumber = num;
        units = u;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units: " + units);
        System.out.println("Bill Amount: " + calculateBill(units));
    }

    static double calculateBill(double units) {
        return units * rate;
    }

    static void changeRate(double r) {
        rate = r;
    }
}

class ElectricityBoard {
    public static void main(String[] args) {
        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);
        Consumer c3 = new Consumer(103, 300);

        System.out.println("Old Rate: " + Consumer.rate);

        c1.display();
        c2.display();
        c3.display();

        Consumer.changeRate(7.0);

        System.out.println("\nNew Rate: " + Consumer.rate);

        c1.display();
        c2.display();
        c3.display();
    }
}
