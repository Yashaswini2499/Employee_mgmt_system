import java.util.Scanner;

public class ems {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Designation: ");
        String designation = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        System.out.print("Enter Allowance: ");
        double allowance = sc.nextDouble();

        System.out.print("Enter Deduction: ");
        double deduction = sc.nextDouble();

        double netSalary = basic + allowance - deduction;

        System.out.println("\n--- Employee Payroll ---");
        System.out.println("Name        : " + name);
        System.out.println("Designation : " + designation);
        System.out.println("Basic Salary: " + basic);
        System.out.println("Allowance   : " + allowance);
        System.out.println("Deduction   : " + deduction);
        System.out.println("Net Salary  : " + netSalary);

        sc.close();
    }
}
