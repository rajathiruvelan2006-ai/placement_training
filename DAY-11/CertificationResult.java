import java.util.Scanner;

public class CertificationResult {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int registrationNumber = sc.nextInt();
            sc.nextLine();
            String studentName = sc.nextLine();
            int mark1 = sc.nextInt();
            int mark2 = sc.nextInt();
            int mark3 = sc.nextInt();

            Certification certification = new Certification(
                    registrationNumber, studentName, mark1, mark2, mark3);
            certification.displayResult();
        }
    }
}

class Student {
    private final int registerNumber;
    private final String studentName;

    public Student(int registerNumber, String studentName) {
        this.registerNumber = registerNumber;
        this.studentName = studentName;
    }

    public void displayStudent() {
        System.out.println(registerNumber + " " + studentName);
    }
}

class AcademicRecord extends Student {
    private final int mark1;
    private final int mark2;
    private final int mark3;

    public AcademicRecord(int number, String name, int mark1, int mark2, int mark3) {
        super(number, name);
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    public int calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    public double calculateAverage() {
        return calculateTotal() / 3.0;
    }
}

class Certification extends AcademicRecord {
    public Certification(int number, String name, int mark1, int mark2, int mark3) {
        super(number, name, mark1, mark2, mark3);
    }

    private String determineCertificate(double average) {
        if (average < 40) {
            return "Not Qualified";
        }
        if (average < 50) {
            return "Qualified";
        }
        if (average < 70) {
            return "Bronze";
        }
        if (average < 85) {
            return "Silver";
        }
        return "Gold";
    }

    public void displayResult() {
        displayStudent();
        int total = calculateTotal();
        double average = calculateAverage();
        System.out.println(total);
        System.out.println(average);
        System.out.println(determineCertificate(average));
    }
}
