
class Vehicle {
    String registrationNumber;
    String type;

    static int totalVehicles = 0;

    Vehicle(String reg, String t) {
        registrationNumber = reg;
        type = t;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + type);
    }

    static boolean compareCategory(Vehicle v1, Vehicle v2) {
        return v1.type.equals(v2.type);
    }

    static void displayTotal() {
        System.out.println("Total Vehicles: " + totalVehicles);
    }
}

class Rental {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "Car");

        v1.display();
        v2.display();
        v3.display();

        Vehicle.displayTotal();

        System.out.println("Same Category: "
                + Vehicle.compareCategory(v1, v3));

        System.out.println("Same Category: "
                + Vehicle.compareCategory(v1, v2));
    }
}
