
class Vehicle {

    protected void startEngine() {
        System.out.println("Vehicle Engine Started");
    }

    protected double calculateMileage() {
        return 0;
    }

    public void displayVehicleDetails() {
        System.out.println("Vehicle Details");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle Servicing Completed");
    }
}

class PetrolCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol Engine Started");
    }

    @Override
    public double calculateMileage() {
        return 18.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Petrol Car");
    }
}

class ElectricCar extends Vehicle {

    @Override
    protected void startEngine() {
        System.out.println("Electric Motor Activated");
    }

    @Override
    public double calculateMileage() {
        return 5.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Electric Car");
    }
}

class HybridCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol and Electric Power Activated");
    }

    @Override
    public double calculateMileage() {
        return 25.0;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Hybrid Car");
    }
}

public class Main {

    public static void main(String[] args) {

        Vehicle v;

        v = new PetrolCar();
        v.startEngine();
        v.displayVehicleDetails();
        System.out.println("Mileage: " + v.calculateMileage());
        v.serviceVehicle();

        System.out.println();

        v = new ElectricCar();
        v.startEngine();
        v.displayVehicleDetails();
        System.out.println("Mileage: " + v.calculateMileage());
        v.serviceVehicle();

        System.out.println();

        v = new HybridCar();
        v.startEngine();
        v.displayVehicleDetails();
        System.out.println("Mileage: " + v.calculateMileage());
        v.serviceVehicle();
    }
}
