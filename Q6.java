
class Institution {
    String name;
    String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;

        System.out.println("Institution Created");
    }

    void cleanup() {
        System.out.println("Institution Cleaned Up");
    }
}

class College extends Institution {
    String university;
    int departments;

    College(String name, String location,
            String university, int departments) {

        super(name, location);

        this.university = university;
        this.departments = departments;

        System.out.println("College Created");
    }

    void cleanup() {
        System.out.println("College Cleaned Up");
        super.cleanup();
    }
}

class Department extends College {
    String deptName;
    String hod;

    Department(String name, String location,
               String university, int departments,
               String deptName, String hod) {

        super(name, location, university, departments);

        this.deptName = deptName;
        this.hod = hod;

        System.out.println("Department Created");
    }

    void display() {
        System.out.println("Institution: " + name);
        System.out.println("Location: " + location);
        System.out.println("University: " + university);
        System.out.println("Departments: " + departments);
        System.out.println("Department: " + deptName);
        System.out.println("HOD: " + hod);
    }

    void cleanup() {
        System.out.println("Department Cleaned Up");
        super.cleanup();
    }
}

public class Q6 {
    public static void main(String[] args) {

        Department d = new Department(
            "ABC Institution",
            "Chennai",
            "Anna University",
            10,
            "Computer Science",
            "Dr. Kumar"
        );

        System.out.println("\nDepartment Details");
        d.display();

        System.out.println("\nCleanup Order");
        d.cleanup();
    }
}

/*
Java does not have destructors like C++.
We use a cleanup() method to demonstrate cleanup order.

Creation:
Institution -> College -> Department

Cleanup:
Department -> College -> Institution

Cleanup is performed in reverse order because the child
class depends on the resources and setup of its parent.
*/
