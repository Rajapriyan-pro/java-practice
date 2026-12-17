
class Employee {
    int employeeId;
    String name;
    double salary;

    static int nextId = 1001;
    static int totalEmployees = 0;

    Employee(String n, double s) {
        employeeId = nextId++;
        name = n;
        salary = s;
        totalEmployees++;
    }

    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    static void displayTotal() {
        System.out.println("Total Employees: " + totalEmployees);
    }
}

class Payroll {
    public static void main(String[] args) {
        Employee e1 = new Employee("Arun", 25000);
        Employee e2 = new Employee("Bala", 30000);
        Employee e3 = new Employee("Kumar", 35000);
        Employee e4 = new Employee("Ravi", 40000);
        Employee e5 = new Employee("Vijay", 45000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        Employee.displayTotal();
    }
}
