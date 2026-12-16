
import java.util.ArrayList;

abstract class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    abstract double calculatePay();

    void display() {
        System.out.println("\nID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + salary);
        System.out.println("Total Pay: " + calculatePay());
    }
}

class Doctor extends Staff {
    String specialization;
    double consultationFee;
    int patients;

    Doctor(int id, String name, double salary,
           String specialization, double fee, int patients) {

        super(id, name, salary);

        this.specialization = specialization;
        consultationFee = fee;
        this.patients = patients;
    }

    double calculatePay() {
        return salary + consultationFee * patients;
    }

    void display() {
        super.display();
        System.out.println("Specialization: " + specialization);
    }
}

class Nurse extends Staff {
    String shift;
    int wardNumber;

    Nurse(int id, String name, double salary,
          String shift, int wardNumber) {

        super(id, name, salary);

        this.shift = shift;
        this.wardNumber = wardNumber;
    }

    double calculatePay() {
        if (shift.equalsIgnoreCase("Night"))
            return salary + 3000;

        return salary;
    }

    void display() {
        super.display();
        System.out.println("Shift: " + shift);
        System.out.println("Ward Number: " + wardNumber);
    }
}

class Technician extends Staff {
    String labName;
    int certifications;

    Technician(int id, String name, double salary,
               String labName, int certifications) {

        super(id, name, salary);

        this.labName = labName;
        this.certifications = certifications;
    }

    double calculatePay() {
        return salary + certifications * 1000;
    }

    void display() {
        super.display();
        System.out.println("Lab Name: " + labName);
        System.out.println("Certifications: " + certifications);
    }
}

public class Q8 {
    public static void main(String[] args) {

        ArrayList<Staff> staffList = new ArrayList<>();

        staffList.add(new Doctor(
            1, "Arun", 50000, "Cardiology", 500, 20
        ));

        staffList.add(new Nurse(
            2, "Priya", 30000, "Night", 5
        ));

        staffList.add(new Technician(
            3, "Kumar", 25000, "Blood Lab", 3
        ));

        System.out.println("HOSPITAL PAYROLL REPORT");

        for (Staff s : staffList) {
            s.display();
        }
    }
}
