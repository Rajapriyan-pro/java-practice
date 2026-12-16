
class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;

    Vehicle() {
        registrationNumber = "Not Assigned";
        brand = "Not Assigned";
        rentPerDay = 0;

        System.out.println("Vehicle Default Constructor");
    }

    Vehicle(String r, String b, double rent) {
        registrationNumber = r;
        brand = b;
        rentPerDay = rent;

        System.out.println("Vehicle Parameterized Constructor");
    }

    Vehicle(Vehicle v) {
        registrationNumber = v.registrationNumber;
        brand = v.brand;
        rentPerDay = v.rentPerDay;

        System.out.println("Vehicle Copy Constructor");
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        super();
        seats = 0;
        ac = false;

        System.out.println("Car Default Constructor");
    }

    Car(String r, String b, double rent,
        int seats, boolean ac) {

        super(r, b, rent);

        this.seats = seats;
        this.ac = ac;

        System.out.println("Car Parameterized Constructor");
    }

    Car(Car c) {
        super(c);

        seats = c.seats;
        ac = c.ac;

        System.out.println("Car Copy Constructor");
    }

    double calculateRent(int days) {
        double total = rentPerDay * days;

        if (ac) {
            total = total + total * 0.10;
        }

        return total;
    }

    void display() {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class Q3 {
    public static void main(String[] args) {

        System.out.println("Creating Fully Specified Car");
        Car c1 = new Car("TN01AB1234", "Toyota", 2000, 5, true);

        System.out.println("\nCreating Placeholder Car");
        Car c2 = new Car();

        System.out.println("\nCreating Copy Car");
        Car c3 = new Car(c1);

        System.out.println("\nCar Details");
        c1.display();

        System.out.println("Rent for 5 Days: " +
                           c1.calculateRent(5));
    }
}

/*
When a Car is created, the Vehicle constructor runs first.
Reason: Java initializes the parent class before the child
class. The super() call invokes the parent constructor.
*/
