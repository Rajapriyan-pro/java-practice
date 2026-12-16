
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNumber;
    String department;

    Student(String name, int age, int roll, String dept) {
        super(name, age);

        rollNumber = roll;
        department = dept;
    }

    void display() {
        super.display();

        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;

    GraduateStudent(String name, int age, int roll,
                    String dept, double cgpa, String thesis) {

        super(name, age, roll, dept);

        this.cgpa = cgpa;
        thesisTitle = thesis;
    }

    String result() {
        if (cgpa >= 8.5)
            return "Distinction";
        else if (cgpa >= 7)
            return "First Class";
        else
            return "Pass";
    }

    void display() {
        super.display();

        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + result());
    }
}

public class Q4 {
    public static void main(String[] args) {

        GraduateStudent s1 =
            new GraduateStudent("Arun", 23, 101,
                "CSE", 9.2, "Artificial Intelligence");

        GraduateStudent s2 =
            new GraduateStudent("Priya", 24, 102,
                "IT", 7.5, "Cloud Computing");

        GraduateStudent s3 =
            new GraduateStudent("Kumar", 22, 103,
                "ECE", 6.5, "Robotics");

        System.out.println("Student 1");
        s1.display();

        System.out.println("\nStudent 2");
        s2.display();

        System.out.println("\nStudent 3");
        s3.display();
    }
}
