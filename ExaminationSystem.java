
class Examination {

    double calculateResult() {
        return 0;
    }

    static void display() {
        System.out.println("Base Examination");
    }
}

class TheoryExamination extends Examination {

    double written = 80;
    double internal = 90;

    @Override
    double calculateResult() {
        return written * 0.80 + internal * 0.20;
    }

    static void display() {
        System.out.println("Theory Examination");
    }
}

class PracticalExamination extends Examination {

    double practical = 85;
    double viva = 90;

    @Override
    double calculateResult() {
        return practical * 0.60 + viva * 0.40;
    }
}

class ProjectExamination extends Examination {

    double project = 90;
    double presentation = 80;

    @Override
    double calculateResult() {
        return project * 0.70 + presentation * 0.30;
    }
}

public class Main {
    public static void main(String[] args) {

        Examination[] exams = {
            new TheoryExamination(),
            new PracticalExamination(),
            new ProjectExamination()
        };

        for (Examination e : exams) {
            System.out.println("Result: " + e.calculateResult());
        }

        System.out.println("\nStatic Method Hiding:");

        Examination e = new TheoryExamination();

        e.display();

        TheoryExamination.display();
    }
}
