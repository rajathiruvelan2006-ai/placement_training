import java.util.Scanner;

public class TransportEmployee extends Employee {
    private final int distance;

    public TransportEmployee(int id, String name, double salary, int distance) {
        super(id, name, salary);
        this.distance = distance;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int id = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            double salary = sc.nextDouble();
            int distance = sc.nextInt();

            TransportEmployee employee = new TransportEmployee(id, name, salary, distance);
            employee.displaySalaryDetails();
        }
    }

    private double calculateAllowance() {
        if (distance <= 10) {
            return getBasicSalary() * 0.05;
        }
        if (distance <= 30) {
            return getBasicSalary() * 0.10;
        }
        return getBasicSalary() * 0.15;
    }

    private double calculateFinalSalary() {
        return getBasicSalary() + calculateAllowance();
    }

    private void displaySalaryDetails() {
        displayEmployee();
        System.out.printf("%.2f%n", calculateAllowance());
        System.out.printf("%.2f%n", calculateFinalSalary());
    }
}

class Employee {
    private final int employeeId;
    private final String employeeName;
    private final double basicSalary;

    public Employee(int employeeId, String employeeName, double basicSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void displayEmployee() {
        System.out.println(employeeId + " " + employeeName);
    }
}
