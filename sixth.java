
import java.util.Scanner;

class GradeProcessor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 4; i++) {

            System.out.println("\nStudent " + i);

            System.out.print("Enter three marks: ");
            int m1 = sc.nextInt();
            int m2 = sc.nextInt();
            int m3 = sc.nextInt();

            System.out.print("Enter three weights: ");
            double w1 = sc.nextDouble();
            double w2 = sc.nextDouble();
            double w3 = sc.nextDouble();

            // 1. Weighted average
            double average =
                (m1 * w1 + m2 * w2 + m3 * w3) / (w1 + w2 + w3);

            // 2. Grade using ternary operator only
            String grade = average >= 90 ? "A" :
                           average >= 75 ? "B" :
                           average >= 60 ? "C" : "F";

            // 3. Pass check using && and ||
            boolean pass = average >= 40 &&
                ((m1 >= 35 && m2 >= 35) ||
                 (m1 >= 35 && m3 >= 35) ||
                 (m2 >= 35 && m3 >= 35));

            System.out.printf("Weighted Average: %.2f%n", average);
            System.out.println("Grade: " + grade);
            System.out.println("Pass: " + pass);
        }

        sc.close();
    }
}
