
import java.util.Scanner;
abstract class Employee {
    final int empId;
    final String name;
    Employee(int empId, String name) {
        this.empId = empId;
        this.name = name;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + name);
    }

    abstract double calculateSalary();
}

class TeachingStaff extends Employee {

    double basicSalary, allowance;

    TeachingStaff(int id, String name,
                  double basicSalary, double allowance) {
        super(id, name);
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return basicSalary + allowance;
    }
}

class AdministrativeStaff extends Employee {

    double basicSalary, bonus;

    AdministrativeStaff(int id, String name,
                        double basicSalary, double bonus) {
        super(id, name);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return basicSalary + bonus;
    }
}

public class EmployeeSalary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Teaching Staff");
        System.out.println("2. Administrative Staff");

        System.out.print("Enter Employee Type: ");
        String choice = sc.nextLine().trim();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();
        Employee emp;
        if (choice.equals("1") || choice.equalsIgnoreCase("Teaching Staff")) {
            System.out.print("Enter Allowance: ");
            double allowance = sc.nextDouble();
            emp = new TeachingStaff(id, name, salary, allowance);
        } else if (choice.equals("2") || choice.equalsIgnoreCase("Administrative Staff")) {
            System.out.print("Enter Bonus: ");
            double bonus = sc.nextDouble();
            emp = new AdministrativeStaff(id, name, salary, bonus);
        } else {
            System.out.println("Invalid Employee Type!");
            sc.close();
            return;
        }
        System.out.println("\n--- Employee Details ---");
        emp.displayDetails();
        System.out.println("Total Salary: " + emp.calculateSalary());
        sc.close();
    }
}
